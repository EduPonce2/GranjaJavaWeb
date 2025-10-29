package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Plantaciones;
import ar.com.mycompany.services.IPlantacionesService;
import ar.com.mycompany.services.ICultivoService;
import ar.com.mycompany.services.ILoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/plantaciones")
public class PlantacionesController {

    private final IPlantacionesService service;
    private final ICultivoService cultivoService;
    private final ILoteService loteService;

    public PlantacionesController(IPlantacionesService service,
                                  ICultivoService cultivoService,
                                  ILoteService loteService) {
        this.service = service;
        this.cultivoService = cultivoService;
        this.loteService = loteService;
    }

    // LISTAR
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", service.getAll());
        model.addAttribute("entity", new Plantaciones());   // para buscador por periodo
        return "plantaciones/index";
    }

    // REFRESH
    @GetMapping("/refresh/")
    public String refresh() { return "redirect:/plantaciones"; }

    // NUEVO
    @GetMapping("/create/0")
    public String create(Model model) {
        model.addAttribute("entity", new Plantaciones());
        model.addAttribute("cultivos", cultivoService.getAll());
        model.addAttribute("lotes", loteService.getAll());
        return "plantaciones/edit";
    }

    // EDITAR
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        var e = service.get(id);
        if (e == null) {
            ra.addFlashAttribute("message", "No se encontró la plantación " + id);
            return "redirect:/plantaciones";
        }
        model.addAttribute("entity", e);
        model.addAttribute("cultivos", cultivoService.getAll());
        model.addAttribute("lotes", loteService.getAll());
        return "plantaciones/edit";
    }

    // GUARDAR (desde form)
    @PostMapping("")
    public String save(@ModelAttribute("entity") Plantaciones entity, RedirectAttributes ra, Model model) {
        // Hidratar relaciones por ID para evitar inserts fantasmas
        if (entity.getCultivo() != null && entity.getCultivo().getId() != null) {
            entity.setCultivo(cultivoService.get(entity.getCultivo().getId()));
        }
        if (entity.getLote() != null && entity.getLote().getId() != null) {
            entity.setLote(loteService.get(entity.getLote().getId()));
        }

        // Validación mínima tonta (ajustá a gusto)
        if (entity.getCultivo() == null || entity.getLote() == null) {
            model.addAttribute("cultivos", cultivoService.getAll());
            model.addAttribute("lotes", loteService.getAll());
            model.addAttribute("message", "Elegí Cultivo y Lote.");
            return "plantaciones/edit";
        }

        service.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/plantaciones";
    }

    // BORRAR
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        var e = service.get(id);
        if (e != null) {
            service.delete(e);
            ra.addFlashAttribute("message", "Eliminado OK");
        } else {
            ra.addFlashAttribute("message", "No existe la plantación " + id);
        }
        return "redirect:/plantaciones";
    }

    // BUSCAR por periodo (simple)
    @PostMapping("/search")
    public String search(@ModelAttribute("entity") Plantaciones filtro, Model model) {
        String periodo = filtro.getPeriodo() == null ? "" : filtro.getPeriodo().trim();
        var lista = periodo.isEmpty() ? service.getAll() : service.getlistPlantacionesPeriodo(periodo);
        model.addAttribute("entities", lista);
        model.addAttribute("entity", new Plantaciones());
        model.addAttribute("message", lista.isEmpty() ? "Sin resultados" : "");
        return "plantaciones/index";
    }
}

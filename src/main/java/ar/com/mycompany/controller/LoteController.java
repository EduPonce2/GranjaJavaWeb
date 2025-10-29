package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Lote;
import ar.com.mycompany.services.ILoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/lotes") // ⚠️ sin /mycompany acá
public class LoteController {

    private final ILoteService service;

    public LoteController(ILoteService service) {
        this.service = service;
    }

    // LISTAR (GET /mycompany/lotes)
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", service.getAll());
        model.addAttribute("entity", new Lote()); // para el buscador del index
        model.addAttribute("message", "");
        return "lotes/index";  // vista: .../lotes/index.html
    }

    // REFRESH
    @GetMapping("/refresh/")
    public String refresh() { return "redirect:/lotes"; }

    // NUEVO
    @GetMapping("/create/0")
    public String create(Model model) {
        model.addAttribute("entity", new Lote());
        model.addAttribute("message", "");
        return "lotes/edit";    // vista: .../lotes/edit.html
    }

    // EDITAR
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Lote e = service.get(id);
        if (e == null) {
            ra.addFlashAttribute("message", "No se encontró el lote " + id);
            return "redirect:/lotes";
        }
        model.addAttribute("entity", e);
        model.addAttribute("message", "");
        return "lotes/edit";
    }

    // GUARDAR (desde form HTML)
    @PostMapping("")
    public String save(@ModelAttribute("entity") Lote entity, RedirectAttributes ra) {
        service.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/lotes";
    }

    // BORRAR
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        Lote e = service.get(id);
        if (e != null) {
            service.delete(e);
            ra.addFlashAttribute("message", "Eliminado OK");
        } else {
            ra.addFlashAttribute("message", "No se encontró el lote " + id);
        }
        return "redirect:/lotes";
    }

    // BUSCAR (POST /lotes/search) — ajustá el campo según tu entidad
    @PostMapping("/search")
    public String search(@ModelAttribute("entity") Lote filtro, Model model) {
        String q = filtro.getDescrip() == null ? "" : filtro.getDescrip().trim();
        var lista = q.isEmpty() ? service.getAll() : service.findByDescrip(q);
        model.addAttribute("entities", lista);
        model.addAttribute("entity", new Lote());
        model.addAttribute("message", lista.isEmpty() ? "Sin resultados" : "");
        return "lotes/index";
    }
}

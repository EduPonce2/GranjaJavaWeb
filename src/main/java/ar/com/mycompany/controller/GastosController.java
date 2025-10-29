package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Gastos;
import ar.com.mycompany.entities.Plantaciones;
import ar.com.mycompany.services.IGastosService;
import ar.com.mycompany.services.IPlantacionesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/gastos") // => /mycompany/gastos
public class GastosController {

    private final IGastosService gastosService;
    private final IPlantacionesService plantacionesService;

    // ⚠️ El constructor debe llamarse IGUAL que la clase
    public GastosController(IGastosService gastosService,
                            IPlantacionesService plantacionesService) {
        this.gastosService = gastosService;
        this.plantacionesService = plantacionesService;
    }

    // LISTAR
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", gastosService.getAll());
        model.addAttribute("entity", new Gastos()); // para el buscador
        model.addAttribute("message", "");
        return "gastos/index"; // resources/gastos/index.html
    }

    // NUEVO
    @GetMapping("/create/0")
    public String create(Model model) {
        Gastos g = new Gastos();
        g.setPlantaciones(new Plantaciones()); // evita NPE con *{plantaciones.id}
        model.addAttribute("entity", g);
        model.addAttribute("plantaciones", plantacionesService.getAll());
        model.addAttribute("message", "");
        return "gastos/edit"; // resources/gastos/edit.html
    }

    // EDITAR
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Gastos g = gastosService.get(id);
        if (g == null) {
            ra.addFlashAttribute("message", "No se encontró el gasto " + id);
            return "redirect:/gastos";
        }
        if (g.getPlantaciones() == null) g.setPlantaciones(new Plantaciones());
        model.addAttribute("entity", g);
        model.addAttribute("plantaciones", plantacionesService.getAll());
        model.addAttribute("message", "");
        return "gastos/edit";
    }

    // GUARDAR (desde el form)
    @PostMapping("")
    public String save(@ModelAttribute("entity") Gastos entity, RedirectAttributes ra) {
        gastosService.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/gastos";
    }

    // BORRAR
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        Gastos g = gastosService.get(id);
        if (g != null) {
            gastosService.delete(g);
            ra.addFlashAttribute("message", "Eliminado OK");
        } else {
            ra.addFlashAttribute("message", "No se encontró el gasto " + id);
        }
        return "redirect:/gastos";
    }

    // BUSCAR (placeholder; si después querés filtrar por concepto lo cambiamos)
    @PostMapping("/search")
    public String search(@ModelAttribute("entity") Gastos filtro, Model model) {
        List<Gastos> lista = gastosService.getAll();
        model.addAttribute("entities", lista);
        model.addAttribute("entity", new Gastos());
        model.addAttribute("message", lista.isEmpty() ? "Sin resultados" : "");
        return "gastos/index";
    }
}

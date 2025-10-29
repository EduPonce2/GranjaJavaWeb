package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Compradores;
import ar.com.mycompany.services.ICompradoresService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/compradores")
public class CompradoresController {

    private final ICompradoresService service;

    public CompradoresController(ICompradoresService service) {
        this.service = service;
    }

    // LISTAR (GET /mycompany/compradores)
    @GetMapping
    public String index(Model model) {
        model.addAttribute("entities", service.getAll());
        model.addAttribute("entity", new Compradores()); // para el buscador del index
        model.addAttribute("message", "");
        return "compradores/index"; // templates/compradores/index.html
    }

    // REFRESH (GET /mycompany/compradores/refresh/)
    @GetMapping("/refresh/")
    public String refresh() {
        return "redirect:/compradores";
    }

    // NUEVO (GET /mycompany/compradores/create/0)
    @GetMapping("/create/0")
    public String create(Model model) {
        model.addAttribute("entity", new Compradores());
        model.addAttribute("message", "");
        return "compradores/edit"; // templates/compradores/edit.html
    }

    // EDITAR (GET /mycompany/compradores/edit/{id})
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        try {
            Compradores c = service.get(id);
            model.addAttribute("entity", c);
            model.addAttribute("message", "");
            return "compradores/edit";
        } catch (Exception e) {
            ra.addFlashAttribute("message", "No se encontró el comprador con id " + id);
            return "redirect:/compradores";
        }
    }

    // GUARDAR (POST /mycompany/compradores)
    @PostMapping
    public String save(@ModelAttribute("entity") Compradores entity, RedirectAttributes ra) {
        service.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/compradores";
    }

    // BORRAR (GET /mycompany/compradores/delete/{id})
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        try {
            var c = service.get(id);
            service.delete(c);
            ra.addFlashAttribute("message", "Eliminado OK");
        } catch (Exception e) {
            ra.addFlashAttribute("message", "No se pudo eliminar: " + e.getMessage());
        }
        return "redirect:/compradores";
    }

    // BUSCAR (POST /mycompany/compradores/search) - busca por nombre
    @PostMapping("/search")
    public String search(@ModelAttribute("entity") Compradores filtro, Model model) {
        String q = (filtro.getNombre() == null) ? "" : filtro.getNombre().trim();
        // Tu DAO usa LIKE, así que armamos el patrón con %...%
        var lista = (q.isEmpty()) ? service.getAll() : service.findByNombre("%" + q + "%");
        model.addAttribute("entities", lista);
        model.addAttribute("entity", new Compradores()); // limpio el form de búsqueda
        model.addAttribute("message", lista.isEmpty() ? "Sin resultados" : "");
        return "compradores/index";
    }
}

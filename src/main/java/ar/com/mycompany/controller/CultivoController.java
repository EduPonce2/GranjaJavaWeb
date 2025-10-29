package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Cultivo;
import ar.com.mycompany.services.ICultivoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cultivos")
public class CultivoController {

    private final ICultivoService service;
    public CultivoController(ICultivoService service) { this.service = service; }

    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", service.getAll());
        model.addAttribute("entity", new Cultivo());
        model.addAttribute("message", "");
        return "cultivos/index";
    }

    @GetMapping("/refresh/")
    public String refresh() { return "redirect:/cultivos"; }

    @GetMapping("/create/0")
    public String create(Model model) {
        model.addAttribute("entity", new Cultivo());
        model.addAttribute("message", "");
        return "cultivos/edit";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Cultivo e = service.get(id);
        if (e == null) { ra.addFlashAttribute("message", "No se encontró el cultivo " + id); return "redirect:/cultivos"; }
        model.addAttribute("entity", e);
        model.addAttribute("message", "");
        return "cultivos/edit";
    }

    @PostMapping("")
    public String save(@ModelAttribute("entity") Cultivo entity, RedirectAttributes ra) {
        service.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/cultivos";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        Cultivo e = service.get(id);
        ra.addFlashAttribute("message", e != null ? (service.delete(e) == null ? "Eliminado OK" : "No se pudo eliminar")
                : "No se encontró el cultivo " + id);
        return "redirect:/cultivos";
    }

    @PostMapping("/search")
    public String search(@ModelAttribute("entity") Cultivo filtro, Model model) {
        String q = filtro.getDescrip() == null ? "" : filtro.getDescrip().trim();
        var lista = q.isEmpty() ? service.getAll() : service.findByDescrip(q);
        model.addAttribute("entities", lista);
        model.addAttribute("entity", new Cultivo());
        model.addAttribute("message", lista.isEmpty() ? "Sin resultados" : "");
        return "cultivos/index";
    }
}

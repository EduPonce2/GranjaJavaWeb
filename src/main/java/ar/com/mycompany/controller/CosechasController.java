package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Cosechas;
import ar.com.mycompany.services.ICosechasService;
import ar.com.mycompany.services.IPlantacionesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cosechas")
public class CosechasController {

    private final ICosechasService cosechasService;
    private final IPlantacionesService plantacionesService;

    public CosechasController(ICosechasService cosechasService, IPlantacionesService plantacionesService) {
        this.cosechasService = cosechasService;
        this.plantacionesService = plantacionesService;
    }

    // LISTAR
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", cosechasService.getAll());
        model.addAttribute("message", "");
        return "cosechas/index"; // busca src/main/resources/cosechas/index.html
    }

    // NUEVO
    @GetMapping("/create/0")
    public String create(Model model) {
        model.addAttribute("entity", new Cosechas());
        model.addAttribute("plantaciones", plantacionesService.getAll()); // para el <select>
        model.addAttribute("message", "");
        return "cosechas/edit"; // src/main/resources/cosechas/edit.html
    }

    // EDITAR
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Cosechas e = cosechasService.get(id);
        if (e == null) {
            ra.addFlashAttribute("message", "No se encontró la cosecha " + id);
            return "redirect:/cosechas";
        }
        model.addAttribute("entity", e);
        model.addAttribute("plantaciones", plantacionesService.getAll());
        model.addAttribute("message", "");
        return "cosechas/edit";
    }

    // GUARDAR
    @PostMapping("")
    public String save(@ModelAttribute("entity") Cosechas entity, RedirectAttributes ra) {
        cosechasService.save(entity);
        ra.addFlashAttribute("message", "Guardado OK");
        return "redirect:/cosechas";
    }

    // BORRAR
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        Cosechas e = cosechasService.get(id);
        if (e != null) {
            cosechasService.delete(e);
            ra.addFlashAttribute("message", "Eliminado OK");
        } else {
            ra.addFlashAttribute("message", "No se encontró la cosecha " + id);
        }
        return "redirect:/cosechas";
    }
}


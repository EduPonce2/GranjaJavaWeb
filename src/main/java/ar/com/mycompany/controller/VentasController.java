package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Cultivo;
import ar.com.mycompany.entities.Compradores;
import ar.com.mycompany.entities.Ventas;
import ar.com.mycompany.services.ICultivoService;
import ar.com.mycompany.services.ICompradoresService;
import ar.com.mycompany.services.IVentasService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ventas") // => /mycompany/ventas por el context-path
public class VentasController {

    private final IVentasService ventasService;
    private final ICultivoService cultivoService;
    private final ICompradoresService compradoresService;

    // 👇 El constructor DEBE llamarse igual que la clase
    public VentasController(IVentasService ventasService,
                            ICultivoService cultivoService,
                            ICompradoresService compradoresService) {
        this.ventasService = ventasService;
        this.cultivoService = cultivoService;
        this.compradoresService = compradoresService;
    }

    // LISTAR
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("entities", ventasService.getAll());
        model.addAttribute("entity", new Ventas());
        return "ventas/index";
    }

    // NUEVO
    @GetMapping("/create/0")
    public String create(Model model) {
        Ventas v = new Ventas();
        v.setCultivo(new Cultivo());
        v.setCompradores(new Compradores());
        model.addAttribute("entity", v);
        model.addAttribute("cultivos", cultivoService.getAll());
        model.addAttribute("compradores", compradoresService.getAll());
        return "ventas/edit";
    }

    // EDITAR
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Ventas v = ventasService.get(id);
        if (v == null) {
            ra.addFlashAttribute("message", "Venta no encontrada");
            return "redirect:/ventas";
        }
        if (v.getCultivo() == null) v.setCultivo(new Cultivo());
        if (v.getCompradores() == null) v.setCompradores(new Compradores());
        model.addAttribute("entity", v);
        model.addAttribute("cultivos", cultivoService.getAll());
        model.addAttribute("compradores", compradoresService.getAll());
        return "ventas/edit";
    }

    // GUARDAR (form HTML)
    @PostMapping("")
    public String save(@ModelAttribute("entity") Ventas v, RedirectAttributes ra) {
        ventasService.save(v);
        ra.addFlashAttribute("message", "Venta guardada ✔");
        return "redirect:/ventas";
    }

    // BORRAR
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        Ventas v = ventasService.get(id);
        if (v != null) {
            ventasService.delete(v);
            ra.addFlashAttribute("message", "Venta eliminada 🗑");
        } else {
            ra.addFlashAttribute("message", "Venta inexistente");
        }
        return "redirect:/ventas";
    }

    @GetMapping("/refresh")
    public String refresh() { return "redirect:/ventas"; }
}

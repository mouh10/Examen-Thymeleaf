package com.example.demo.controller;

import com.example.demo.entity.Classe;
import com.example.demo.service.ClasseService;
import com.example.demo.service.SectorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/classes")
public class ClasseController {

    private final ClasseService classeService;
    private final SectorService sectorService;

    public ClasseController(ClasseService classeService, SectorService sectorService) {
        this.classeService = classeService;
        this.sectorService = sectorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("classes", classeService.findAll());
        model.addAttribute("classe", new Classe());
        model.addAttribute("sectors", sectorService.findAll());
        return "classe-list";
    }

    @PostMapping
    public String create(@ModelAttribute("classe") @Valid Classe classe,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("classes", classeService.findAll());
            model.addAttribute("sectors", sectorService.findAll());
            return "classe-list";
        }
        classeService.save(classe);
        return "redirect:/classes";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model) {
        Classe classe = classeService.findById(id);
        if (classe == null) {
            return "redirect:/classes";
        }

        model.addAttribute("classe", classe);                   // objet à éditer
        model.addAttribute("classes", classeService.findAll()); // liste complète pour le tableau
        model.addAttribute("sectors", sectorService.findAll()); // dropdown
        return "classe-list";
    }


    @PostMapping("/{id}/edit")
    public String update(@PathVariable Integer id,
                         @ModelAttribute("classe") @Valid Classe classe,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("classes", classeService.findAll());
            model.addAttribute("sectors", sectorService.findAll());
            return "classe-list";
        }
        Classe existing = classeService.findById(id);
        if (existing != null) {
            existing.setName(classe.getName());
            existing.setSector(classe.getSector());
            classeService.save(existing);
        }
        return "redirect:/classes";
    }


    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        classeService.delete(id);
        return "redirect:/classes";
    }
}

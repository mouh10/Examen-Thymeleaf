package com.example.demo.controller;

import com.example.demo.entity.Sector;
import com.example.demo.service.SectorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sectors")
public class SectorController {

    private final SectorService service;

    public SectorController(SectorService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("sectors", service.findAll());
        model.addAttribute("sector", new Sector());
        return "sector-list";
    }

    @PostMapping
    public String create(@ModelAttribute("sector") @Valid Sector sector,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("sectors", service.findAll());
            return "sector-list";
        }
        service.save(sector);
        return "redirect:/sectors";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model) {
        Sector sector = service.findById(id);
        if (sector == null) {
            return "redirect:/sectors";
        }
        model.addAttribute("sector", sector);
        model.addAttribute("sectors", service.findAll()); // Pour la liste
        return "sector-list";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Integer id,
                         @ModelAttribute("sector") @Valid Sector sector,
                         BindingResult br,
                         Model model) {
        if (br.hasErrors()) {
            model.addAttribute("sectors", service.findAll());
            return "sector-list";
        }

        Sector existing = service.findById(id);
        if (existing != null) {
            existing.setName(sector.getName());
            service.save(existing);  // on met à jour l’objet existant
        }

        return "redirect:/sectors";
    }


    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/sectors";
    }
}

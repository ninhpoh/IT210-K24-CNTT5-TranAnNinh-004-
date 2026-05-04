package com.medisoft.it210k24cntt5trananninh0040405.controller;

import com.medisoft.it210k24cntt5trananninh0040405.model.dto.ComponentCategoryDTO;
import com.medisoft.it210k24cntt5trananninh0040405.service.ComponentCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/component_category")
public class ComponentCategoryController {
    @Autowired
    public ComponentCategoryService componentCategoryService;

    @GetMapping
    public String showComponentCategory(Model model) {
        model.addAttribute("componentCategories", componentCategoryService.findAll());
        return "component_category";
    }

    @GetMapping("/add")
    public String addComponent(Model model) {
        model.addAttribute("componentDTO", new ComponentCategoryDTO());
        return "add_component";
    }

    @PostMapping("/add")
    public String addComponent(@Valid @ModelAttribute("componentDTO") ComponentCategoryDTO componentCategoryDTO,
                               BindingResult bindingResult,Model model) {
        if (bindingResult.hasErrors()) {
            return "add_component";
        }
        componentCategoryService.addComponent(componentCategoryDTO);
        return "redirect:/component_category";
    }

    @GetMapping("/edit/{id}")
    public String editComponent(@PathVariable("id") Long id, Model model) {
        model.addAttribute("componentDTO", componentCategoryService.findById(id));
        return "edit_component";
    }

    @PostMapping("/edit/{id}")
    public String updateComponent(@PathVariable Long id ,@Valid @ModelAttribute("componentDTO") ComponentCategoryDTO componentCategoryDTO,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit_component";
        }
        componentCategoryService.updateComponent(id,componentCategoryDTO);
        return "redirect:/component_category";
    }

    @GetMapping("/delete/{id}")
    public String deleteComponent(@PathVariable("id") Long id){
        componentCategoryService.deleteComponent(id);
        return "redirect:/component_category";
    }
}


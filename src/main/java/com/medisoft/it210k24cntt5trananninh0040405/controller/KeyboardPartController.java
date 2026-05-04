package com.medisoft.it210k24cntt5trananninh0040405.controller;

import com.medisoft.it210k24cntt5trananninh0040405.model.entity.KeyboardPart;
import com.medisoft.it210k24cntt5trananninh0040405.service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/keyboard_part")
public class KeyboardPartController {
    @Autowired
    private KeyboardPartService keyboardPartService;

    @GetMapping()
    public String keyboardPart(Model model) {
        model.addAttribute("keyboardParts", keyboardPartService.findAll());
        return "keyboard_part";
    }

    @GetMapping("/add")
    public String keyboardPartAdd() {
        return "add_keyboard";
    }

//    @PostMapping("/add")
}

package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("textHello", "Hello josef from about page");
        model.addAttribute("tempatTanggalLahir", "Doloksanggul, 5 September 2006");
        model.addAttribute("alamat", "Doloksanggul, Sumatera Utara");
        model.addAttribute("email", "munthej05@gmail.com");
        model.addAttribute("noTelepon", "0821-8138-8465");
        model.addAttribute("pendidikan", "S1 Teknik Informatika(in progress)");
        model.addAttribute("hobi", "Watch F1");
        return "about";
    }
}

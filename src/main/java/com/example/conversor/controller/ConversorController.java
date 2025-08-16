package com.example.conversor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConversorController {

    @GetMapping("/")
    public String index(Model model, @RequestParam(required=false) String monto, @RequestParam(required=false) String moneda) {
        if (monto != null && moneda != null) {
            double valor = Double.parseDouble(monto);
            double resultado = valor * 800; // Ejemplo: USD a CLP
            model.addAttribute("resultado", resultado);
        }
        return "index";
    }
}
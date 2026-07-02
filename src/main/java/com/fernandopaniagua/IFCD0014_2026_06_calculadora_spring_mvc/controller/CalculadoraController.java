package com.fernandopaniagua.IFCD0014_2026_06_calculadora_spring_mvc.controller;

import com.fernandopaniagua.IFCD0014_2026_06_calculadora_spring_mvc.service.ICalculadoraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculadoraController {
    private ICalculadoraService calculadoraService;

    public CalculadoraController(ICalculadoraService calculadoraService) {
        this.calculadoraService=calculadoraService;
    }

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam("sumando1") int sumando1, @RequestParam("sumando2") int sumando2, Model model) {
        int resultado = this.calculadoraService.sumar(sumando1, sumando2);
        model.addAttribute("sumando1", sumando1);
        model.addAttribute("sumando2", sumando2);
        model.addAttribute("resultado", resultado);
        return "resultado";
    }

}

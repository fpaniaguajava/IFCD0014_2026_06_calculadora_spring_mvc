package com.fernandopaniagua.IFCD0014_2026_06_calculadora_spring_mvc.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraServiceImpl implements ICalculadoraService {
    @Override
    public int sumar(int sumando1, int sumando2) {
        return sumando1 + sumando2;
    }
}

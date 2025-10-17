package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class MathService {

    public double calcularHipotenusa(double cat1, double cat2) throws RuntimeException {

        if(cat1 <0 || cat2<0){
            System.out.println("error1");
            throw new RuntimeException("Error al introducir algun cateto, no puede ser un numero negativo");
        }
        if(cat1>1000 || cat2>1000){
            System.out.println("error2");
            throw new RuntimeException("Error al introducir algun cateto, no puede ser un numero mayor de 1000");
        }
        return Math.sqrt(Math.pow(cat1, 2)+Math.pow(cat2, 2));
    }
}

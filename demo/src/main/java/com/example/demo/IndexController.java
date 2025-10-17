package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class IndexController {

    @Autowired
    private MathService mathService;

    private String txtError = null;

    @GetMapping({"/index","/","","/home"})
    public String showList(Model model) {
        if(txtError !=null){
            model.addAttribute("txtError", txtError);
            txtError = null;
        }
        return "index";
    }

    @GetMapping("/calcularHipotenusa/{cat1}/{cat2}")
    public String showHipotenusa(@PathVariable String cat1, @PathVariable String cat2, Model model) {
        double c1,c2;
        try{
            c1 = Double.parseDouble(cat1);
            c2 = Double.parseDouble(cat2);
            model.addAttribute("resultado", mathService.calcularHipotenusa(c1,c2));
            return "resultadoView";
        }catch(NumberFormatException nfe){
            txtError = "Error al introducir algun cateto, no puede ser una letra";
            return "redirect:/home";
        }catch(RuntimeException ex){
            txtError = ex.getMessage();
            return "redirect:/home";
        }
    }
    
}


// APUNTES
// el @Scope("session") se añade en el service
// un service es la logica de negocio, vemos lo que pide el cliente, metodos
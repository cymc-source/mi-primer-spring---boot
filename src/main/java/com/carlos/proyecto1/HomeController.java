/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carlos.proyecto1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


/**
 *
 * @author yanier
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home"; // busca home.html en templates
    }

    @GetMapping("/pruebas")
    public String pruebas() {
        return "index"; // busca index.html en templates
    }
}

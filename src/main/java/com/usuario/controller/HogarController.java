package com.usuario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usuario.model.Hogar;
import com.usuario.service.HogarService;

@RestController
@RequestMapping("/hogares")
public class HogarController {
  @Autowired
  private HogarService hogarService;


    @PostMapping
    public String almacenar(@RequestBody Hogar hogar){
        return hogarService.almacenar(hogar);
    }

    @GetMapping
    public List<Hogar> listar(){
        return hogarService.listar();
    }
}

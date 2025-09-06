/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.ColoniaJPADAOImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("coloniaApi")
public class ColoniaRestController {
     @Autowired
    private ColoniaJPADAOImplementation coloniaDAOJPAImplementation;

    @GetMapping()
    public ResponseEntity GetAll() {
        Result result = coloniaDAOJPAImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("byMunicipio/{IdMunicipio}")
    public ResponseEntity GetByMunicipio(@PathVariable int IdMunicipio) {
        Result result = coloniaDAOJPAImplementation.GetByIdMunicipio(IdMunicipio);
        return ResponseEntity.status(result.status).body(result);
    }
}

package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.PaisJPADAOImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("paisApi")
public class PaisRestController {
    
    @Autowired
    private PaisJPADAOImplementation  paisJPADAOImplementation;
    
    @GetMapping()
    public ResponseEntity GetAll() {
        Result result = paisJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }
}


package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.RolJPADAOImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("rolApi")
public class RolRestController {
    
    @Autowired
    private RolJPADAOImplementation rolDAOJPAImplementation;

    @GetMapping()
    public ResponseEntity GetAll() {
        Result result = rolDAOJPAImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }
}

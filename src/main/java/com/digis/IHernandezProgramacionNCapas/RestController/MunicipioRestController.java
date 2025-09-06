
package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.MunicipioJPADAOImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("municipioApi")
public class MunicipioRestController {
    
    @Autowired
    private MunicipioJPADAOImplementation municipioJPADAOImplementation;

    @GetMapping()
    public ResponseEntity GetAll() {
        Result result = municipioJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }
    
    @GetMapping("/byEstado/{IdEstado}")
    public ResponseEntity GetByEstado(@PathVariable int IdEstado) {
        Result result = municipioJPADAOImplementation.GetByIdEstado(IdEstado);
        return ResponseEntity.status(result.status).body(result);
    }
}

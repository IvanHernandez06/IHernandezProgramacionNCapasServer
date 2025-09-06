package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPADAO.UsuarioJPADAOImplementation;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("usuarioApi")
public class UsuarioRestController {

    @Autowired
    private UsuarioJPADAOImplementation usuarioJPADAOImplementation;

    @GetMapping()
    public ResponseEntity GetAll() {
        Result result;
        result = usuarioJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);

    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity Add(@PathVariable("idUsuario") int idUsuario) {
        Result result;
        result = usuarioJPADAOImplementation.GetDetail(idUsuario);
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("Delete/{idUsuario}")
    public ResponseEntity Delete(@PathVariable("idUsuario") int idUsuario) {

        Result result;
        result = usuarioJPADAOImplementation.Delete(idUsuario);
        return ResponseEntity.status(result.status).body(result);
    }
    
    @PatchMapping("/estatus/{IdUsuario}")
    public ResponseEntity LogicalDelete(@PathVariable int IdUsuario) {
        Result result = usuarioJPADAOImplementation.BajaLogica(IdUsuario);
        return ResponseEntity.status(result.status).body(result);
    }
    
//Probar
    @PostMapping()
    public ResponseEntity Add(@RequestBody UsuariosJPA usuario) {
        Result result;
        result = usuarioJPADAOImplementation.Add(usuario);
        return ResponseEntity.status(result.status).body(result);
    }
//Probar
    @PutMapping("/{IdUsuario}")
    public ResponseEntity Update(@PathVariable int IdUsuario,
            @RequestBody UsuariosJPA usuario) {
        usuario.setIdUsuario(IdUsuario);
        Result result = usuarioJPADAOImplementation.Update(usuario);
        return ResponseEntity.status(result.status).body(result);
    }
   
}

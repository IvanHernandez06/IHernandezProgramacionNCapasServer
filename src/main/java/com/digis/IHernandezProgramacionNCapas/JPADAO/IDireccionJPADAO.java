
package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;

public interface IDireccionJPADAO {
    
    Result GetById(int idDireccion);
//    
//    Result update(Usuarios usuarioML);
//    
//    Result Add(Usuarios usuario);
//    
//    Result Update(Direccion direccion, int IdDireccion);
//    
//
    Result Delete(int IdDireccion);
}

package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;

public interface IUsuarioJPADAO {

    Result GetAll();//Trae a todos los Usuarios

    Result GetDetail(int idUsuario);//Trae los detalles de un Usuario en especifico

    Result Add(UsuariosJPA  usuarioML);//Agrega
//    
//    
    Result Delete (int IdUsuario);//Elimina
//    
//    
    Result Update(UsuariosJPA usuarioML);
//
    Result BajaLogica(int IdUsuario);
}

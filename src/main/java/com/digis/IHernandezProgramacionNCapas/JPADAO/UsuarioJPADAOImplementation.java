package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioJPADAOImplementation implements IUsuarioJPADAO {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetAll() {
        Result result = new Result();

        try {

            TypedQuery<UsuariosJPA> queryUsuarios
                    = entityManager.createQuery("FROM Usuarios ORDER BY IdUsuario",
                            UsuariosJPA.class);

            result.object = queryUsuarios.getResultList();
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;

        }

        return result;
    }

    @Override
    public Result GetDetail(int idUsuario) {
        Result result = new Result();
        try {
            UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, idUsuario);
            result.object = usuarioJPA;
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Delete(int IdUsuario) {
        Result result = new Result();
        try {

            UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, IdUsuario);
            entityManager.remove(usuarioJPA);
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }

        return result;
    }

    @Transactional
    @Override
    public Result Update(UsuariosJPA usuarioML) {

        Result result = new Result();
        try {
            UsuariosJPA usuarioBD = entityManager.find(UsuariosJPA.class, usuarioML.getIdUsuario());
            if (usuarioBD != null) {
                usuarioBD.setNombre(usuarioML.getNombre());
                usuarioBD.setApellidoPaterno(usuarioML.getApellidoPaterno());
                usuarioBD.setApellidoMaterno(usuarioML.getApellidoMaterno());
                usuarioBD.setCelular(usuarioML.getCelular());
                usuarioBD.setTelefono(usuarioML.getTelefono());
                usuarioBD.setEmail(usuarioML.getEmail());
                usuarioBD.setCurp(usuarioML.getCurp());
                usuarioBD.setFechaNacimiento(usuarioML.getFechaNacimiento());
                usuarioBD.setSexo(usuarioML.getSexo());
                usuarioBD.setPassword(usuarioML.getPassword());
                usuarioBD.setUsername(usuarioML.getUsername());
                usuarioBD.RolML.setIdRol(usuarioML.RolML.getIdRol());

                entityManager.merge(usuarioBD);
                result.status = 200;
                } else {
                result.status = 400;
                result.errorMessage = "Usuario no existe";
            }
            }catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }
            return result;
        }

//    Actualiza datos personales del Usuario
        @Transactional
        @Override
        public Result Add(UsuariosJPA usuarioML){
         Result result = new Result();
        try {
            entityManager.persist(usuarioML);
            result.correct = true;
            result.status = 200;

            } catch (Exception e) {
                result.correct = false;
                result.e = e;
                result.errorMessage = e.getLocalizedMessage();
                result.status = 500;
            }

            return result;
        }

        
        @Transactional
        @Override
        public Result BajaLogica
        (int IdUsuario
        
            ) {
        Result result = new Result();

            try {

                UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, IdUsuario);
                usuarioJPA.setEstatus(usuarioJPA.getEstatus() == 1 ? 0 : 1);
                entityManager.merge(usuarioJPA);
                result.status = 200;

            } catch (Exception e) {
                result.correct = false;
                result.errorMessage = e.getLocalizedMessage();
                result.e = e;
                result.status = 500;
            }

            return result;
        }
    }

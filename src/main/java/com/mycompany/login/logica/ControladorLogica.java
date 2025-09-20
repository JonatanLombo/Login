
package com.mycompany.login.logica;

import com.mycompany.login.persistencia.ControladorPersistencia;
import java.util.List;

public class ControladorLogica {
    
    ControladorPersistencia controlPersis = new ControladorPersistencia();

    public Usuario validarUsuario(String usuario, String contrasenia) {
        Usuario usr = null;
        List<Usuario> listaUsuarios = controlPersis.traerUsuarios();
        for(Usuario usua: listaUsuarios){
            if(usua.getNombreUsuario().equals(usuario)){
                if(usua.getContrasenia().equals(contrasenia)){
                   //mensaje = "Credenciales correctas. Bienvenido(a)";
                   usr = usua;
                   return usr;
                }
                else{
                   // mensaje = "Contraseña incorrecta";
                   usr = null;
                   return usr;
                }    
            }
            else{
               // mensaje = "Usuario no registrado en la BD";
                usr = null;
            }
        }
        return usr;
    }

    public List<Usuario> traerUsuarios() {
        
        return controlPersis.traerUsuarios();
    }

    public List<Rol> traerRoles() {
        return controlPersis.traerRoles();
    }

    public void crearUsuario(String usuario, String contrasenia, String rolRecibido) {
        Usuario usua = new Usuario();
        usua.setNombreUsuario(usuario);
        usua.setContrasenia(contrasenia);
        
        Rol rolEncontrado = new Rol();
        rolEncontrado = this.traerRol(rolRecibido);
        if(rolEncontrado!=null){
            usua.setUnRol(rolEncontrado);
        }
        controlPersis.crearUsuario(usua);
    }

    private Rol traerRol(String rolRecibido) {
        //Busca en los obejtos de rol
        List<Rol> listaRoles = controlPersis.traerRoles();
        //Recorre la lista y retorna el rol recibido
        for(Rol rol: listaRoles){
            if(rol.getNombreRol().equals(rolRecibido)){
                return rol;
            }
        }
        return null;
    }

    public void borrarUsuario(int id_usuario) {
        controlPersis.borrarUsuario(id_usuario);
    }

    public Usuario traerUsuario(int id_usuario) {
        return controlPersis.traerUsuario(id_usuario);
    }

    public void editarUsuario(Usuario usua, String usuario, String contrasenia, String rolRecibido) {
        usua.setNombreUsuario(usuario);
        usua.setContrasenia(contrasenia);
        
        Rol rolEncontrado = new Rol();
        rolEncontrado = this.traerRol(rolRecibido);
        if(rolEncontrado!=null){
            usua.setUnRol(rolEncontrado);
        }
        controlPersis.editarUsuario(usua);    
    }

    
}

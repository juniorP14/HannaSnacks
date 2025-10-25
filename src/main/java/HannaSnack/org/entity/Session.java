package HannaSnack.org.entity;

import java.util.ArrayList;
import java.util.List;

import HannaSnack.org.enums.Rol;
import jakarta.servlet.http.HttpSession;

public class Session {

    private HttpSession session;

    public Session(HttpSession session) {
        this.session = session;
    }

    public void agregarUsuario(Usuario usuario) {
    	List<DetallePedido> detalles = new ArrayList<DetallePedido>();
        usuario.setPassword(null);
        session.setAttribute("usuario", usuario);
        session.setAttribute("detalles", detalles);
    }
    
    public int obtenerIdUsuario() {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        return usuario != null ? usuario.getIdUsuario() : -1;
    }

    public Rol obtenerRol() {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario != null && usuario.getRol() != null) {
            try {
                return Rol.valueOf(usuario.getRol());
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }
    
    public void cerrarSesion() {
        if (session != null) {
            session.invalidate();
        }
    }

}

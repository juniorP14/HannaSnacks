package HannaSnack.org.utils;

import HannaSnack.org.entity.Usuario;
import HannaSnack.org.enums.Rol;
import jakarta.servlet.http.HttpSession;

public class GestorUsuarios {

    public static boolean autenticado(HttpSession session) {
        if (session == null) return false;

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        return usuario != null;
    }

    public static boolean autenticado(HttpSession session, Rol... roles) {
        if (session == null) return false;

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null || usuario.getRol() == null) return false;

        Rol rolUsuario;
        try {
            rolUsuario = Rol.valueOf(usuario.getRol());
        } catch (IllegalArgumentException e) {
            return false;
        }

        for (Rol rolPermitido : roles) {
            if (rolUsuario == rolPermitido) return true;
        }

        return false;
    }
}

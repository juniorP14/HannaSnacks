package HannaSnack.org.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import HannaSnack.org.entity.Usuario;

@Component
public interface UsuarioUseCase {

	public List<Usuario> listarUsuario();
	public Integer registrarUsuario(Usuario usuario);
	public Integer actualizarUsuario(Usuario usuario);
	public Usuario obtenerUsuario(Integer idUsuario);
	public Usuario validarUsuario(String username, String password);
}

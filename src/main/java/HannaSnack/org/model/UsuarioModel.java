package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HannaSnack.org.entity.Usuario;
import HannaSnack.org.repository.UsuarioRepository;
import HannaSnack.org.usecase.UsuarioUseCase;

@Service
public class UsuarioModel implements UsuarioUseCase{

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Override
	public List<Usuario> listarUsuario() {
		return usuarioRepository.findAll();
	}

	@Override
	public Integer registrarUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario).getIdUsuario();
	}

	@Override
	public Integer actualizarUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario).getIdUsuario();
	}

	@Override
	public Usuario obtenerUsuario(Integer idUsuario) {
		return usuarioRepository.findById(idUsuario).orElse(null);
	}

	@Override
	public Usuario validarUsuario(String username, String password) {
		
		return usuarioRepository.validarUsuario(username, password);
	}

}

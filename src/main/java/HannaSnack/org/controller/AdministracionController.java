package HannaSnack.org.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import HannaSnack.org.entity.Usuario;
import HannaSnack.org.usecase.UsuarioUseCase;

@Controller
@RequestMapping("/administracion")
public class AdministracionController {

	@Autowired
	private UsuarioUseCase usuarioUseCase;

	// MANTENIMIENTO DE USUARIOS
	@GetMapping("/listarUsuario")
	public String listarUsuario(Model model) {
		
		model.addAttribute("usuarios", usuarioUseCase.listarUsuario());
		return "listarUsuario";
	}
	
	@GetMapping("/registrarUsuario")
	public String registrarUsuario(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "registrarUsuario";
	}
	
	@PostMapping("/registrarUsuario")
	public String registrarUsuario(@ModelAttribute Usuario usuario) {
		usuarioUseCase.registrarUsuario(usuario);
		return "redirect:/administracion/listarUsuario";
	}
	
	@GetMapping("/editarUsuario/{idUsuario}")
	public String editarUsuario(Model model, @PathVariable Integer idUsuario) {
		Usuario usuario = usuarioUseCase.obtenerUsuario(idUsuario);
		if(usuario == null) {
			return "redirect:/administracion/listarUsuario";
		}
		model.addAttribute("usuario", usuario);
		return "editarUsuario";
	}
	
	@PostMapping("/editarUsuario")
	public String editarUsuario(@ModelAttribute Usuario usuario) {
		usuarioUseCase.actualizarUsuario(usuario);
		return "redirect:/administracion/listarUsuario";
	}
}

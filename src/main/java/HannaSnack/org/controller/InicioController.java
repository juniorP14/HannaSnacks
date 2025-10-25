package HannaSnack.org.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import HannaSnack.org.entity.Session;
import HannaSnack.org.entity.Usuario;
import HannaSnack.org.enums.Rol;
import HannaSnack.org.usecase.UsuarioUseCase;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/aplicacion")
public class InicioController {

	@Autowired
	private UsuarioUseCase usuarioUseCase;
	
	@GetMapping({"/index", "/base", "main"})
	public String index() {
		return "index";
	}
	
	// INICIO DE SESION
	
	@GetMapping("/iniciarSession")
	public String iniciarSession() {
		return "iniciarSession";
	}
	
	@PostMapping("/iniciarSession")
	public String iniciarSession(HttpSession httpSession, @RequestParam String username, @RequestParam String password) {
		Usuario usuario = usuarioUseCase.validarUsuario(username, password);
		if(usuario == null) {
			return "redirect:/aplicacion/iniciarSession";
		}
		Session session = new Session(httpSession);
		session.agregarUsuario(usuario);
		return "redirect:/aplicacion/index";
	}
	
	// REGISTRO 
	
	@GetMapping("/registroSession")
	public String registroSession(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "registroSession";
	}
	
	@PostMapping("/registroSession")
	public String registroSession(@ModelAttribute Usuario usuario, HttpSession httpSession) {
		usuario.setRol(Rol.Cliente.toString());
		usuarioUseCase.registrarUsuario(usuario);
		Session session = new Session(httpSession);
		session.agregarUsuario(usuario);
		return "redirect:/aplicacion/index";
	}
	
	@PostMapping("/cerrarSession")
	public String cerrarSession(HttpSession httpSession) {
		Session session = new Session(httpSession);
		session.cerrarSesion();
		return "redirect:/aplicacion/index";
	}
	
	// APARTADO VISTAS SECUNDARIAS
	@GetMapping("/nosotros")
	public String nosotros() {
		return "nosotros";
	}
}

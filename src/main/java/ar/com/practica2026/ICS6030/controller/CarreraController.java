package ar.com.practica2026.ICS6030.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ar.com.practica2026.ICS6030.entity.Carrera;
import ar.com.practica2026.ICS6030.service.CarreraService;

@Controller
@RequestMapping("/carreras")
public class CarreraController {

	private final CarreraService carreraService;

	public CarreraController(CarreraService carreraService) {
		this.carreraService = carreraService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("carreras", carreraService.listarTodas());
		return "carreras/listCarreras";
	}

	@GetMapping("/nueva")
	public String nueva(Model model) {
		model.addAttribute("carrera", new Carrera());
		return "carreras/formCarrera";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable("id") Long id, Model model) {
		model.addAttribute("carrera", carreraService.buscarPorId(id));
		return "carreras/formCarrera";
	}

	@PostMapping("/guardar")
	public String guardar(Carrera carrera) {
		carreraService.guardar(carrera);
		return "redirect:/carreras";
	}

	@PostMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id, Model model) {
		String error = carreraService.eliminar(id);

		if (error != null) {
			model.addAttribute("error", error);
			model.addAttribute("carreras", carreraService.listarTodas());
			return "carreras/listCarreras";
		}

		return "redirect:/carreras";
	}

}
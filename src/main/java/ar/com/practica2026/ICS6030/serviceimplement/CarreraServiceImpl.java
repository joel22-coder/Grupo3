package ar.com.practica2026.ICS6030.serviceimplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.practica2026.ICS6030.entity.Carrera;
import ar.com.practica2026.ICS6030.entity.Materia;
import ar.com.practica2026.ICS6030.entity.PlanEstudio;
import ar.com.practica2026.ICS6030.repository.CarreraRepository;
import ar.com.practica2026.ICS6030.service.CarreraService;
import ar.com.practica2026.ICS6030.service.HorarioService;
import ar.com.practica2026.ICS6030.service.MateriaService;

@Service
public class CarreraServiceImpl implements CarreraService {

	private final CarreraRepository carreraRepository;
	private final MateriaService materiaService;
	private final HorarioService horarioService;

	public CarreraServiceImpl(CarreraRepository carreraRepository, MateriaService materiaService,
			HorarioService horarioService) {

		this.carreraRepository = carreraRepository;
		this.materiaService = materiaService;
		this.horarioService = horarioService;
	}

	@Override
	public List<Carrera> listarTodas() {
		return carreraRepository.findAll();
	}

	@Override
	public Carrera buscarPorId(Long id) {
		return carreraRepository.findById(id).orElse(null);
	}

	@Override
	public void guardar(Carrera carrera) {
		carreraRepository.save(carrera);
	}

	@Override
	@Transactional
	public String eliminar(Long id) {
		Carrera carrera = buscarPorId(id);

		if (carrera == null) {
			return "La carrera no existe.";
		}

		for (PlanEstudio plan : carrera.getPlanes()) {
			List<Materia> materias = materiaService.listarPorPlan(plan);

			if (!horarioService.listarPorMaterias(materias).isEmpty()) {
				return "No se puede eliminar la carrera " + carrera.getNombre()
						+ " porque tiene materias con horarios cargados.";
			}
		}

		carreraRepository.deleteById(id);
		return null;
	}

}
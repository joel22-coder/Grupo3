package ar.com.practica2026.ICS6030.serviceimplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.practica2026.ICS6030.entity.Materia;
import ar.com.practica2026.ICS6030.entity.PlanEstudio;
import ar.com.practica2026.ICS6030.repository.MateriaRepository;
import ar.com.practica2026.ICS6030.service.HorarioService;
import ar.com.practica2026.ICS6030.service.MateriaService;

@Service
public class MateriaServiceImpl implements MateriaService {
	private final MateriaRepository materiaRepository;
	private final HorarioService horarioService;

	public MateriaServiceImpl(MateriaRepository materiaRepository,
	        HorarioService horarioService) {
	    this.materiaRepository = materiaRepository;
	    this.horarioService = horarioService;
	}

	@Override
	public List<Materia> listarTodas() {
		return materiaRepository.findAll();
	}

	@Override
	public List<Materia> listarPorPlan(PlanEstudio planEstudio) {
		return materiaRepository.findByPlanEstudioOrderByCursoAsc(planEstudio);
	}

	@Override
	public Materia buscarPorId(Long id) {
		return materiaRepository.findById(id).orElse(null);
	}

	@Override
	public void guardar(Materia materia) {
		materiaRepository.save(materia);
	}

	@Override
	@Transactional
	public String eliminar(Long id) {
		Materia materia = buscarPorId(id);

		if (materia == null) {
			return "La materia no existe.";
		}

		if (!horarioService.listarPorMateria(materia).isEmpty()) {
			return "No se puede eliminar " + materia.getNombre() + " porque tiene horarios cargados.";
		}

		materiaRepository.deleteById(id);
		return null;
	}
}
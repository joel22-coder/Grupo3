package ar.com.practica2026.ICS6030.serviceimplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.practica2026.ICS6030.entity.Materia;
import ar.com.practica2026.ICS6030.entity.PlanEstudio;
import ar.com.practica2026.ICS6030.repository.PlanEstudioRepository;
import ar.com.practica2026.ICS6030.service.HorarioService;
import ar.com.practica2026.ICS6030.service.MateriaService;
import ar.com.practica2026.ICS6030.service.PlanEstudioService;

@Service
public class PlanEstudioServiceImpl implements PlanEstudioService {

	private final PlanEstudioRepository planEstudioRepository;
	private final MateriaService materiaService;
	private final HorarioService horarioService;

	public PlanEstudioServiceImpl(
	        PlanEstudioRepository planEstudioRepository,
	        MateriaService materiaService,
	        HorarioService horarioService) {

	    this.planEstudioRepository = planEstudioRepository;
	    this.materiaService = materiaService;
	    this.horarioService = horarioService;
	}

	@Override
	public List<PlanEstudio> listarTodos() {
		return planEstudioRepository.findAll();
	}

	@Override
	public PlanEstudio buscarPorId(Long id) {
		return planEstudioRepository.findById(id).orElse(null);
	}

	@Override
	public void guardar(PlanEstudio planEstudio) {
		planEstudioRepository.save(planEstudio);
	}

	@Override
	@Transactional
	public String eliminar(Long id) {
	    PlanEstudio plan = buscarPorId(id);

	    if (plan == null) {
	        return "El plan de estudio no existe.";
	    }

	    List<Materia> materias = materiaService.listarPorPlan(plan);

	    if (!horarioService.listarPorMaterias(materias).isEmpty()) {
	        return "No se puede eliminar el plan " + plan.getNombre()
	                + " porque tiene materias con horarios cargados.";
	    }

	    planEstudioRepository.deleteById(id);
	    return null;
	}

}

package ar.com.practica2026.ICS6030.serviceimplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.practica2026.ICS6030.entity.Horario;
import ar.com.practica2026.ICS6030.entity.Materia;
import ar.com.practica2026.ICS6030.repository.HorarioRepository;
import ar.com.practica2026.ICS6030.service.HorarioService;

@Service
public class HorarioServiceImpl implements HorarioService {

	private final HorarioRepository horarioRepository;

	public HorarioServiceImpl(HorarioRepository horarioRepository) {
		this.horarioRepository = horarioRepository;
	}

	@Override
	public List<Horario> listarTodos() {
		return horarioRepository.findAll();
	}

	@Override
	public List<Horario> listarPorMateria(Materia materia) {
		return horarioRepository.findByMateria(materia);
	}

	@Override
	public List<Horario> listarPorMaterias(List<Materia> materias) {
		return horarioRepository.findByMateriaIn(materias);
	}

	@Override
	public Horario buscarPorId(Long id) {
		return horarioRepository.findById(id).orElse(null);
	}

	@Override
	@Transactional
	public String guardar(Horario horario) {
		if (horario.getHoraInicio() == null || horario.getHoraFin() == null) {
			return "Debe completar la hora de inicio y la hora de fin.";
		}

		if (!horario.getHoraFin().isAfter(horario.getHoraInicio())) {
			return "La hora de fin debe ser posterior a la hora de inicio.";
		}

		horarioRepository.save(horario);
		return null;
	}

	@Override
	public void eliminar(Long id) {
		horarioRepository.deleteById(id);
	}
}
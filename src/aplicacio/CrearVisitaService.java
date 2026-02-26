package aplicacio;

import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class CrearVisitaService {
    private IVisitaMedicaRepository repository;

    public CrearVisitaService(IVisitaMedicaRepository repository) {
        this.repository = repository;
    }

    public int insert(VisitaMedica visita) throws Exception {
        ValidacionsVisita.validarInsercio(visita);
        return repository.insert(visita);
    }
}
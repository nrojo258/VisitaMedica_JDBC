package aplicacio;

import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class ModificarVisitaService {
    private IVisitaMedicaRepository repository;

    public ModificarVisitaService(IVisitaMedicaRepository repository) {
        this.repository = repository;
    }

    public int update(VisitaMedica visita) throws Exception {
        ValidacionsVisita.validarModificacio(visita);
        return repository.update(visita);
    }
}
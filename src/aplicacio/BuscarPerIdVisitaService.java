package aplicacio;

import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class BuscarPerIdVisitaService {
    private IVisitaMedicaRepository repository;

    public BuscarPerIdVisitaService(IVisitaMedicaRepository repository) {
        this.repository = repository;
    }

    public VisitaMedica getVisitaById(int id) throws Exception {
        return repository.findById(id);
    }
}
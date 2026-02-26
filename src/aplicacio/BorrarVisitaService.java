package aplicacio;

import domini.IVisitaMedicaRepository;

public class BorrarVisitaService {
    private IVisitaMedicaRepository repository;

    public BorrarVisitaService(IVisitaMedicaRepository repository) {
        this.repository = repository;
    }

    public int borrar(int id) throws Exception {
        return repository.deleteById(id);
    }
}
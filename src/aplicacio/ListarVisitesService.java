package aplicacio;

import java.util.List;

import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class ListarVisitesService {
    private IVisitaMedicaRepository repository;

    public ListarVisitesService(IVisitaMedicaRepository repository) {
        this.repository = repository;
    }

    public List<VisitaMedica> getAll() throws Exception {
        return repository.findAll();
    }
}
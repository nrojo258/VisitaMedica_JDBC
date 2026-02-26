package domini;

import java.util.List;

public interface IVisitaMedicaRepository {
    void createTableIfNotExists() throws Exception;
    
    int insert(VisitaMedica visita) throws Exception;
    
    VisitaMedica findById(int id) throws Exception;
    
    List<VisitaMedica> findAll() throws Exception;
    
    int update(VisitaMedica visita) throws Exception;
    
    int deleteById(int id) throws Exception;
    
    void close() throws Exception;
}
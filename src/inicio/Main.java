package inicio;

import domini.IVisitaMedicaRepository;
import infraestructura.db.VisitaMedicaSqlRepository;
import interficie.consola.FormVisitaConsola;

public class Main {
    public static void main(String[] args) {
        try {
            IVisitaMedicaRepository repository = new VisitaMedicaSqlRepository();
            
            repository.createTableIfNotExists();
            
            FormVisitaConsola form = new FormVisitaConsola(repository);
            form.menu();
            
            if (repository instanceof AutoCloseable) {
                ((AutoCloseable) repository).close();
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
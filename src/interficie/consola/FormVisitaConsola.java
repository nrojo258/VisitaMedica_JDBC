package interficie.consola;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import aplicacio.*;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class FormVisitaConsola {
    
    private final CrearVisitaService crearVisitaService;
    private final BorrarVisitaService borrarVisitaService;
    private final ModificarVisitaService modificarVisitaService;
    private final BuscarPerIdVisitaService buscarPerIdVisitaService;
    private final ListarVisitesService listarVisitesService;
    
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public FormVisitaConsola(IVisitaMedicaRepository repository) {
        this.crearVisitaService = new CrearVisitaService(repository);
        this.borrarVisitaService = new BorrarVisitaService(repository);
        this.modificarVisitaService = new ModificarVisitaService(repository);
        this.buscarPerIdVisitaService = new BuscarPerIdVisitaService(repository);
        this.listarVisitesService = new ListarVisitesService(repository);
    }

    public void menu() {
        int opcio = -1;
        while (opcio != 0) {
            opcio = FormUtilsConsola.getEnter(getMenu());
            switch (opcio) {
                case 0:
                    FormUtilsConsola.mostrarMissatge("Fins aviat!");
                    break;
                case 1:
                    crearVisita();
                    break;
                case 2:
                    borrarVisita();
                    break;
                case 3:
                    modificarVisita();
                    break;
                case 4:
                    buscarPerId();
                    break;
                case 5:
                    llistarVisites();
                    break;
                default:
                    FormUtilsConsola.mostrarError("Opció no vàlida");
            }
        }
    }

    private String getMenu() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append("===========================\n");
        sb.append("MENU GESTIÓ VISITES MÈDIQUES\n");
        sb.append("===========================\n");
        sb.append("0. Sortir\n");
        sb.append("1. Alta visita\n");
        sb.append("2. Borrar visita\n");
        sb.append("3. Modificar visita\n");
        sb.append("4. Buscar per ID\n");
        sb.append("5. Llistar totes\n");
        sb.append("----------\n");
        sb.append("Opció:\n");
        sb.append("----------\n");
        return sb.toString();
    }

    private VisitaMedica getVisita(boolean demanarId) {
        Integer id = null;
        if (demanarId) {
            id = FormUtilsConsola.getEnter("ID Visita:");
        }
        
        String pacient = FormUtilsConsola.getCadena("Nom del pacient:");
        String metge = FormUtilsConsola.getCadena("Nom del metge:");
        
        LocalDate data = null;
        boolean dataOk = false;
        while (!dataOk) {
            try {
                String dataStr = FormUtilsConsola.getCadena("Data (dd/mm/aaaa):");
                data = LocalDate.parse(dataStr, formatter);
                dataOk = true;
            } catch (DateTimeParseException e) {
                FormUtilsConsola.mostrarError("Format de data incorrecte. Utilitza dd/mm/aaaa");
            }
        }
        
        String diagnostic = FormUtilsConsola.getCadena("Diagnòstic:");
        
        return new VisitaMedica(id, pacient, metge, data, diagnostic);
    }

    private void crearVisita() {
        FormUtilsConsola.mostrarMissatge("---- ALTA VISITA ----");
        VisitaMedica v = getVisita(false);
        try {
            int id = crearVisitaService.insert(v);
            FormUtilsConsola.mostrarMissatge("Visita creada amb ID: " + id);
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void borrarVisita() {
        FormUtilsConsola.mostrarMissatge("---- BORRAR VISITA ----");
        int id = FormUtilsConsola.getEnter("ID Visita a borrar:");
        try {
            int filesAfectades = borrarVisitaService.borrar(id);
            if (filesAfectades > 0) {
                FormUtilsConsola.mostrarMissatge("Visita eliminada correctament");
            } else {
                FormUtilsConsola.mostrarMissatge("No s'ha trobat la visita");
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void modificarVisita() {
        FormUtilsConsola.mostrarMissatge("---- MODIFICAR VISITA ----");
        VisitaMedica v = getVisita(true);
        try {
            int filesAfectades = modificarVisitaService.update(v);
            if (filesAfectades > 0) {
                FormUtilsConsola.mostrarMissatge("Visita modificada correctament");
            } else {
                FormUtilsConsola.mostrarMissatge("No s'ha trobat la visita");
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void buscarPerId() {
        FormUtilsConsola.mostrarMissatge("---- BUSCAR VISITA PER ID ----");
        int id = FormUtilsConsola.getEnter("ID Visita:");
        try {
            VisitaMedica v = buscarPerIdVisitaService.getVisitaById(id);
            mostrarVisita(v);
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void llistarVisites() {
        FormUtilsConsola.mostrarMissatge("---- LLISTAT DE VISITES ----");
        try {
            List<VisitaMedica> llista = listarVisitesService.getAll();
            if (llista.isEmpty()) {
                FormUtilsConsola.mostrarMissatge("No hi ha visites registrades");
            } else {
                for (VisitaMedica v : llista) {
                    mostrarVisita(v);
                }
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void mostrarVisita(VisitaMedica v) {
        FormUtilsConsola.mostrarMissatge(v.toString());
    }
}
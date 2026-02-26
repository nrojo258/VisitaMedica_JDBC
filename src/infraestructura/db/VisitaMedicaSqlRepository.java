package infraestructura.db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class VisitaMedicaSqlRepository implements AutoCloseable, IVisitaMedicaRepository {
    
    private final Connection conn;

    public VisitaMedicaSqlRepository() throws SQLException {
        this.conn = DatabaseConnection.getConnection();
    }

    @Override
    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS VisitaMedica (" +
                     "IdVisita INT AUTO_INCREMENT PRIMARY KEY, " +
                     "nomPacient VARCHAR(100) NOT NULL, " +
                     "nomMetge VARCHAR(100) NOT NULL, " +
                     "data DATE NOT NULL, " +
                     "diagnostic TEXT) " +
                     "ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;";
        
        try (Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    @Override
    public int insert(VisitaMedica visita) throws SQLException {
        String sql = "INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, visita.getNomPacient());
            ps.setString(2, visita.getNomMetge());
            ps.setDate(3, Date.valueOf(visita.getData()));
            ps.setString(4, visita.getDiagnostic());
            
            int result = ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    visita.setIdVisita(rs.getInt(1));
                }
            }
            return result;
        }
    }

    @Override
    public VisitaMedica findById(int id) throws SQLException {
        String sql = "SELECT IdVisita, nomPacient, nomMetge, data, diagnostic FROM VisitaMedica WHERE IdVisita = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        throw new SQLException("No s'ha trobat la visita amb ID: " + id);
    }

    @Override
    public List<VisitaMedica> findAll() throws SQLException {
        List<VisitaMedica> result = new ArrayList<>();
        String sql = "SELECT IdVisita, nomPacient, nomMetge, data, diagnostic FROM VisitaMedica ORDER BY data DESC";
        
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public int update(VisitaMedica visita) throws SQLException {
        if (visita.getIdVisita() == null) {
            throw new IllegalArgumentException("ID requerit per a update");
        }
        
        String sql = "UPDATE VisitaMedica SET nomPacient=?, nomMetge=?, data=?, diagnostic=? WHERE IdVisita=?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, visita.getNomPacient());
            ps.setString(2, visita.getNomMetge());
            ps.setDate(3, Date.valueOf(visita.getData()));
            ps.setString(4, visita.getDiagnostic());
            ps.setInt(5, visita.getIdVisita());
            
            return ps.executeUpdate();
        }
    }

    @Override
    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM VisitaMedica WHERE IdVisita = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private VisitaMedica mapRow(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("IdVisita");
        String pacient = rs.getString("nomPacient");
        String metge = rs.getString("nomMetge");
        LocalDate data = rs.getDate("data").toLocalDate();
        String diagnostic = rs.getString("diagnostic");
        
        return new VisitaMedica(id, pacient, metge, data, diagnostic);
    }

    @Override
    public void close() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }
    }
}
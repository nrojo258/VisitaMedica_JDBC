CREATE DATABASE IF NOT EXISTS C2526_M0486_RA2 
  CHARACTER SET utf8mb4 
  COLLATE utf8mb4_unicode_ci;

USE C2526_M0486_RA2;

CREATE TABLE IF NOT EXISTS VisitaMedica ( 
  IdVisita INT AUTO_INCREMENT PRIMARY KEY, 
  nomPacient VARCHAR(100) NOT NULL, 
  nomMetge VARCHAR(100) NOT NULL, 
  data DATE NOT NULL, 
  diagnostic TEXT 
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES
('Joan Pérez', 'Dra. Martínez', '2024-01-15', 'Refredat comú'),
('Maria García', 'Dr. Rodríguez', '2024-01-16', 'Revisió anual'),
('Pau López', 'Dra. Martínez', '2024-01-17', 'Al·lèrgia primaveral');
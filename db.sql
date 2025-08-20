DROP DATABASE IF EXISTS AP1_db;
CREATE DATABASE AP1_db;
USE AP1_db;

-- Tabla Libros
CREATE TABLE Libros (
    codigoLibro INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(150) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    cantidad INT NOT NULL,
    ubicacion VARCHAR(100)
);

-- Insertar libros de ejemplo
INSERT INTO Libros (titulo, autor, genero, cantidad, ubicacion) VALUES
('Cien años de soledad', 'Gabriel García Márquez', 'Novela', 5, 'Estante A1'),
('Harry Potter y la piedra filosofal', 'J.K. Rowling', 'Fantasía', 3, 'Estante B2'),
('Don Quijote de la Mancha', 'Miguel de Cervantes', 'Clásico', 2, 'Estante C3');

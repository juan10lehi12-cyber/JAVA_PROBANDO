CREATE DATABASE IF NOT EXISTS gestion_tareas;
USE gestion_tareas;

CREATE TABLE IF NOT EXISTS tareas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    descripcion TEXT,
    completada BOOLEAN DEFAULT FALSE
);
oe chibolo sanaso cuando nos veamos te voy a metere harto rocoto klk
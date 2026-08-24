USE zona_fit_db;

CREATE TABLE IF NOT EXISTS cliente (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(50) NULL,
    apellido VARCHAR(50) NULL,
    membresia INT NULL,
    PRIMARY KEY (id),
    UNIQUE INDEX membresia_UNIQUE (membresia ASC)
);

INSERT INTO cliente (nombre, apellido, membresia) VALUES ('Juan', 'Pérez', 100);
INSERT INTO cliente (nombre, apellido, membresia) VALUES ('María', 'Gómez', 101);

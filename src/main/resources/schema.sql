CREATE TABLE equipos (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL UNIQUE,
    anio_fundacion  SMALLINT NOT NULL,
    comuna_local    VARCHAR(80) NOT NULL,
    historia        TEXT NOT NULL
);

CREATE TABLE ligas (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    anio           SMALLINT NOT NULL,
    fecha_inicio   DATE NOT NULL,
    fecha_fin      DATE NOT NULL,
    descripcion    TEXT
);

CREATE TABLE equipos_liga (
    liga_id     BIGINT NOT NULL,
    equipo_id   BIGINT NOT NULL,
    PRIMARY KEY (liga_id, equipo_id),
    FOREIGN KEY (liga_id) REFERENCES ligas(id),
    FOREIGN KEY (equipo_id) REFERENCES equipos(id)
);

CREATE TABLE partidos (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    liga_id             BIGINT NOT NULL,
    jornada             SMALLINT NOT NULL,
    fecha               DATE NOT NULL,
    hora_inicio         TIME NOT NULL,
    equipo_local_id     BIGINT NOT NULL,
    equipo_visita_id    BIGINT NOT NULL,
    goles_local         SMALLINT,
    goles_visita        SMALLINT,
    estado              VARCHAR(20) DEFAULT 'PROGRAMADO',
    FOREIGN KEY (liga_id) REFERENCES ligas(id),
    FOREIGN KEY (equipo_local_id) REFERENCES equipos(id),
    FOREIGN KEY (equipo_visita_id) REFERENCES equipos(id),
    CONSTRAINT chk_equipos_distintos CHECK (equipo_local_id <> equipo_visita_id)
);

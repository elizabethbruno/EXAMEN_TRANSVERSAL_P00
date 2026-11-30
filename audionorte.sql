DROP DATABASE IF EXISTS audionorte;
CREATE DATABASE audionorte;
USE audionorte;

CREATE TABLE artista(
    codigo VARCHAR (10) PRIMARY KEY,
    nombre VARCHAR (100) NOT NULL,
    correo  VARCHAR (120) NOT NULL
    ) ENGINE=InnoDB;

CREATE TABLE orden_audio (
    codigo VARCHAR (10) PRIMARY KEY,
    tipo VARCHAR (15) NOT NULL,
    descripcion  VARCHAR (255) NOT NULL,
    sesiones INT NOT NULL,
    estado VARCHAR (15) NOT NULL DEFAULT 'PENDIENTE',
    codigo_artista VARCHAR (10) NOT NULL,

    CONSTRAINT fk_orden_artista FOREIGN KEY (codigo_artista) REFERENCES artista (codigo) ON UPDATE CASCADE ON DELETE RESTRICT,

    CONSTRAINT chk_orden_tipo CHECK (tipo IN('GRABACION', 'MEZCLA')),

    CONSTRAINT chk_orden_sesiones CHECK (sesiones BETWEEN 1 AND 100),

    CONSTRAINT chk_orden_estado CHECK (estado IN ('PENDIENTE', 'EN_PROCESO', 'FINALIZADA'))
    ) ENGINE=InnoDB;

    CREATE TABLE grabacion(
        codigo_orden VARCHAR (10) PRIMARY KEY,
        pistas INT NOT NULL,
        formato VARCHAR (10) NOT NULL,

        CONSTRAINT fk_grabacion_orden FOREIGN KEY (codigo_orden) REFERENCES orden_audio(codigo) ON UPDATE CASCADE ON DELETE CASCADE,

        CONSTRAINT chk_grabacion_pistas CHECK (pistas BETWEEN 1 AND 500),

        CONSTRAINT chk_grabacion_formato CHECK (formato IN('MONO', 'ESTEREO'))
    ) ENGINE=InnoDB;

    CREATE TABLE mezcla (
        codigo_orden VARCHAR (10) PRIMARY KEY,
        genero VARCHAR (15) NOT NULL,
        entrega VARCHAR (15) NOT NULL,

        CONSTRAINT fk_mezcla_orden FOREIGN KEY (codigo_orden) REFERENCES orden_audio (codigo) ON UPDATE CASCADE ON DELETE CASCADE,

        CONSTRAINT chk_mezcla_genero CHECK (genero IN ('VOZ', 'INSTRUMENTAL')),

        CONSTRAINT chk_mezcla_entrega CHECK (entrega IN ('DIGITAL', 'MASTERIZADA'))
        ) ENGINE=InnoDB;



INSERT INTO artista VALUES ('ENT-0001', 'Banda Los Ecos del Sur', 'contacto@ecosdelsur.cl');
INSERT INTO artista VALUES ('ENT-0002', 'Valeria Solis', 'valeria.solis@estudiovirtual.cl');
INSERT INTO artista VALUES ('ENT-0003', 'Colectivo ritmo urbano', 'produccion@ritmourbano.cl');

SELECT * FROM orden_audio;
SELECT * FROM grabacion;
SELECT * FROM mezcla;

INSERT INTO orden_audio VALUES ('AUD-0001', 'GRABACION', 'Grabacion de Baterias y bajo en la sala A', 2, 'PENDIENTE', 'ENT-0001');
INSERT INTO grabacion VALUES ('AUD-0001', 10, 'ESTEREO');

INSERT INTO orden_audio VALUES ('AUD-0002', 'MEZCLA', 'Mezcla y Master de pista instrumental principal', 3, 'EN_PROCESO', 'ENT-0002');
INSERT INTO mezcla VALUES ('AUD-0002', 'INSTRUMENTAL', 'MASTERIZADA');

INSERT INTO orden_audio VALUES ('AUD-0003', 'GRABACION', 'Toma vocal acustica Demo', 1, 'FINALIZADA', 'ENT-0003');
INSERT INTO grabacion VALUES ('AUD-0003', 8, 'MONO');

INSERT INTO orden_audio VALUES ('AUD-0004', 'MEZCLA', 'Mezcla de voces', 2, 'PENDIENTE', 'ENT-0001');
INSERT INTO mezcla VALUES ('AUD-0004', 'VOZ', 'DIGITAL');

INSERT INTO orden_audio VALUES ('AUD-0005', 'GRABACION', 'Grabación de guitarra acustica', 3, 'EN_PROCESO', 'ENT-0002');
INSERT INTO grabacion VALUES ('AUD-0005', 20, 'MONO');

INSERT INTO orden_audio VALUES ('AUD-0006', 'MEZCLA', 'Mezcla de instrumentos musicales', 2, 'FINALIZADA', 'ENT-0003');
INSERT INTO mezcla VALUES ('AUD-0006', 'INSTRUMENTAL', 'DIGITAL');

COMMIT;

SELECT * FROM artista;
SELECT * FROM orden_audio;
SELECT * FROM grabacion;
SELECT * FROM mezcla;
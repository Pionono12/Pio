CREATE TABLE incidencias (
    id BIGSERIAL PRIMARY KEY,
    titulo TEXT NOT NULL,
    descripcion TEXT,
    ubicacion TEXT,
    prioridad VARCHAR(20)
        CHECK (prioridad IN ('baja', 'media', 'alta', 'critica')),
    estado VARCHAR(20) DEFAULT 'pendiente',
    nodo_origen TEXT NOT NULL,
    fecha_creacion TIMESTAMPTZ DEFAULT NOW()
);
-- =====================================================
-- BOTICA VIDA SANA
-- Esquema definitivo de la base de datos (SQLite)
-- =====================================================

PRAGMA foreign_keys = ON;

BEGIN TRANSACTION;

-- =====================================================
-- 1. PERSONAL Y USUARIOS
-- =====================================================

CREATE TABLE Personal (
    idPersonal INTEGER PRIMARY KEY,
    nombres TEXT NOT NULL,
    apellidos TEXT NOT NULL,
    tipoDocumento TEXT NOT NULL,
    numeroDocumento TEXT NOT NULL UNIQUE,
    telefono TEXT,
    correo TEXT,
    fechaContratacion TEXT,
    activo INTEGER NOT NULL DEFAULT 1
        CHECK (activo IN (0, 1))
);

-- Datos específicos de los profesionales farmacéuticos.
-- tipoQuimico: DIRECTOR_TECNICO o ASISTENTE.
CREATE TABLE QuimicoFarmaceutico (
    idPersonal INTEGER PRIMARY KEY,
    numeroColegiatura TEXT NOT NULL UNIQUE,
    tipoQuimico TEXT NOT NULL
        CHECK (tipoQuimico IN (
            'DIRECTOR_TECNICO',
            'ASISTENTE'
        )),
    FOREIGN KEY (idPersonal)
        REFERENCES Personal(idPersonal)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- Datos específicos del personal técnico.
CREATE TABLE TecnicoFarmacia (
    idPersonal INTEGER PRIMARY KEY,
    titulo TEXT,
    institucionFormacion TEXT,
    FOREIGN KEY (idPersonal)
        REFERENCES Personal(idPersonal)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- Permisos de acceso al sistema.
CREATE TABLE Rol (
    idRol INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE,
    descripcion TEXT
);

-- idPersonal es opcional (NULL) para permitir cuentas de administrador
-- sin obligar a registrarlas como personal farmacéutico o técnico.
CREATE TABLE Usuario (
    idUsuario INTEGER PRIMARY KEY,
    nombreUsuario TEXT NOT NULL UNIQUE,
    passwordHash TEXT NOT NULL,
    idPersonal INTEGER UNIQUE,
    idRol INTEGER NOT NULL,
    activo INTEGER NOT NULL DEFAULT 1
        CHECK (activo IN (0, 1)),
    FOREIGN KEY (idPersonal)
        REFERENCES Personal(idPersonal)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    FOREIGN KEY (idRol)
        REFERENCES Rol(idRol)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- =====================================================
-- 2. CATÁLOGOS DE PRODUCTOS
-- =====================================================

CREATE TABLE TipoProducto (
    idTipoProducto INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE,
    descripcion TEXT
);

CREATE TABLE CondicionVenta (
    idCondicionVenta INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE,
    descripcion TEXT
);

CREATE TABLE EstadoProducto (
    idEstadoProducto INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE
);

-- =====================================================
-- 3. PRODUCTOS E INVENTARIO
-- =====================================================

CREATE TABLE Producto (
    idProducto INTEGER PRIMARY KEY,
    codigo TEXT NOT NULL UNIQUE,
    codigoBarras TEXT UNIQUE,
    nombre TEXT NOT NULL,
    descripcion TEXT,
    lote TEXT,

    precioCompraCentimos INTEGER
        CHECK (
            precioCompraCentimos IS NULL
            OR precioCompraCentimos >= 0
        ),

    precioVentaCentimos INTEGER NOT NULL
        CHECK (precioVentaCentimos >= 0),

    stockActual INTEGER NOT NULL DEFAULT 0
        CHECK (stockActual >= 0),

    stockMinimo INTEGER NOT NULL DEFAULT 0
        CHECK (stockMinimo >= 0),

    fechaVencimiento TEXT,

    -- Ruta o referencia simulada del certificado del producto controlado.
    -- No se almacena el PDF binario dentro de SQLite.
    rutaCertificado TEXT,

    idTipoProducto INTEGER NOT NULL,
    idCondicionVenta INTEGER NOT NULL,
    idEstadoProducto INTEGER NOT NULL,

    FOREIGN KEY (idTipoProducto)
        REFERENCES TipoProducto(idTipoProducto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (idCondicionVenta)
        REFERENCES CondicionVenta(idCondicionVenta)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (idEstadoProducto)
        REFERENCES EstadoProducto(idEstadoProducto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- =====================================================
-- 4. VENTAS
-- =====================================================

CREATE TABLE Venta (
    idVenta INTEGER PRIMARY KEY,
    fechaVenta TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    totalCentimos INTEGER NOT NULL
        CHECK (totalCentimos >= 0),

    idUsuarioVendedor INTEGER NOT NULL,

    FOREIGN KEY (idUsuarioVendedor)
        REFERENCES Usuario(idUsuario)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- Productos que forman parte de una venta.
-- Se conserva el precio aplicado en ese momento.
CREATE TABLE DetalleVenta (
    idDetalleVenta INTEGER PRIMARY KEY,
    idVenta INTEGER NOT NULL,
    idProducto INTEGER NOT NULL,

    cantidad INTEGER NOT NULL
        CHECK (cantidad > 0),

    precioUnitarioCentimos INTEGER NOT NULL
        CHECK (precioUnitarioCentimos >= 0),

    FOREIGN KEY (idVenta)
        REFERENCES Venta(idVenta)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (idProducto)
        REFERENCES Producto(idProducto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- =====================================================
-- 5. DISPENSACIÓN
-- =====================================================

-- Se crea un registro por cada detalle de venta que
-- requiera receta médica o autorización farmacéutica.
CREATE TABLE RegistroDispensacion (
    idDispensacion INTEGER PRIMARY KEY,

    idDetalleVenta INTEGER NOT NULL UNIQUE,

    nombrePaciente TEXT NOT NULL,
    documentoPaciente TEXT,

    nombreMedico TEXT NOT NULL,
    colegiaturaMedico TEXT,

    numeroReceta TEXT,
    fechaReceta TEXT,

    -- Ruta o referencia simulada de la receta médica.
    rutaReceta TEXT,

    -- Usuario que autorizó la dispensación.
    -- En Java se valida que pertenezca a QuimicoFarmaceutico.
    idUsuarioAutorizador INTEGER NOT NULL,

    fechaAutorizacion TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    observaciones TEXT,

    FOREIGN KEY (idDetalleVenta)
        REFERENCES DetalleVenta(idDetalleVenta)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (idUsuarioAutorizador)
        REFERENCES Usuario(idUsuario)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- =====================================================
-- 6. MÉTODOS DE PAGO
-- =====================================================

CREATE TABLE MetodoPago (
    idMetodoPago INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL UNIQUE,
    descripcion TEXT
);

-- =====================================================
-- 7. PAGOS
-- =====================================================

-- Una venta tendrá un único pago registrado.
-- montoRecibidoCentimos y vueltoCentimos aplican principalmente a EFECTIVO.
CREATE TABLE Pago (
    idPago INTEGER PRIMARY KEY,

    idVenta INTEGER NOT NULL UNIQUE,
    idMetodoPago INTEGER NOT NULL,

    montoCentimos INTEGER NOT NULL
        CHECK (montoCentimos >= 0),

    montoRecibidoCentimos INTEGER
        CHECK (
            montoRecibidoCentimos IS NULL
            OR montoRecibidoCentimos >= 0
        ),

    vueltoCentimos INTEGER
        CHECK (
            vueltoCentimos IS NULL
            OR vueltoCentimos >= 0
        ),

    fechaPago TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,

    referenciaOperacion TEXT,

    FOREIGN KEY (idVenta)
        REFERENCES Venta(idVenta)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (idMetodoPago)
        REFERENCES MetodoPago(idMetodoPago)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- =====================================================
-- 8. DATOS INICIALES (CATÁLOGOS)
-- =====================================================

INSERT INTO Rol (nombre, descripcion) VALUES
('ADMINISTRADOR', 'Gestiona el sistema, usuarios e inventario'),
('CAJERO', 'Consulta productos y realiza ventas');

INSERT INTO TipoProducto (nombre, descripcion) VALUES
('Medicamento', 'Productos farmacéuticos'),
('Dispositivo médico', 'Instrumentos y dispositivos médicos'),
('Producto sanitario', 'Productos destinados al cuidado sanitario');

INSERT INTO CondicionVenta (nombre, descripcion) VALUES
('Venta libre', 'No requiere receta médica'),
('Requiere receta', 'Necesita receta médica'),
('Controlado', 'Requiere receta y autorización farmacéutica');

INSERT INTO EstadoProducto (nombre) VALUES
('Activo'),
('Inactivo');

INSERT INTO MetodoPago (nombre, descripcion) VALUES
('EFECTIVO', 'Pago en efectivo'),
('TARJETA', 'Pago simulado mediante POS'),
('YAPE', 'Pago simulado mediante Yape');

-- =====================================================
-- 9. ÍNDICES
-- =====================================================

CREATE INDEX idx_producto_nombre
ON Producto(nombre);

CREATE INDEX idx_producto_lote
ON Producto(lote);

CREATE INDEX idx_producto_tipo
ON Producto(idTipoProducto);

CREATE INDEX idx_producto_condicion
ON Producto(idCondicionVenta);

CREATE INDEX idx_producto_estado
ON Producto(idEstadoProducto);

CREATE INDEX idx_venta_fecha
ON Venta(fechaVenta);

CREATE INDEX idx_venta_usuario
ON Venta(idUsuarioVendedor);

CREATE INDEX idx_detalle_venta
ON DetalleVenta(idVenta);

CREATE INDEX idx_detalle_producto
ON DetalleVenta(idProducto);

CREATE INDEX idx_dispensacion_autorizador
ON RegistroDispensacion(idUsuarioAutorizador);

CREATE INDEX idx_pago_fecha
ON Pago(fechaPago);

COMMIT;

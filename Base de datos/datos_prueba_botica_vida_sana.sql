-- =====================================================
-- BOTICA VIDA SANA - DATOS DE PRUEBA
-- Ejecutar DESPUÉS del esquema SQL en una BD recién creada.
-- Productos y precios: referencias publicadas para Mifarma / Arequipa.
-- Personal, documentos, lotes, stock, ventas y pacientes: ficticios.
-- precioCompraCentimos queda NULL: no se encontró fuente de compra mayorista.
-- Los precios observados pueden variar; no son cotización vigente garantizada.
-- =====================================================
PRAGMA foreign_keys = ON;
BEGIN TRANSACTION;

-- Catálogos: ya fueron insertados por el esquema.
-- Personal ficticio para pruebas (documentos no reales).
INSERT INTO Personal (idPersonal,nombres,apellidos,tipoDocumento,numeroDocumento,telefono,correo,fechaContratacion,activo) VALUES
(1,'Andrea','Quispe','DNI','00000001','90000001','personal1@botica-demo.local','2025-02-01',1),
(2,'Luis','Mamani','DNI','00000002','90000002','personal2@botica-demo.local','2025-03-01',1),
(3,'María','Flores','DNI','00000003','90000003','personal3@botica-demo.local','2025-04-01',1),
(4,'José','Condori','DNI','00000004','90000004','personal4@botica-demo.local','2025-05-01',1),
(5,'Camila','Rojas','DNI','00000005','90000005','personal5@botica-demo.local','2025-06-01',1),
(6,'Diego','Gutiérrez','DNI','00000006','90000006','personal6@botica-demo.local','2025-07-01',1),
(7,'Valeria','Paredes','DNI','00000007','90000007','personal7@botica-demo.local','2025-08-01',1),
(8,'Carlos','Salas','DNI','00000008','90000008','personal8@botica-demo.local','2025-09-01',1),
(9,'Lucía','Vargas','DNI','00000009','90000009','personal9@botica-demo.local','2025-10-01',1),
(10,'Jorge','Huamán','DNI','00000010','90000010','personal10@botica-demo.local','2025-11-01',1),
(11,'Daniela','Torres','DNI','00000011','90000011','personal11@botica-demo.local','2025-12-01',1),
(12,'Miguel','Cáceres','DNI','00000012','90000012','personal12@botica-demo.local','2025-01-01',1),
(13,'Paola','Chávez','DNI','00000013','90000013','personal13@botica-demo.local','2025-02-01',1),
(14,'Renato','Medina','DNI','00000014','90000014','personal14@botica-demo.local','2025-03-01',1),
(15,'Sofía','Soto','DNI','00000015','90000015','personal15@botica-demo.local','2025-04-01',1);

-- Cinco profesionales farmacéuticos ficticios.
INSERT INTO QuimicoFarmaceutico (idPersonal,numeroColegiatura,tipoQuimico) VALUES
(1,'CQF-DEMO-001','DIRECTOR_TECNICO'),
(2,'CQF-DEMO-002','ASISTENTE'),
(3,'CQF-DEMO-003','ASISTENTE'),
(4,'CQF-DEMO-004','ASISTENTE'),
(5,'CQF-DEMO-005','ASISTENTE');

-- Diez técnicos ficticios.
INSERT INTO TecnicoFarmacia (idPersonal,titulo,institucionFormacion) VALUES
(6,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(7,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(8,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(9,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(10,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(11,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(12,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(13,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(14,'Técnico en Farmacia','Instituto de formación - dato ficticio'),
(15,'Técnico en Farmacia','Instituto de formación - dato ficticio');

-- Usuarios de demostración. passwordHash es marcador, NO hash utilizable.
INSERT INTO Usuario (idUsuario,nombreUsuario,passwordHash,idPersonal,idRol,activo) VALUES
(1,'usuario1','CAMBIAR_POR_HASH_BCRYPT_DEMO',1,1,1),
(2,'usuario2','CAMBIAR_POR_HASH_BCRYPT_DEMO',2,2,1),
(3,'usuario3','CAMBIAR_POR_HASH_BCRYPT_DEMO',3,2,1),
(4,'usuario4','CAMBIAR_POR_HASH_BCRYPT_DEMO',4,2,1),
(5,'usuario5','CAMBIAR_POR_HASH_BCRYPT_DEMO',5,2,1),
(6,'usuario6','CAMBIAR_POR_HASH_BCRYPT_DEMO',6,2,1),
(7,'usuario7','CAMBIAR_POR_HASH_BCRYPT_DEMO',7,2,1),
(8,'usuario8','CAMBIAR_POR_HASH_BCRYPT_DEMO',8,2,1),
(9,'usuario9','CAMBIAR_POR_HASH_BCRYPT_DEMO',9,2,1),
(10,'usuario10','CAMBIAR_POR_HASH_BCRYPT_DEMO',10,2,1),
(11,'usuario11','CAMBIAR_POR_HASH_BCRYPT_DEMO',11,2,1),
(12,'usuario12','CAMBIAR_POR_HASH_BCRYPT_DEMO',12,2,1),
(13,'usuario13','CAMBIAR_POR_HASH_BCRYPT_DEMO',13,2,1),
(14,'usuario14','CAMBIAR_POR_HASH_BCRYPT_DEMO',14,2,1),
(15,'usuario15','CAMBIAR_POR_HASH_BCRYPT_DEMO',15,2,1);

-- Productos: precios observados en catálogos de Mifarma Arequipa.
INSERT INTO Producto (idProducto,codigo,codigoBarras,nombre,descripcion,lote,precioCompraCentimos,precioVentaCentimos,stockActual,stockMinimo,fechaVencimiento,rutaCertificado,idTipoProducto,idCondicionVenta,idEstadoProducto) VALUES
(1,'MED001',NULL,'Paracetamol 500 mg tableta','Paracetamol 500 mg; tableta; caja 100 unidades; referencia de catálogo Mifarma Arequipa','DEMO-M001',NULL,420,21,6,'2027-02-28',NULL,1,1,1),
(2,'MED002',NULL,'Amoxicilina + ácido clavulánico 500 mg/125 mg','Tableta recubierta; caja 10 unidades','DEMO-M002',NULL,1400,22,7,'2027-03-28',NULL,1,2,1),
(3,'MED003',NULL,'Hepabionta Forte 150 mg','Blíster 4 unidades','DEMO-M003',NULL,968,23,8,'2027-04-28',NULL,1,1,1),
(4,'MED004',NULL,'Gravicoll 15 mg jarabe','Presentación 5 mL','DEMO-M004',NULL,3070,24,9,'2027-05-28',NULL,1,2,1),
(5,'MED005',NULL,'Zyloric 300 mg','Tabletas; 30 unidades','DEMO-M005',NULL,4560,25,5,'2027-06-28',NULL,1,2,1),
(6,'MED006',NULL,'Broncho-Vaxom infantil','Polvo para solución oral; 1 unidad','DEMO-M006',NULL,9500,26,6,'2027-07-28',NULL,1,2,1),
(7,'MED007',NULL,'Colufase 100 mg','Suspensión oral 60 mL','DEMO-M007',NULL,3380,27,7,'2027-08-28',NULL,1,2,1),
(8,'MED008',NULL,'Apitena 5 mg','Comprimido recubierto; caja 30 unidades','DEMO-M008',NULL,14920,28,8,'2027-09-28',NULL,1,2,1),
(9,'MED009',NULL,'Neumocort Plus aerosol','Aerosol para inhalación; 1 unidad','DEMO-M009',NULL,10000,29,9,'2027-10-28',NULL,1,2,1),
(10,'MED010',NULL,'Coluquim solución oral','Solución oral 60 mL','DEMO-M010',NULL,3830,30,5,'2027-11-28',NULL,1,2,1),
(11,'MED011',NULL,'Macrodantina 100 mg','Cápsulas; caja 40 unidades','DEMO-M011',NULL,17160,31,6,'2027-12-28',NULL,1,2,1),
(12,'MED012',NULL,'Bladuril comprimidos','Caja 20 unidades','DEMO-M012',NULL,5410,32,7,'2027-01-28',NULL,1,2,1),
(13,'MED013',NULL,'Naturgen Prednisona 5 mg','Tabletas; caja 100 unidades','DEMO-M013',NULL,420,33,8,'2027-02-28',NULL,1,2,1),
(14,'MED014',NULL,'Monurol 3 g','Granulado; sobre 1 unidad','DEMO-M014',NULL,6320,34,9,'2027-03-28',NULL,1,2,1),
(15,'MED015',NULL,'Pyridium fenazopiridina 100 mg','Tabletas; blíster 10 unidades','DEMO-M015',NULL,1470,35,5,'2027-04-28',NULL,1,2,1),
(16,'MED016',NULL,'Aciclovir Naturgen 200 mg','Tabletas; caja 100 unidades','DEMO-M016',NULL,1570,36,6,'2027-05-28',NULL,1,2,1),
(17,'MED017',NULL,'Sporidex cefalexina 500 mg','Cápsulas; blíster 10 unidades','DEMO-M017',NULL,5880,37,7,'2027-06-28',NULL,1,2,1),
(18,'MED018',NULL,'Ciprofloxacino Clorfex 500 mg','Tableta recubierta; blíster 10 unidades','DEMO-M018',NULL,3030,38,8,'2027-07-28',NULL,1,2,1),
(19,'MED019',NULL,'Azitromicina 500 mg','Tabletas; caja 30 unidades','DEMO-M019',NULL,4220,39,9,'2027-08-28',NULL,1,2,1),
(20,'MED020',NULL,'Propranolol IQFarma 40 mg','Tabletas; caja 100 unidades','DEMO-M020',NULL,2100,40,5,'2027-09-28',NULL,1,2,1),
(21,'MED021',NULL,'Nebivolol 5 mg','Tableta; 1 unidad','DEMO-M021',NULL,5770,41,6,'2027-10-28',NULL,1,2,1),
(22,'MED022',NULL,'Genfar losartán 50 mg','Tabletas; caja 30 unidades','DEMO-M022',NULL,960,42,7,'2027-11-28',NULL,1,2,1),
(23,'MED023',NULL,'Portugal amlodipino 5 mg','Tabletas; caja 100 unidades','DEMO-M023',NULL,780,43,8,'2027-12-28',NULL,1,2,1),
(24,'MED024',NULL,'Furosemida','Tabletas; caja 100 unidades','DEMO-M024',NULL,1150,44,9,'2027-01-28',NULL,1,2,1),
(25,'MED025',NULL,'Daflon 500 mg','Caja 1 unidad comercial','DEMO-M025',NULL,10370,20,5,'2027-02-28',NULL,1,2,1),
(26,'MED026',NULL,'Captopril 25 mg','Tabletas; caja 100 unidades','DEMO-M026',NULL,600,21,6,'2027-03-28',NULL,1,2,1),
(27,'MED027',NULL,'Atorvastatina','Tabletas; caja 100 unidades','DEMO-M027',NULL,1360,22,7,'2027-04-28',NULL,1,2,1),
(28,'MED028',NULL,'Portugal amlodipino 10 mg','Tabletas; caja 100 unidades','DEMO-M028',NULL,1050,23,8,'2027-05-28',NULL,1,2,1),
(29,'MED029',NULL,'Irbesartán 150 mg','Tabletas; caja 50 unidades','DEMO-M029',NULL,2270,24,9,'2027-06-28',NULL,1,2,1),
(30,'MED030',NULL,'Portugal prednisona 20 mg','Tabletas; caja 100 unidades','DEMO-M030',NULL,1050,25,5,'2027-07-28',NULL,1,2,1),
(31,'DIS001',NULL,'Jeringa estéril Family Doctor 5 mL','Jeringa descartable; paquete 100 unidades','DEMO-D031',NULL,40,31,6,NULL,NULL,2,1,1),
(32,'DIS002',NULL,'Jeringa tuberculina 1 cc','Jeringa descartable; 1 unidad','DEMO-D032',NULL,50,32,7,NULL,NULL,2,1,1),
(33,'DIS003',NULL,'Gasa Alkofarma','Gasa; 1 unidad','DEMO-D033',NULL,150,33,8,NULL,NULL,2,1,1),
(34,'DIS004',NULL,'Vendas adhesivas CureBand','Paquete 10 unidades','DEMO-D034',NULL,180,34,9,NULL,NULL,2,1,1),
(35,'DIS005',NULL,'Guante estéril Medic talla 7','Par; 2 unidades','DEMO-D035',NULL,180,35,5,NULL,NULL,2,1,1),
(36,'DIS006',NULL,'Guantes de vinilo Taoto talla M','Presentación comercial 1 unidad','DEMO-D036',NULL,4200,36,6,NULL,NULL,2,1,1),
(37,'DIS007',NULL,'Jeringa descartable Inkafarma 3 mL','Paquete 100 unidades','DEMO-D037',NULL,40,37,7,NULL,NULL,2,1,1),
(38,'DIS008',NULL,'Guante de látex Alkhofar talla S','Caja 100 unidades','DEMO-D038',NULL,2520,38,8,NULL,NULL,2,1,1),
(39,'DIS009',NULL,'Venda elástica Alkhofar 3 pulgadas','1 unidad; 5 yardas','DEMO-D039',NULL,160,39,9,NULL,NULL,2,1,1),
(40,'DIS010',NULL,'Mascarilla Bojji tres pliegues','Caja 50 unidades','DEMO-D040',NULL,1560,40,5,NULL,NULL,2,1,1),
(41,'DIS011',NULL,'Jeringa Luer Lock Medic 5 mL','Paquete 100 unidades','DEMO-D041',NULL,50,41,6,NULL,NULL,2,1,1),
(42,'DIS012',NULL,'Equipo de venoclisis Mi Farma','1 unidad','DEMO-D042',NULL,240,42,7,NULL,NULL,2,1,1),
(43,'DIS013',NULL,'Bolsa colectora de orina pediátrica Medic','1 unidad','DEMO-D043',NULL,90,43,8,NULL,NULL,2,1,1),
(44,'DIS014',NULL,'Jeringa descartable 10 cc','1 unidad','DEMO-D044',NULL,60,44,9,NULL,NULL,2,1,1),
(45,'DIS015',NULL,'Aguja hipodérmica Medic número 23','1 unidad','DEMO-D045',NULL,1050,45,5,NULL,NULL,2,1,1),
(46,'SAN001',NULL,'Alcohol medicinal 70°','Frasco 1 litro','DEMO-S046',NULL,1090,46,6,NULL,NULL,3,1,1),
(47,'SAN002',NULL,'Agua oxigenada Alkofarma 10 vol','Frasco 120 mL','DEMO-S047',NULL,110,47,7,NULL,NULL,3,1,1),
(48,'SAN003',NULL,'Algodón Farmaprecio','Bolsa 50 g','DEMO-S048',NULL,200,48,8,NULL,NULL,3,1,1),
(49,'SAN004',NULL,'Alcohol medicinal 70% Alkofarma','Frasco 250 mL','DEMO-S049',NULL,430,49,9,NULL,NULL,3,1,1),
(50,'SAN005',NULL,'Gasa estéril 10 x 10 cm','Paquete 20 unidades','DEMO-S050',NULL,250,50,5,NULL,NULL,3,1,1),
(51,'SAN006',NULL,'Agua oxigenada Alkofarma 10 vol','Frasco 500 mL','DEMO-S051',NULL,370,51,6,NULL,NULL,3,1,1),
(52,'SAN007',NULL,'Alcohol puro 96°','Frasco 250 mL','DEMO-S052',NULL,400,52,7,NULL,NULL,3,1,1),
(53,'SAN008',NULL,'Algodón Coppon','Bolsa 100 g','DEMO-S053',NULL,410,53,8,NULL,NULL,3,1,1),
(54,'SAN009',NULL,'Cinta microporosa piel','Rollo 2.5 cm x 4.5 m','DEMO-S054',NULL,1580,54,9,NULL,NULL,3,1,1),
(55,'SAN010',NULL,'Esparadrapo Farmaprecio','Paquete 5 unidades','DEMO-S055',NULL,360,55,5,NULL,NULL,3,1,1);

-- Ventas de demostración: se crean 15 ventas, con dos detalles cada una.
-- Se utilizan productos de venta libre para evitar inventar recetas/autorizaciones clínicas.
-- La venta y su pago coinciden exactamente.
INSERT INTO Venta (idVenta,fechaVenta,totalCentimos,idUsuarioVendedor) VALUES
(1,'2026-11-02 10:00:00',2776,1),
(2,'2026-11-03 10:00:00',2228,2),
(3,'2026-11-04 10:00:00',2356,3),
(4,'2026-11-05 10:00:00',1808,4),
(5,'2026-11-06 10:00:00',3196,5),
(6,'2026-11-07 10:00:00',1388,6),
(7,'2026-11-08 10:00:00',2776,7),
(8,'2026-11-09 10:00:00',2228,8),
(9,'2026-11-10 10:00:00',2356,9),
(10,'2026-11-11 10:00:00',1808,10),
(11,'2026-11-12 10:00:00',3196,11),
(12,'2026-11-13 10:00:00',1388,12),
(13,'2026-11-14 10:00:00',2776,13),
(14,'2026-11-15 10:00:00',2228,14),
(15,'2026-11-16 10:00:00',2356,15);

INSERT INTO DetalleVenta (idDetalleVenta,idVenta,idProducto,cantidad,precioUnitarioCentimos) VALUES
(1,1,1,2,420),
(2,1,3,2,968),
(3,2,1,3,420),
(4,2,3,1,968),
(5,3,1,1,420),
(6,3,3,2,968),
(7,4,1,2,420),
(8,4,3,1,968),
(9,5,1,3,420),
(10,5,3,2,968),
(11,6,1,1,420),
(12,6,3,1,968),
(13,7,1,2,420),
(14,7,3,2,968),
(15,8,1,3,420),
(16,8,3,1,968),
(17,9,1,1,420),
(18,9,3,2,968),
(19,10,1,2,420),
(20,10,3,1,968),
(21,11,1,3,420),
(22,11,3,2,968),
(23,12,1,1,420),
(24,12,3,1,968),
(25,13,1,2,420),
(26,13,3,2,968),
(27,14,1,3,420),
(28,14,3,1,968),
(29,15,1,1,420),
(30,15,3,2,968);

INSERT INTO Pago (idPago,idVenta,idMetodoPago,montoCentimos,montoRecibidoCentimos,vueltoCentimos,fechaPago,referenciaOperacion) VALUES
(1,1,1,2776,3276,500,'2026-11-02 10:01:00','PAGO-DEMO-001'),
(2,2,2,2228,NULL,NULL,'2026-11-03 10:01:00','PAGO-DEMO-002'),
(3,3,3,2356,NULL,NULL,'2026-11-04 10:01:00','PAGO-DEMO-003'),
(4,4,1,1808,2308,500,'2026-11-05 10:01:00','PAGO-DEMO-004'),
(5,5,2,3196,NULL,NULL,'2026-11-06 10:01:00','PAGO-DEMO-005'),
(6,6,3,1388,NULL,NULL,'2026-11-07 10:01:00','PAGO-DEMO-006'),
(7,7,1,2776,3276,500,'2026-11-08 10:01:00','PAGO-DEMO-007'),
(8,8,2,2228,NULL,NULL,'2026-11-09 10:01:00','PAGO-DEMO-008'),
(9,9,3,2356,NULL,NULL,'2026-11-10 10:01:00','PAGO-DEMO-009'),
(10,10,1,1808,2308,500,'2026-11-11 10:01:00','PAGO-DEMO-010'),
(11,11,2,3196,NULL,NULL,'2026-11-12 10:01:00','PAGO-DEMO-011'),
(12,12,3,1388,NULL,NULL,'2026-11-13 10:01:00','PAGO-DEMO-012'),
(13,13,1,2776,3276,500,'2026-11-14 10:01:00','PAGO-DEMO-013'),
(14,14,2,2228,NULL,NULL,'2026-11-15 10:01:00','PAGO-DEMO-014'),
(15,15,3,2356,NULL,NULL,'2026-11-16 10:01:00','PAGO-DEMO-015');

-- No se insertan RegistroDispensacion porque estas ventas de prueba
-- contienen únicamente productos catalogados como venta libre.
-- La tabla queda lista para probar dispensaciones al crear ventas
-- de productos con condición 'Requiere receta' o 'Controlado'.

-- Ajuste: el segundo artículo de cada venta es amoxicilina/clavulánico (requiere receta).
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=2;
UPDATE Venta SET totalCentimos=3640 WHERE idVenta=1;
UPDATE Pago SET montoCentimos=3640 WHERE idVenta=1;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=4;
UPDATE Venta SET totalCentimos=2660 WHERE idVenta=2;
UPDATE Pago SET montoCentimos=2660 WHERE idVenta=2;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=6;
UPDATE Venta SET totalCentimos=3220 WHERE idVenta=3;
UPDATE Pago SET montoCentimos=3220 WHERE idVenta=3;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=8;
UPDATE Venta SET totalCentimos=2240 WHERE idVenta=4;
UPDATE Pago SET montoCentimos=2240 WHERE idVenta=4;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=10;
UPDATE Venta SET totalCentimos=4060 WHERE idVenta=5;
UPDATE Pago SET montoCentimos=4060 WHERE idVenta=5;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=12;
UPDATE Venta SET totalCentimos=1820 WHERE idVenta=6;
UPDATE Pago SET montoCentimos=1820 WHERE idVenta=6;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=14;
UPDATE Venta SET totalCentimos=3640 WHERE idVenta=7;
UPDATE Pago SET montoCentimos=3640 WHERE idVenta=7;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=16;
UPDATE Venta SET totalCentimos=2660 WHERE idVenta=8;
UPDATE Pago SET montoCentimos=2660 WHERE idVenta=8;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=18;
UPDATE Venta SET totalCentimos=3220 WHERE idVenta=9;
UPDATE Pago SET montoCentimos=3220 WHERE idVenta=9;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=20;
UPDATE Venta SET totalCentimos=2240 WHERE idVenta=10;
UPDATE Pago SET montoCentimos=2240 WHERE idVenta=10;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=22;
UPDATE Venta SET totalCentimos=4060 WHERE idVenta=11;
UPDATE Pago SET montoCentimos=4060 WHERE idVenta=11;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=24;
UPDATE Venta SET totalCentimos=1820 WHERE idVenta=12;
UPDATE Pago SET montoCentimos=1820 WHERE idVenta=12;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=26;
UPDATE Venta SET totalCentimos=3640 WHERE idVenta=13;
UPDATE Pago SET montoCentimos=3640 WHERE idVenta=13;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=28;
UPDATE Venta SET totalCentimos=2660 WHERE idVenta=14;
UPDATE Pago SET montoCentimos=2660 WHERE idVenta=14;
UPDATE DetalleVenta SET idProducto=2, precioUnitarioCentimos=1400 WHERE idDetalleVenta=30;
UPDATE Venta SET totalCentimos=3220 WHERE idVenta=15;
UPDATE Pago SET montoCentimos=3220 WHERE idVenta=15;

-- Autorizaciones ficticias de dispensación: un registro por detalle con receta.
INSERT INTO RegistroDispensacion (idDispensacion,idDetalleVenta,nombrePaciente,documentoPaciente,nombreMedico,colegiaturaMedico,numeroReceta,fechaReceta,rutaReceta,idUsuarioAutorizador,fechaAutorizacion,observaciones) VALUES
(1,2,'Paciente Demo 01','DOC-DEMO-001','Médico de prueba 01','CMP-DEMO-001','REC-DEMO-001','2026-11-02',NULL,1,'2026-11-02 09:59:00','Registro ficticio para pruebas académicas'),
(2,4,'Paciente Demo 02','DOC-DEMO-002','Médico de prueba 02','CMP-DEMO-002','REC-DEMO-002','2026-11-03',NULL,2,'2026-11-03 09:59:00','Registro ficticio para pruebas académicas'),
(3,6,'Paciente Demo 03','DOC-DEMO-003','Médico de prueba 03','CMP-DEMO-003','REC-DEMO-003','2026-11-04',NULL,3,'2026-11-04 09:59:00','Registro ficticio para pruebas académicas'),
(4,8,'Paciente Demo 04','DOC-DEMO-004','Médico de prueba 04','CMP-DEMO-004','REC-DEMO-004','2026-11-05',NULL,4,'2026-11-05 09:59:00','Registro ficticio para pruebas académicas'),
(5,10,'Paciente Demo 05','DOC-DEMO-005','Médico de prueba 05','CMP-DEMO-005','REC-DEMO-005','2026-11-06',NULL,5,'2026-11-06 09:59:00','Registro ficticio para pruebas académicas'),
(6,12,'Paciente Demo 06','DOC-DEMO-006','Médico de prueba 06','CMP-DEMO-006','REC-DEMO-006','2026-11-07',NULL,1,'2026-11-07 09:59:00','Registro ficticio para pruebas académicas'),
(7,14,'Paciente Demo 07','DOC-DEMO-007','Médico de prueba 07','CMP-DEMO-007','REC-DEMO-007','2026-11-08',NULL,2,'2026-11-08 09:59:00','Registro ficticio para pruebas académicas'),
(8,16,'Paciente Demo 08','DOC-DEMO-008','Médico de prueba 08','CMP-DEMO-008','REC-DEMO-008','2026-11-09',NULL,3,'2026-11-09 09:59:00','Registro ficticio para pruebas académicas'),
(9,18,'Paciente Demo 09','DOC-DEMO-009','Médico de prueba 09','CMP-DEMO-009','REC-DEMO-009','2026-11-10',NULL,4,'2026-11-10 09:59:00','Registro ficticio para pruebas académicas'),
(10,20,'Paciente Demo 10','DOC-DEMO-010','Médico de prueba 10','CMP-DEMO-010','REC-DEMO-010','2026-11-11',NULL,5,'2026-11-11 09:59:00','Registro ficticio para pruebas académicas'),
(11,22,'Paciente Demo 11','DOC-DEMO-011','Médico de prueba 11','CMP-DEMO-011','REC-DEMO-011','2026-11-12',NULL,1,'2026-11-12 09:59:00','Registro ficticio para pruebas académicas'),
(12,24,'Paciente Demo 12','DOC-DEMO-012','Médico de prueba 12','CMP-DEMO-012','REC-DEMO-012','2026-11-13',NULL,2,'2026-11-13 09:59:00','Registro ficticio para pruebas académicas'),
(13,26,'Paciente Demo 13','DOC-DEMO-013','Médico de prueba 13','CMP-DEMO-013','REC-DEMO-013','2026-11-14',NULL,3,'2026-11-14 09:59:00','Registro ficticio para pruebas académicas'),
(14,28,'Paciente Demo 14','DOC-DEMO-014','Médico de prueba 14','CMP-DEMO-014','REC-DEMO-014','2026-11-15',NULL,4,'2026-11-15 09:59:00','Registro ficticio para pruebas académicas'),
(15,30,'Paciente Demo 15','DOC-DEMO-015','Médico de prueba 15','CMP-DEMO-015','REC-DEMO-015','2026-11-16',NULL,5,'2026-11-16 09:59:00','Registro ficticio para pruebas académicas');

-- Corrección de referencia local: Supracalm Paracetamol 1 g, 10 unidades, S/ 14.50.
UPDATE Producto SET nombre='Supracalm Tecnofarma Paracetamol 1 g', descripcion='Paracetamol 1 g; caja de 10 unidades; precio publicado en Mifarma Arequipa', precioVentaCentimos=1450 WHERE idProducto=1;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=1;
UPDATE Venta SET totalCentimos=5700 WHERE idVenta=1;
UPDATE Pago SET montoCentimos=5700 WHERE idVenta=1;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=3;
UPDATE Venta SET totalCentimos=5750 WHERE idVenta=2;
UPDATE Pago SET montoCentimos=5750 WHERE idVenta=2;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=5;
UPDATE Venta SET totalCentimos=4250 WHERE idVenta=3;
UPDATE Pago SET montoCentimos=4250 WHERE idVenta=3;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=7;
UPDATE Venta SET totalCentimos=4300 WHERE idVenta=4;
UPDATE Pago SET montoCentimos=4300 WHERE idVenta=4;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=9;
UPDATE Venta SET totalCentimos=7150 WHERE idVenta=5;
UPDATE Pago SET montoCentimos=7150 WHERE idVenta=5;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=11;
UPDATE Venta SET totalCentimos=2850 WHERE idVenta=6;
UPDATE Pago SET montoCentimos=2850 WHERE idVenta=6;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=13;
UPDATE Venta SET totalCentimos=5700 WHERE idVenta=7;
UPDATE Pago SET montoCentimos=5700 WHERE idVenta=7;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=15;
UPDATE Venta SET totalCentimos=5750 WHERE idVenta=8;
UPDATE Pago SET montoCentimos=5750 WHERE idVenta=8;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=17;
UPDATE Venta SET totalCentimos=4250 WHERE idVenta=9;
UPDATE Pago SET montoCentimos=4250 WHERE idVenta=9;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=19;
UPDATE Venta SET totalCentimos=4300 WHERE idVenta=10;
UPDATE Pago SET montoCentimos=4300 WHERE idVenta=10;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=21;
UPDATE Venta SET totalCentimos=7150 WHERE idVenta=11;
UPDATE Pago SET montoCentimos=7150 WHERE idVenta=11;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=23;
UPDATE Venta SET totalCentimos=2850 WHERE idVenta=12;
UPDATE Pago SET montoCentimos=2850 WHERE idVenta=12;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=25;
UPDATE Venta SET totalCentimos=5700 WHERE idVenta=13;
UPDATE Pago SET montoCentimos=5700 WHERE idVenta=13;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=27;
UPDATE Venta SET totalCentimos=5750 WHERE idVenta=14;
UPDATE Pago SET montoCentimos=5750 WHERE idVenta=14;
UPDATE DetalleVenta SET precioUnitarioCentimos=1450 WHERE idDetalleVenta=29;
UPDATE Venta SET totalCentimos=4250 WHERE idVenta=15;
UPDATE Pago SET montoCentimos=4250 WHERE idVenta=15;

COMMIT;

-- Verificación rápida:
-- SELECT COUNT(*) FROM Producto;
-- SELECT COUNT(*) FROM Personal;
-- SELECT COUNT(*) FROM Venta;
-- SELECT COUNT(*) FROM DetalleVenta;
-- SELECT COUNT(*) FROM Pago;
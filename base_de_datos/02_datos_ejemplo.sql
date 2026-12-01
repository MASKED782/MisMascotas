-- Datos de prueba para mismascotas.db

INSERT INTO `mascotas` (`id`, `nombre`, `especie`, `raza`, `sexo`, `peso`) VALUES
(1, 'Firulais', 'Perro', 'Labrador', 'Macho', 28.5),
(2, 'Michi', 'Gato', 'Siamés', 'Hembra', 4.2),
(3, 'Piolín', 'Ave', 'Canario', 'Macho', 0.3),
(4, 'Copito', 'Conejo', 'Belier', 'Hembra', 2.1),
(5, 'Rocky', 'Perro', 'Mestizo', 'Macho', 15.0);

INSERT INTO `vacunas` (`mascotaId`, `nombre`, `dosis`, `fecha`, `lote`) VALUES
(1, 'Antirrábica', 'Primera dosis', '10/03/2026', 'L2026-12'),
(1, 'Parvovirus', 'Refuerzo anual', '15/11/2026', 'L2026-45'),
(2, 'Triple felina', 'Primera dosis', '05/08/2026', 'L2026-30');

INSERT INTO `visitas` (`mascotaId`, `fecha`, `veterinario`, `motivo`, `diagnostico`, `costo`) VALUES
(1, '20/11/2026', 'Clínica San Martín', 'Control anual', 'Sano, peso adecuado', 50.0),
(2, '12/09/2026', 'Veterinaria Huánuco', 'Vómitos', 'Gastritis leve', 80.0);

INSERT INTO `medicamentos` (`mascotaId`, `nombre`, `dosis`, `frecuenciaHoras`, `fechaInicio`, `dias`) VALUES
(1, 'Amoxicilina', '5 ml', 8, '25/11/2026', 7),
(2, 'Omeprazol', '1/4 de tableta', 24, '12/09/2026', 10);

INSERT INTO `consejos` (`especie`, `titulo`, `descripcion`) VALUES
('Perro', 'Paseo diario', 'Saca a pasear a tu perro al menos 30 minutos al día para mantener su peso y reducir el estrés.'),
('Perro', 'Vacuna antirrábica', 'Aplica la vacuna antirrábica cada año; es obligatoria y protege a toda la familia.'),
('Perro', 'Desparasitación', 'Desparasita a tu perro cada 3 meses, o según indique el veterinario.'),
('Gato', 'Arenero limpio', 'Limpia el arenero todos los días; un gato puede dejar de usarlo si está sucio.'),
('Gato', 'Agua fresca', 'Coloca el agua lejos de la comida; los gatos beben más cuando el agua está separada.'),
('Gato', 'Rascador', 'Ofrece un rascador para que afile sus uñas sin dañar los muebles.'),
('Ave', 'Jaula amplia', 'La jaula debe permitir que el ave abra completamente las alas.'),
('Ave', 'Corrientes de aire', 'Evita poner la jaula cerca de ventanas abiertas o del aire acondicionado.'),
('Ave', 'Alimentación variada', 'Combina semillas con frutas y verduras frescas lavadas.'),
('Conejo', 'Heno ilimitado', 'El heno debe ser la base de su dieta; ayuda al desgaste de los dientes.'),
('Conejo', 'Manipulación', 'Cárgalo sosteniendo siempre sus patas traseras; nunca de las orejas.'),
('Conejo', 'Ejercicio', 'Déjalo salir de la jaula al menos 3 horas al día en un lugar seguro.'),
('Otro', 'Visita al veterinario', 'Lleva a tu mascota a un control veterinario al menos una vez al año.'),
('Otro', 'Higiene del espacio', 'Limpia su espacio cada semana para evitar hongos y parásitos.');

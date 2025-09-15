-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3306
-- Tiempo de generación: 02-06-2024 a las 20:00:03
-- Versión del servidor: 5.7.24
-- Versión de PHP: 8.0.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `app_caloria`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `alimentos`
--

CREATE TABLE `alimentos` (
  `id` int(11) NOT NULL,
  `nombre` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `alimentos`
--

INSERT INTO `alimentos` (`id`, `nombre`) VALUES
(1, 'Aceite de oliva'),
(2, 'Agua sin gas'),
(3, 'Aguacate'),
(4, 'Almendras'),
(5, 'Anacardos'),
(6, 'Arándano'),
(7, 'Avellanas'),
(8, 'Avena'),
(9, 'Cacahuete'),
(10, 'Café'),
(11, 'Cereal'),
(12, 'Fresa'),
(13, 'Kiwi'),
(14, 'Lomo de cerdo'),
(15, 'Mandarina'),
(16, 'Mango'),
(17, 'Manzana'),
(18, 'Melón'),
(19, 'Naranja'),
(20, 'Pechuga de pavo'),
(21, 'Pera'),
(22, 'Plátano'),
(23, 'Sandía'),
(24, 'Uva');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `alimentos_nutrientes`
--

CREATE TABLE `alimentos_nutrientes` (
  `id_alimento` int(11) NOT NULL,
  `id_nutriente` int(11) NOT NULL,
  `valor` decimal(6,2) NOT NULL COMMENT 'CADA 100'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `alimentos_nutrientes`
--

INSERT INTO `alimentos_nutrientes` (`id_alimento`, `id_nutriente`, `valor`) VALUES
(1, 1, '886.76'),
(1, 2, '0.00'),
(1, 3, '100.00'),
(1, 4, '0.00'),
(2, 1, '0.00'),
(2, 2, '0.00'),
(2, 3, '0.00'),
(2, 4, '0.00'),
(3, 1, '160.00'),
(3, 2, '8.50'),
(3, 3, '14.67'),
(3, 4, '2.00'),
(4, 1, '578.57'),
(4, 2, '21.43'),
(4, 3, '50.00'),
(4, 4, '21.43'),
(5, 1, '550.00'),
(5, 2, '30.00'),
(5, 3, '43.57'),
(5, 4, '18.57'),
(6, 1, '28.67'),
(6, 2, '7.27'),
(6, 3, '0.13'),
(6, 4, '0.40'),
(7, 1, '628.57'),
(7, 2, '16.43'),
(7, 3, '60.71'),
(7, 4, '15.00'),
(8, 1, '380.00'),
(8, 2, '68.00'),
(8, 3, '7.00'),
(8, 4, '13.00'),
(9, 1, '564.29'),
(9, 2, '16.43'),
(9, 3, '49.29'),
(9, 4, '25.71'),
(10, 1, '1.00'),
(10, 2, '0.00'),
(10, 3, '0.00'),
(10, 4, '0.10'),
(11, 1, '360.00'),
(11, 2, '84.00'),
(11, 3, '28.00'),
(11, 4, '8.00'),
(12, 1, '32.00'),
(12, 2, '7.73'),
(12, 3, '0.27'),
(12, 4, '0.67'),
(13, 1, '61.33'),
(13, 2, '14.67'),
(13, 3, '0.53'),
(13, 4, '1.20'),
(14, 1, '131.67'),
(14, 2, '0.00'),
(14, 3, '4.08'),
(14, 4, '22.42'),
(15, 1, '53.00'),
(15, 2, '13.30'),
(15, 3, '0.30'),
(15, 4, '0.80'),
(16, 1, '60.00'),
(16, 2, '14.94'),
(16, 3, '0.35'),
(16, 4, '0.82'),
(17, 1, '51.88'),
(17, 2, '13.81'),
(17, 3, '0.19'),
(17, 4, '0.25'),
(18, 1, '33.75'),
(18, 2, '8.13'),
(18, 3, '0.25'),
(18, 4, '0.88'),
(19, 1, '46.15'),
(19, 2, '11.54'),
(19, 3, '0.23'),
(19, 4, '0.69'),
(20, 1, '114.17'),
(20, 2, '0.00'),
(20, 3, '2.33'),
(20, 4, '23.33'),
(21, 1, '57.22'),
(21, 2, '15.22'),
(21, 3, '0.17'),
(21, 4, '0.33'),
(22, 1, '89.23'),
(22, 2, '22.85'),
(22, 3, '0.31'),
(22, 4, '1.08'),
(23, 1, '30.00'),
(23, 2, '7.50'),
(23, 3, '0.13'),
(23, 4, '0.63'),
(24, 1, '69.33'),
(24, 2, '18.13'),
(24, 3, '0.13'),
(24, 4, '0.67');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `comidas`
--

CREATE TABLE `comidas` (
  `id` int(11) NOT NULL,
  `id_usuario` int(11) NOT NULL,
  `tipo` enum('desayuno','comida','merienda','cena') NOT NULL,
  `fecha` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `comidas`
--

INSERT INTO `comidas` (`id`, `id_usuario`, `tipo`, `fecha`) VALUES
(1, 1, 'desayuno', '2024-05-28'),
(2, 1, 'comida', '2024-05-28'),
(3, 1, 'desayuno', '2024-05-29'),
(4, 1, 'comida', '2024-05-29'),
(5, 1, 'merienda', '2024-05-29'),
(6, 1, 'cena', '2024-05-29'),
(7, 1, 'desayuno', '2024-05-25'),
(8, 1, 'comida', '2024-05-25'),
(9, 1, 'merienda', '2024-05-20'),
(10, 1, 'desayuno', '2024-05-30'),
(11, 1, 'comida', '2024-05-30'),
(12, 1, 'merienda', '2024-05-30');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `comida_alimento_porcion`
--

CREATE TABLE `comida_alimento_porcion` (
  `id_alimento` int(11) NOT NULL,
  `id_comida` int(11) NOT NULL,
  `id_porcion` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `comida_alimento_porcion`
--

INSERT INTO `comida_alimento_porcion` (`id_alimento`, `id_comida`, `id_porcion`, `cantidad`) VALUES
(9, 1, 1, 1),
(7, 2, 1, 1),
(6, 1, 1, 1),
(3, 1, 1, 3),
(6, 10, 1, 3),
(14, 12, 3, 1),
(1, 12, 1, 2),
(7, 10, 1, 4),
(16, 11, 1, 1),
(11, 10, 1, 3),
(7, 11, 1, 4),
(5, 11, 1, 5),
(10, 12, 4, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `nutrientes`
--

CREATE TABLE `nutrientes` (
  `id` int(11) NOT NULL,
  `nombre` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `nutrientes`
--

INSERT INTO `nutrientes` (`id`, `nombre`) VALUES
(1, 'calorías'),
(2, 'carbohidratos'),
(3, 'grasas'),
(4, 'proteínas');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `porciones`
--

CREATE TABLE `porciones` (
  `id` int(11) NOT NULL,
  `id_unidades` int(11) NOT NULL,
  `nombre` varchar(20) NOT NULL,
  `cantidad` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `porciones`
--

INSERT INTO `porciones` (`id`, `id_unidades`, `nombre`, `cantidad`) VALUES
(1, 1, 'cucharada', 12),
(2, 2, 'cucharada', 15),
(3, 1, 'filete mediano', 120),
(4, 2, 'taza', 200),
(5, 2, 'vaso', 250);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `unidades`
--

CREATE TABLE `unidades` (
  `id` int(11) NOT NULL,
  `nombre` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `unidades`
--

INSERT INTO `unidades` (`id`, `nombre`) VALUES
(1, 'gramos'),
(2, 'mililitros');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `email` varchar(150) NOT NULL,
  `clave` varchar(32) NOT NULL COMMENT 'La clave es el nombre en minúsculas y está encriptada con el algoritmo MD5	',
  `nombre` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `email`, `clave`, `nombre`) VALUES
(1, 'daniparedesh@gmail.com', '52fed5867a3f1c9785f8f27f30d05664', 'Daniel'),
(2, 'soporte@tesdai.es', '52fed5867a3f1c9785f8f27f30d05664', 'Tesdai');

-- --------------------------------------------------------

--
-- Estructura Stand-in para la vista `vcomidas`
-- (Véase abajo para la vista actual)
--
CREATE TABLE `vcomidas` (
`id_alimento` int(11)
,`id_comida` int(11)
,`id_porcion` int(11)
,`cantidad` int(11)
,`nombre` varchar(30)
,`porcion` varchar(20)
,`cantidad_porcion` int(11)
,`id_unidad` int(11)
);

-- --------------------------------------------------------

--
-- Estructura Stand-in para la vista `vnutrientescomida`
-- (Véase abajo para la vista actual)
--
CREATE TABLE `vnutrientescomida` (
`id_comida` int(11)
,`valor_calculado` decimal(27,2)
,`id_nutriente` int(11)
);

-- --------------------------------------------------------

--
-- Estructura para la vista `vcomidas`
--
DROP TABLE IF EXISTS `vcomidas`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vcomidas`  AS SELECT `x`.`id_alimento` AS `id_alimento`, `x`.`id_comida` AS `id_comida`, `x`.`id_porcion` AS `id_porcion`, `x`.`cantidad` AS `cantidad`, `y`.`nombre` AS `nombre`, `z`.`nombre` AS `porcion`, `z`.`cantidad` AS `cantidad_porcion`, `u`.`id` AS `id_unidad` FROM (((`comida_alimento_porcion` `x` join `alimentos` `y`) join `porciones` `z`) join `unidades` `u`) WHERE ((`x`.`id_alimento` = `y`.`id`) AND (`x`.`id_porcion` = `z`.`id`) AND (`z`.`id_unidades` = `u`.`id`))  ;

-- --------------------------------------------------------

--
-- Estructura para la vista `vnutrientescomida`
--
DROP TABLE IF EXISTS `vnutrientescomida`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vnutrientescomida`  AS SELECT `x`.`id_comida` AS `id_comida`, round((((`x`.`cantidad` * `z`.`cantidad`) * `an`.`valor`) / 100),2) AS `valor_calculado`, `an`.`id_nutriente` AS `id_nutriente` FROM ((`comida_alimento_porcion` `x` join `porciones` `z`) join `alimentos_nutrientes` `an`) WHERE ((`x`.`id_alimento` = `an`.`id_alimento`) AND (`x`.`id_porcion` = `z`.`id`))  ;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `alimentos`
--
ALTER TABLE `alimentos`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `alimentos_nutrientes`
--
ALTER TABLE `alimentos_nutrientes`
  ADD KEY `fk_id_alimento_alimentos_nutrientes` (`id_alimento`),
  ADD KEY `fk_id_nutriente_alimentos_nutrientes` (`id_nutriente`);

--
-- Indices de la tabla `comidas`
--
ALTER TABLE `comidas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_id_usuario_comidas` (`id_usuario`);

--
-- Indices de la tabla `comida_alimento_porcion`
--
ALTER TABLE `comida_alimento_porcion`
  ADD KEY `fk_id_alimento_comida_alimento_porcion` (`id_alimento`),
  ADD KEY `fk_id_comida_comida_alimento_porcion` (`id_comida`),
  ADD KEY `fk_id_porcion_comida_alimento_porcion` (`id_porcion`);

--
-- Indices de la tabla `nutrientes`
--
ALTER TABLE `nutrientes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `porciones`
--
ALTER TABLE `porciones`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_id_unidad_porciones` (`id_unidades`);

--
-- Indices de la tabla `unidades`
--
ALTER TABLE `unidades`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `alimentos`
--
ALTER TABLE `alimentos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT de la tabla `comidas`
--
ALTER TABLE `comidas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT de la tabla `nutrientes`
--
ALTER TABLE `nutrientes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `porciones`
--
ALTER TABLE `porciones`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `unidades`
--
ALTER TABLE `unidades`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `alimentos_nutrientes`
--
ALTER TABLE `alimentos_nutrientes`
  ADD CONSTRAINT `fk_id_alimento_alimentos_nutrientes` FOREIGN KEY (`id_alimento`) REFERENCES `alimentos` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_id_nutriente_alimentos_nutrientes` FOREIGN KEY (`id_nutriente`) REFERENCES `nutrientes` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `comidas`
--
ALTER TABLE `comidas`
  ADD CONSTRAINT `fk_id_usuario_comidas` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `comida_alimento_porcion`
--
ALTER TABLE `comida_alimento_porcion`
  ADD CONSTRAINT `fk_id_alimento_comida_alimento_porcion` FOREIGN KEY (`id_alimento`) REFERENCES `alimentos` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_id_comida_comida_alimento_porcion` FOREIGN KEY (`id_comida`) REFERENCES `comidas` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_id_porcion_comida_alimento_porcion` FOREIGN KEY (`id_porcion`) REFERENCES `porciones` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `porciones`
--
ALTER TABLE `porciones`
  ADD CONSTRAINT `fk_id_unidad_porciones` FOREIGN KEY (`id_unidades`) REFERENCES `unidades` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

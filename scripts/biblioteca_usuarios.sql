-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: biblioteca
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */
;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */
;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */
;
/*!50503 SET NAMES utf8 */
;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */
;
/*!40103 SET TIME_ZONE='+00:00' */
;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */
;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */
;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */
;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */
;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */
;
/*!50503 SET character_set_client = utf8mb4 */
;
CREATE TABLE `usuarios` (
    `id` int NOT NULL AUTO_INCREMENT,
    `primeiro_nome` varchar(100) NOT NULL,
    `segundo_nome` varchar(200) NOT NULL,
    `endereco` varchar(200) NOT NULL,
    `num_telefone` varchar(100) NOT NULL,
    `email` varchar(200) NOT NULL,
    `cidade` varchar(100) NOT NULL,
    `estado` varchar(100) NOT NULL,
    `data_nascimento` date DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE = InnoDB AUTO_INCREMENT = 11 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */
;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */
;
INSERT INTO
    `usuarios`
VALUES (
        1,
        'João',
        'Silva',
        'Rua A, 123',
        '11987654321',
        'joao@email.com',
        'São Paulo',
        'SP',
        '1990-05-15'
    ),
    (
        2,
        'Maria',
        'Santos',
        'Rua B, 456',
        '11987654322',
        'maria@email.com',
        'Rio de Janeiro',
        'RJ',
        '1988-03-22'
    ),
    (
        3,
        'Pedro',
        'Oliveira',
        'Rua C, 789',
        '11987654323',
        'pedro@email.com',
        'Belo Horizonte',
        'MG',
        '1992-07-10'
    ),
    (
        4,
        'Ana',
        'Costa',
        'Rua D, 101',
        '11987654324',
        'ana@email.com',
        'Salvador',
        'BA',
        '1995-11-18'
    ),
    (
        5,
        'Carlos',
        'Mendes',
        'Rua E, 202',
        '11987654325',
        'carlos@email.com',
        'Brasília',
        'DF',
        '1987-01-30'
    );
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */
;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */
;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */
;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */
;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */
;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */
;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */
;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */
;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */
;

-- Dump completed on 2025-10-13 22:12:13
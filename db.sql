CREATE DATABASE  IF NOT EXISTS `tcc_paoefelicidade_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `tcc_paoefelicidade_db`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: tcc_paoefelicidade_db
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `carrinhos`
--

DROP TABLE IF EXISTS `carrinhos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `carrinhos` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `data_criacao` datetime(6) NOT NULL,
  `cliente_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKlm6bbg0yyc7npc88mqd4avtf4` (`cliente_id`),
  CONSTRAINT `FKky5k29nxfv4vkgc7bhlq41ghh` FOREIGN KEY (`cliente_id`) REFERENCES `clientes` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `carrinhos`
--

LOCK TABLES `carrinhos` WRITE;
/*!40000 ALTER TABLE `carrinhos` DISABLE KEYS */;
INSERT INTO `carrinhos` VALUES (1,'2026-11-27 10:20:05.876622',3),(2,'2026-11-27 11:07:35.102713',1);
/*!40000 ALTER TABLE `carrinhos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ativo` bit(1) NOT NULL,
  `cpf` varchar(255) NOT NULL,
  `dataCadastro` datetime(6) DEFAULT NULL,
  `nome` varchar(255) DEFAULT NULL,
  `telefone` varchar(255) DEFAULT NULL,
  `usuario_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6j8fqyui9wj2yvbnh9qgu414g` (`cpf`),
  UNIQUE KEY `UKf6wd60y4ws13wegj65ek4im1g` (`usuario_id`),
  CONSTRAINT `FKrxqvfyt2npaafh2t44bu0vh6y` FOREIGN KEY (`usuario_id`) REFERENCES `usuarios` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clientes`
--

LOCK TABLES `clientes` WRITE;
/*!40000 ALTER TABLE `clientes` DISABLE KEYS */;
INSERT INTO `clientes` VALUES (1,_binary '','42884495029','2026-11-27 08:01:45.326425','Anajulia Kaam','11911596807',4),(2,_binary '','39392455656','2026-11-27 08:02:38.439969','Gregorio','15986665481',5),(3,_binary '','07262622005','2026-11-27 08:17:17.833009','Kaique lolo','072.626.220-36',6);
/*!40000 ALTER TABLE `clientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `funcionarios`
--

DROP TABLE IF EXISTS `funcionarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `funcionarios` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ativo` bit(1) NOT NULL,
  `cargo` enum('ATENDENTE','AUXILIAR_PRODUCAO','CAIXA','CONFEITEIRO','ENTREGADOR','GERENTE','PADEIRO') NOT NULL,
  `cpf` varchar(14) NOT NULL,
  `dataAdmissao` date NOT NULL,
  `data_cadastro` datetime(6) DEFAULT NULL,
  `nome` varchar(150) NOT NULL,
  `telefone` varchar(20) NOT NULL,
  `usuario_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKday7qm4f4aykgunlh1jflryge` (`cpf`),
  UNIQUE KEY `UKsqmeww4fl042yb31yg2beh1q8` (`usuario_id`),
  CONSTRAINT `FKrer7juhtk9xwh4cj9hj6xsakq` FOREIGN KEY (`usuario_id`) REFERENCES `usuarios` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `funcionarios`
--

LOCK TABLES `funcionarios` WRITE;
/*!40000 ALTER TABLE `funcionarios` DISABLE KEYS */;
INSERT INTO `funcionarios` VALUES (1,_binary '','ATENDENTE','05856508025','2026-11-27','2026-11-27 07:39:40.568323','Funcionario  1 Da  costa','11911596808',2),(2,_binary '','PADEIRO','12051886067','2026-11-03','2026-11-27 07:43:30.288571','Funcionario 2 Ramos','11911596805',3),(3,_binary '','CAIXA','07262622009','2026-11-05','2026-11-27 15:12:24.317197','Anajulia Kaam','1123664',7);
/*!40000 ALTER TABLE `funcionarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `itens_carrinho`
--

DROP TABLE IF EXISTS `itens_carrinho`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `itens_carrinho` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `quantidade` int NOT NULL,
  `carrinho_id` bigint NOT NULL,
  `produto_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_carrinho_produto` (`carrinho_id`,`produto_id`),
  KEY `FK1nma63bgl4k40etku1xwlelie` (`produto_id`),
  CONSTRAINT `FK1nma63bgl4k40etku1xwlelie` FOREIGN KEY (`produto_id`) REFERENCES `produtos` (`id`),
  CONSTRAINT `FKk9bwlx6qdfd0fi4kwwu1ujd0a` FOREIGN KEY (`carrinho_id`) REFERENCES `carrinhos` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `itens_carrinho`
--

LOCK TABLES `itens_carrinho` WRITE;
/*!40000 ALTER TABLE `itens_carrinho` DISABLE KEYS */;
/*!40000 ALTER TABLE `itens_carrinho` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `itens_pedido`
--

DROP TABLE IF EXISTS `itens_pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `itens_pedido` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `preco_unitario` decimal(10,2) NOT NULL,
  `quantidade` int NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  `pedido_id` bigint NOT NULL,
  `produto_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKq9en0o5c8pkbwchh5jl5kym2r` (`pedido_id`),
  KEY `FKdogkgk6mkl7m5r7j9m3f6y15i` (`produto_id`),
  CONSTRAINT `FKdogkgk6mkl7m5r7j9m3f6y15i` FOREIGN KEY (`produto_id`) REFERENCES `produtos` (`id`),
  CONSTRAINT `FKq9en0o5c8pkbwchh5jl5kym2r` FOREIGN KEY (`pedido_id`) REFERENCES `pedidos` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `itens_pedido`
--

LOCK TABLES `itens_pedido` WRITE;
/*!40000 ALTER TABLE `itens_pedido` DISABLE KEYS */;
INSERT INTO `itens_pedido` VALUES (1,1.00,20,20.00,1,1),(2,65.00,1,65.00,1,2),(3,65.00,1,65.00,2,2),(4,1.00,1,1.00,3,1),(5,1.00,16,16.00,4,1),(6,1.00,1,1.00,5,1),(7,1.00,1,1.00,6,1),(8,1.00,1,1.00,7,1),(9,1.00,1,1.00,8,1),(10,1.00,3,3.00,9,1),(11,20.00,1,20.00,10,1),(12,20.00,1,20.00,11,1);
/*!40000 ALTER TABLE `itens_pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedidos`
--

DROP TABLE IF EXISTS `pedidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedidos` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `data_pedido` datetime(6) NOT NULL,
  `status` enum('CANCELADO','EM_PREPARACAO','ENTREGUE','PENDENTE','PRONTO','SAIU_PARA_ENTREGA') NOT NULL,
  `tipo_recebimento` enum('BALCAO','ENTREGA','RETIRADA') NOT NULL,
  `valor_total` decimal(10,2) NOT NULL,
  `cliente_id` bigint NOT NULL,
  `forma_pagamento` enum('CARTAO_CREDITO','CARTAO_DEBITO','DINHEIRO','PIX') NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK7608toskylcd71rfben6r0oyr` (`cliente_id`),
  CONSTRAINT `FK7608toskylcd71rfben6r0oyr` FOREIGN KEY (`cliente_id`) REFERENCES `clientes` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedidos`
--

LOCK TABLES `pedidos` WRITE;
/*!40000 ALTER TABLE `pedidos` DISABLE KEYS */;
INSERT INTO `pedidos` VALUES (1,'2026-11-27 10:50:45.608190','PENDENTE','RETIRADA',85.00,3,'CARTAO_CREDITO'),(2,'2026-11-27 11:12:27.373570','PENDENTE','RETIRADA',65.00,1,'PIX'),(3,'2026-11-27 11:21:04.567981','PENDENTE','BALCAO',1.00,1,'DINHEIRO'),(4,'2026-11-27 11:21:40.490675','PENDENTE','BALCAO',16.00,1,'CARTAO_DEBITO'),(5,'2026-11-27 11:27:24.939943','PENDENTE','BALCAO',1.00,1,'CARTAO_CREDITO'),(6,'2026-11-27 11:28:03.810905','PENDENTE','BALCAO',1.00,1,'CARTAO_CREDITO'),(7,'2026-11-27 11:30:13.876000','PENDENTE','RETIRADA',1.00,1,'DINHEIRO'),(8,'2026-11-27 11:46:37.839152','PENDENTE','BALCAO',1.00,1,'DINHEIRO'),(9,'2026-11-27 11:54:25.502459','PENDENTE','BALCAO',3.00,3,'PIX'),(10,'2026-11-27 15:15:52.416376','PENDENTE','RETIRADA',20.00,3,'CARTAO_CREDITO'),(11,'2026-11-27 15:16:12.207740','PENDENTE','RETIRADA',20.00,3,'DINHEIRO');
/*!40000 ALTER TABLE `pedidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `produtos`
--

DROP TABLE IF EXISTS `produtos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produtos` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ativo` bit(1) NOT NULL,
  `categoria` varchar(80) NOT NULL,
  `data_cadastro` datetime(6) NOT NULL,
  `descricao` varchar(1000) DEFAULT NULL,
  `imagem` varchar(255) DEFAULT NULL,
  `nome` varchar(150) NOT NULL,
  `preco` decimal(10,2) NOT NULL,
  `quantidadeEstoque` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produtos`
--

LOCK TABLES `produtos` WRITE;
/*!40000 ALTER TABLE `produtos` DISABLE KEYS */;
INSERT INTO `produtos` VALUES (1,_binary '','Pães','2026-11-27 07:41:29.846797','Pão normal','/uploads/produtos/59276e64-48ae-4dcb-adca-fe442756e5da.jpg','Pão Francês',20.00,10),(2,_binary '\0','Bolos e Doces','2026-11-27 07:42:35.782883','Bolo top de cenoura','/uploads/produtos/9208bfa7-4e20-40ec-9b9c-83baa6cfc6fe.png','Bolo de Cenoura',65.00,10),(3,_binary '','Bebidas','2026-11-27 15:13:44.287756','leite','/uploads/produtos/309f57d3-4427-4539-af2e-d082449badb2.png','leite',20.00,10);
/*!40000 ALTER TABLE `produtos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ativo` bit(1) NOT NULL,
  `email` varchar(150) NOT NULL,
  `perfil` enum('ADMIN','CLIENTE','FUNCIONARIO') NOT NULL,
  `senha` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKdms9f7l95csdi2w7w91seb01c` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,_binary '','adminfelicidade@gmail.com','ADMIN','$2a$10$F9RGsKNHCHGV7ugvSKaVc.U68mq/gbapPnl8AlltcaFI36d8jePeW'),(2,_binary '','funcionario1@gmail.com','FUNCIONARIO','$2a$10$NfP1tldMHvMifhZlvpEgAuUmdO9w33KxOxTGR9JumF5EMvUsDRuZq'),(3,_binary '','funcionario2@gmail.com','FUNCIONARIO','$2a$10$UrrKfflxfVcyqrtifzP.EuFRNEg52zLdYtjVDU37Zb1xY3iWXu4BK'),(4,_binary '','kaamanajulia@gmail.com','CLIENTE','$2a$10$Lvh4076nD5xkmIHrdztoqOS7gR1yJesyfpzNIy7s1eqouJno.dCoy'),(5,_binary '','gregorio@gmail.com','CLIENTE','$2a$10$ZJInPr2cB/DVq2byuRrbsO8ES75FQXngzCxIrQYoSSV.3S1JFaMb.'),(6,_binary '','kaiqui@gmail.com','CLIENTE','$2a$10$JSpEYcVjHags8yqsSu7Te.mlGThb8R/2Jb8qHCQcPJQaTnAD95WxS'),(7,_binary '','ana@gmail.com','FUNCIONARIO','$2a$10$oCrURiN/FqiwTLVhp1I0yeX9FyDB8DZdyjiqZPpuOxTMmF9f1arqS');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-03  7:59:20

-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: localhost    Database: ecommerce_clothing_db
-- ------------------------------------------------------
-- Server version	8.0.37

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
-- Table structure for table `address`
--

DROP TABLE IF EXISTS `address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `address` (
  `id` int NOT NULL AUTO_INCREMENT,
  `city` varchar(255) DEFAULT NULL,
  `pincode` int NOT NULL,
  `street` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `address`
--

LOCK TABLES `address` WRITE;
/*!40000 ALTER TABLE `address` DISABLE KEYS */;
INSERT INTO `address` VALUES (1,'Mumbai',123456,'Demo Street Demo Address Bhandup'),(2,'Mumbai',123456,'Demo Street Demo address'),(3,'Mumbai',123456,'Demo Street Demo address'),(4,'Mumbai',400078,'Mumbai CST, Maharashtra\nMumbai CST, Maharashtra'),(5,'Mumbai',400000,'Mumbai CST, Maharashtra\nMumbai CST, Maharashtra'),(6,'Mumbai',400000,'Mumbai CST, Maharashtra\nMumbai CST, Maharashtra'),(7,'Mumbai',400078,'Mumbai CST, Maharashtra\nMumbai CST, Maharashtra'),(8,'Mumbai',40000,'123, Elm Street, Mumbai, India'),(9,'Mumbai',400000,'Mumbai CST, Maharashtra');
/*!40000 ALTER TABLE `address` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cart`
--

DROP TABLE IF EXISTS `cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart` (
  `id` int NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `category_size_id` int NOT NULL,
  `product_id` int DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKoix88vn49phynftm8t4ytq2wm` (`category_size_id`),
  KEY `FK3d704slv66tw6x5hmbm6p2x3u` (`product_id`),
  KEY `FKl70asp4l4w0jmbm1tqyofho4o` (`user_id`),
  CONSTRAINT `FK3d704slv66tw6x5hmbm6p2x3u` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`),
  CONSTRAINT `FKl70asp4l4w0jmbm1tqyofho4o` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKoix88vn49phynftm8t4ytq2wm` FOREIGN KEY (`category_size_id`) REFERENCES `category_size` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart`
--

LOCK TABLES `cart` WRITE;
/*!40000 ALTER TABLE `cart` DISABLE KEYS */;
INSERT INTO `cart` VALUES (16,1,4,14,8),(17,2,4,7,8),(18,1,10,15,8),(19,1,4,7,9);
/*!40000 ALTER TABLE `cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `category` (
  `id` int NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` VALUES (1,'Shirt','Shirt'),(2,'Jeans','Jeans'),(4,'Jackets','Jackets'),(6,'Gown','Gown'),(8,'T-shirt','T-shirt'),(9,'Tops','Tops');
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category_size`
--

DROP TABLE IF EXISTS `category_size`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `category_size` (
  `id` int NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `size` varchar(255) DEFAULT NULL,
  `category_id` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKko9w2jke3lr73fwbiad0q3ojv` (`category_id`),
  CONSTRAINT `FKko9w2jke3lr73fwbiad0q3ojv` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category_size`
--

LOCK TABLES `category_size` WRITE;
/*!40000 ALTER TABLE `category_size` DISABLE KEYS */;
INSERT INTO `category_size` VALUES (1,'Extra Small','XS',1),(2,'Small','S',1),(3,'Medium','M',1),(4,'Large','L',1),(5,'Extra Large','XL',1),(6,'Double Extra Large','XXL',1),(7,'Waist size 28','28',2),(8,'30','30',2),(9,'32','32',2),(10,'34','34',2),(11,'36','36',2),(12,'38','38',2),(13,'S','S',4),(14,'M','M',4),(15,'L','L',4),(16,'XL','XL',4),(17,'XXL','XXL',4);
/*!40000 ALTER TABLE `category_size` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `delivery_address`
--

DROP TABLE IF EXISTS `delivery_address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `delivery_address` (
  `id` int NOT NULL AUTO_INCREMENT,
  `address_line` varchar(255) DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `downtown` varchar(255) DEFAULT NULL,
  `latitude` double NOT NULL,
  `longitude` double NOT NULL,
  `status` varchar(255) DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK6s7ir6nojgmxvx67mx13nx18n` (`user_id`),
  CONSTRAINT `FK6s7ir6nojgmxvx67mx13nx18n` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `delivery_address`
--

LOCK TABLES `delivery_address` WRITE;
/*!40000 ALTER TABLE `delivery_address` DISABLE KEYS */;
INSERT INTO `delivery_address` VALUES (2,'Bhandup West','Mumbai','Bhandup West',19.164106272696948,72.93979126357141,'Active',6),(3,'Powai','Mumbai','Powai',19.11851525331959,72.90430751342775,'Deactivated',6),(4,'Kurla West','Mumbai','Kurla West',19.072452993142,72.88589703592625,'Active',6),(5,'room no 2, demo street, mulund west, 400070','Mumbai','Mulund West',19.176304861267422,72.95261896361134,'Active',6),(6,'bhandup house full address here','Mumbai','Bhandup',19.16264996037764,72.93992884843674,'Active',9);
/*!40000 ALTER TABLE `delivery_address` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int NOT NULL AUTO_INCREMENT,
  `delivery_assigned` varchar(255) DEFAULT NULL,
  `delivery_date` varchar(255) DEFAULT NULL,
  `delivery_person_id` int NOT NULL,
  `delivery_status` varchar(255) DEFAULT NULL,
  `delivery_time` varchar(255) DEFAULT NULL,
  `order_date` varchar(255) DEFAULT NULL,
  `order_id` varchar(255) DEFAULT NULL,
  `quantity` int NOT NULL,
  `category_size_id` int NOT NULL,
  `product_id` int DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  `delivery_address_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKr9r1isk3eysc0b7lwr4jmmaox` (`category_size_id`),
  KEY `FK787ibr3guwp6xobrpbofnv7le` (`product_id`),
  KEY `FKel9kyl84ego2otj2accfd8mr7` (`user_id`),
  KEY `FKppbglsf6mc5gs4vlbsu8v08qx` (`delivery_address_id`),
  CONSTRAINT `FK787ibr3guwp6xobrpbofnv7le` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`),
  CONSTRAINT `FKel9kyl84ego2otj2accfd8mr7` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKppbglsf6mc5gs4vlbsu8v08qx` FOREIGN KEY (`delivery_address_id`) REFERENCES `delivery_address` (`id`),
  CONSTRAINT `FKr9r1isk3eysc0b7lwr4jmmaox` FOREIGN KEY (`category_size_id`) REFERENCES `category_size` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (1,'No','Pending',0,'Pending','','1757084765075','order_RDxnSJ0fnwRXQf',1,10,3,6,NULL),(2,'No','Pending',0,'Pending','','1757084876742','order_RDxpMP9LzScSuT',1,5,2,6,NULL),(3,'No','Pending',0,'Pending','','1757094880718','order_RE0fX6bDaRZMsv',2,5,1,6,NULL),(4,'No','Pending',0,'Pending','','1757095233135','order_RE0llgZ4FW3Jex',2,10,3,6,NULL),(5,'No','Pending',0,'Pending','','1757095291959','order_RE0mmgwVRDE2Ua',3,10,3,6,NULL),(6,'Yes','2025-09-06',7,'Delivered','Evening','1757095881111','order_RE0xC8FdQ3LYX6',1,3,4,6,NULL),(7,'Yes','Pending',7,'Pending','','1757182897943','order_REPf4A22FaJaji',1,4,4,6,2),(8,'Yes','Pending',7,'Pending','','1757182897943','order_REPf4A22FaJaji',1,4,2,6,2),(9,'No','Pending',0,'Pending','','1757188494097','order_RERFdjdOEvA3pQ',1,10,3,6,4),(10,'No','Pending',0,'Pending','','1757188494097','order_RERFdjdOEvA3pQ',1,4,2,6,4),(11,'Yes','2025-09-07',7,'Delivered','Morning','1757223645950','order_REbEWWT7zAIehT',3,10,3,6,5),(12,'Yes','Pending',7,'Pending','','1760263136045','order_RSWKD0gT14DCCi',1,10,15,9,6),(13,'Yes','Pending',7,'Pending','','1760263136045','order_RSWKD0gT14DCCi',1,4,7,9,6),(14,'Yes','Pending',7,'Pending','','1760263136045','order_RSWKD0gT14DCCi',1,15,6,9,6);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `otp_verification`
--

DROP TABLE IF EXISTS `otp_verification`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `otp_verification` (
  `id` int NOT NULL AUTO_INCREMENT,
  `email_id` varchar(255) DEFAULT NULL,
  `otp` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `otp_verification`
--

LOCK TABLES `otp_verification` WRITE;
/*!40000 ALTER TABLE `otp_verification` DISABLE KEYS */;
/*!40000 ALTER TABLE `otp_verification` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pg_transaction`
--

DROP TABLE IF EXISTS `pg_transaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pg_transaction` (
  `id` int NOT NULL AUTO_INCREMENT,
  `amount` decimal(38,2) DEFAULT NULL,
  `order_id` varchar(255) DEFAULT NULL,
  `raw_response` varchar(255) DEFAULT NULL,
  `receipt_id` varchar(255) DEFAULT NULL,
  `request_time` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  `customer_delivery_address_id` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKb3fqee7ei91b6u9ww8vkx0hl4` (`user_id`),
  CONSTRAINT `FKb3fqee7ei91b6u9ww8vkx0hl4` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=43 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pg_transaction`
--

LOCK TABLES `pg_transaction` WRITE;
/*!40000 ALTER TABLE `pg_transaction` DISABLE KEYS */;
INSERT INTO `pg_transaction` VALUES (1,1200.00,'order_RBxcliaPw61iZX',NULL,'1756647454270-32c62a','1756647454269','Success','Create Order',5,0),(2,1200.00,'order_RBxcliaPw61iZX','{\"razorpay_payment_id\":\"pay_RBxd0CQdCPSVnt\",\"razorpay_order_id\":\"order_RBxcliaPw61iZX\"}','1756647454270-32c62a','1756647454269','Success','Payment',5,0),(3,1000.00,'order_RDwxqpHNRlYBHj',NULL,'1757081810803-4d7682','1757081810803','Success','Create Order',6,0),(4,1000.00,'order_RDwxqpHNRlYBHj',NULL,'1757081810803-4d7682','1757081810803','Failed','Payment',6,0),(5,1000.00,'order_RDx24ag1PGX3gi',NULL,'1757082051480-68e9de','1757082051480','Success','Create Order',6,0),(6,1000.00,'order_RDx24ag1PGX3gi',NULL,'1757082051480-68e9de','1757082051480','Failed','Payment',6,0),(7,1000.00,'order_RDxAPIR4hlZ8Vz',NULL,'1757082524840-a3d3d1','1757082524840','Success','Create Order',6,0),(8,1000.00,'order_RDxAPIR4hlZ8Vz',NULL,'1757082524840-a3d3d1','1757082524840','Failed','Payment',6,0),(9,1000.00,'order_RDxBnOuuxPgxKv',NULL,'1757082603761-3a59ea','1757082603760','Success','Create Order',6,0),(10,1000.00,'order_RDxBnOuuxPgxKv',NULL,'1757082603761-3a59ea','1757082603760','Failed','Payment',6,0),(11,1000.00,'order_RDxGa1q00fmmKk',NULL,'1757082875431-ac164a','1757082875431','Success','Create Order',6,0),(12,1000.00,'order_RDxGa1q00fmmKk',NULL,'1757082875431-ac164a','1757082875431','Failed','Payment',6,0),(13,1000.00,'order_RDxOZ1Dbdpytrr',NULL,'1757083328603-058318','1757083328602','Success','Create Order',6,0),(14,1000.00,'order_RDxOZ1Dbdpytrr',NULL,'1757083328603-058318','1757083328602','Failed','Payment',6,0),(15,1000.00,'order_RDxXUXoobBAeOI',NULL,'1757083835984-f6e0bd','1757083835983','Success','Create Order',6,0),(16,1000.00,'order_RDxXUXoobBAeOI','{\"razorpay_payment_id\":\"pay_RDxXg4Np8jHQ4W\",\"razorpay_order_id\":\"order_RDxXUXoobBAeOI\"}','1757083835984-f6e0bd','1757083835983','Success','Payment',6,0),(17,1200.00,'order_RDxjDGJNNb3wFQ',NULL,'1757084501787-b8f75d','1757084501787','Success','Create Order',6,0),(18,1200.00,'order_RDxjDGJNNb3wFQ',NULL,'1757084501787-b8f75d','1757084501787','Failed','Payment',6,0),(19,1200.00,'order_RDxnSJ0fnwRXQf',NULL,'1757084742561-f4d92e','1757084742560','Success','Create Order',6,0),(20,1200.00,'order_RDxnSJ0fnwRXQf','{\"razorpay_payment_id\":\"pay_RDxnbXoVyYVNUk\",\"razorpay_order_id\":\"order_RDxnSJ0fnwRXQf\"}','1757084742561-f4d92e','1757084742560','Success','Payment',6,0),(21,1000.00,'order_RDxpMP9LzScSuT',NULL,'1757084851025-03b096','1757084851025','Success','Create Order',6,0),(22,1000.00,'order_RDxpMP9LzScSuT','{\"razorpay_payment_id\":\"pay_RDxpZXpCbWFR3Y\",\"razorpay_order_id\":\"order_RDxpMP9LzScSuT\"}','1757084851025-03b096','1757084851025','Success','Payment',6,0),(23,2000.00,'order_RE0fX6bDaRZMsv',NULL,'1757094856602-e3790e','1757094856602','Success','Create Order',6,0),(24,2000.00,'order_RE0fX6bDaRZMsv','{\"razorpay_payment_id\":\"pay_RE0fhH3EX3F33X\",\"razorpay_order_id\":\"order_RE0fX6bDaRZMsv\"}','1757094856602-e3790e','1757094856602','Success','Payment',6,0),(25,2400.00,'order_RE0llgZ4FW3Jex',NULL,'1757095211325-4d7594','1757095211325','Success','Create Order',6,0),(26,2400.00,'order_RE0llgZ4FW3Jex','{\"razorpay_payment_id\":\"pay_RE0ltcFE8zUsgK\",\"razorpay_order_id\":\"order_RE0llgZ4FW3Jex\"}','1757095211325-4d7594','1757095211325','Success','Payment',6,0),(27,3600.00,'order_RE0mmgwVRDE2Ua',NULL,'1757095269558-52c97a','1757095269558','Success','Create Order',6,0),(28,3600.00,'order_RE0mmgwVRDE2Ua','{\"razorpay_payment_id\":\"pay_RE0mwNr774wzDO\",\"razorpay_order_id\":\"order_RE0mmgwVRDE2Ua\"}','1757095269558-52c97a','1757095269558','Success','Payment',6,0),(29,1500.00,'order_RE0xC8FdQ3LYX6',NULL,'1757095860838-301d47','1757095860838','Success','Create Order',6,0),(30,1500.00,'order_RE0xC8FdQ3LYX6','{\"razorpay_payment_id\":\"pay_RE0xJMHsN8Psf3\",\"razorpay_order_id\":\"order_RE0xC8FdQ3LYX6\"}','1757095860838-301d47','1757095860838','Success','Payment',6,0),(31,2500.00,'order_REPf4A22FaJaji',NULL,'1757182869990-856a3c','1757182869990','Success','Create Order',6,2),(32,2500.00,'order_REPf4A22FaJaji','{\"razorpay_payment_id\":\"pay_REPfHxTqAPRXP9\",\"razorpay_order_id\":\"order_REPf4A22FaJaji\"}','1757182869990-856a3c','1757182869990','Success','Payment',6,2),(33,2200.00,'order_RERFdjdOEvA3pQ',NULL,'1757188469551-3f3d68','1757188469551','Success','Create Order',6,4),(34,2200.00,'order_RERFdjdOEvA3pQ','{\"razorpay_payment_id\":\"pay_RERFoGYQGr2dCl\",\"razorpay_order_id\":\"order_RERFdjdOEvA3pQ\"}','1757188469551-3f3d68','1757188469551','Success','Payment',6,4),(35,3600.00,'order_REbEWWT7zAIehT',NULL,'1757223622358-aca7b0','1757223622356','Success','Create Order',6,5),(36,3600.00,'order_REbEWWT7zAIehT','{\"razorpay_payment_id\":\"pay_REbEfxtRdTBQoy\",\"razorpay_order_id\":\"order_REbEWWT7zAIehT\"}','1757223622358-aca7b0','1757223622356','Success','Payment',6,5),(37,4500.00,'order_RSWBRQooLSd747',NULL,'1760262599150-68f5f1','1760262599149','Success','Create Order',9,6),(38,4500.00,'order_RSWBRQooLSd747',NULL,'1760262599150-68f5f1','1760262599149','Failed','Payment',9,6),(39,4500.00,'order_RSWKD0gT14DCCi',NULL,'1760263098165-6e5d38','1760263098165','Success','Create Order',9,6),(40,4500.00,'order_RSWKD0gT14DCCi','{\"razorpay_payment_id\":\"pay_RSWKdLfFDMXTne\",\"razorpay_order_id\":\"order_RSWKD0gT14DCCi\"}','1760263098165-6e5d38','1760263098165','Success','Payment',9,6),(41,1200.00,'order_RSrMwbmcn0gcAv',NULL,'1760459574537-ecc8bd','1760459574537','Success','Create Order',9,6),(42,1200.00,'order_RSrMwbmcn0gcAv',NULL,'1760459574537-ecc8bd','1760459574537','Failed','Payment',9,6);
/*!40000 ALTER TABLE `pg_transaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product`
--

DROP TABLE IF EXISTS `product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `product` (
  `id` int NOT NULL AUTO_INCREMENT,
  `description` varchar(5000) DEFAULT NULL,
  `image_name` varchar(255) DEFAULT NULL,
  `price` decimal(38,2) DEFAULT NULL,
  `purchase_price` decimal(38,2) DEFAULT NULL,
  `quantity` int NOT NULL,
  `status` varchar(255) DEFAULT NULL,
  `supplied_quantity` int NOT NULL,
  `title` varchar(255) DEFAULT NULL,
  `category_id` int DEFAULT NULL,
  `supplier_id` int DEFAULT NULL,
  `image_name2` varchar(255) DEFAULT NULL,
  `image_name3` varchar(255) DEFAULT NULL,
  `image_name4` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK1mtsbur82frn64de7balymq9s` (`category_id`),
  KEY `FKec0gveqmvukk281pw9cgc2g92` (`supplier_id`),
  CONSTRAINT `FK1mtsbur82frn64de7balymq9s` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`),
  CONSTRAINT `FKec0gveqmvukk281pw9cgc2g92` FOREIGN KEY (`supplier_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product`
--

LOCK TABLES `product` WRITE;
/*!40000 ALTER TABLE `product` DISABLE KEYS */;
INSERT INTO `product` VALUES (1,'Park Avenue Men Cotton Checkered Slim Fit Shirt','6ab98e9cb7134f9ab32e6105613bf2bf.jpg',1000.00,500.00,1099,'Deactivated',1100,'Slim Fit Formal Shirt',1,3,NULL,NULL,NULL),(2,'Dennis Lingo Men Cotton Solid Slim Fit Casual Shirts','d28bcd41c6d542788590bebb635993e5.jpg',1000.00,600.00,998,'Deactivated',1000,'Men Cotton Solid Slim Fit Casual Shirts',1,3,NULL,NULL,NULL),(3,'Lymio Baggy Denim Jeans Pants for Men (L-Jeans)','6570c3cc6af24936b9586a877ff3859d.jpg',1200.00,700.00,191,'Deactivated',200,'Baggy Denim Jeans',2,3,NULL,NULL,NULL),(4,'Women Striped Shirt,Oversized Cotton Shirt for Women,Long Sleeve Shirt 6','c7dafb956681459bae5a65466b017cbf.jpg',1500.00,1000.00,998,'Deactivated',1000,'Women Striped Shirt',1,3,NULL,NULL,NULL),(5,'Laid-back never looked this styled. This olive green checked shirt brings together utility-inspired pockets with a relaxed, versatile silhouette. Ideal for that unbuttoned-over-tee kind of day. The muted tone works great for smart casual layers. Throw it on and don’t look back.','e622050972704ac5a7adf171a444bd47.webp',1200.00,600.00,500,'Deactivated',500,'Double Pocket Checked Shirt | Olive',1,3,'95ea5d0686714158ad7cd2529f826e00.webp','a4b9f0a5309843d4acf87d9298d11220.webp','da79022c2a8146ffa895a88d5e4f6985.webp'),(6,'KOTTY Men\'s Classic Denim Jacket - Buttoned Front|Regular Fit|Long Sleeves|Distressed Detailing|Casual Outerwear','e6400a0cef0949c59795d6cdc6073285.jpg',2500.00,1500.00,399,'Active',400,'KOTTY Men\'s Classic Denim Jacket',4,3,'468c053214c2423cab4f87280222dca0.jpg','1a021ef17503443d884e77ff970eab6b.jpg','91a889e8a078424cb20c45cce5ddcafe.jpg'),(7,'StitchX Men\'s Full Sleeve Core Essentials Over-Dyed Shirt S-2XL','16aa9dacfa3947e5959134a56e6acb5c.jpg',1200.00,702.00,599,'Active',600,'StitchX Men\'s Full Sleeve',1,3,'9f6eddd06608478f87a16b16294459db.jpg','7d82e1b70493437d80ab87772b4f3823.jpg','75ced474ad69463b9dbf38a5ea955b62.jpg'),(8,'ROYALICA Gown for Women - Georgette Matt Sequence Embroidery Regular Fit A-Line Gown with Attached Dupatta for Women','d6f3a6fb392848238a62d1567e5691ef.jpg',3000.00,2000.00,100,'Active',100,'ROYALICA Gown for Women',6,3,'6baf05836bf34e64b1f58fe23d6f7801.jpg','eba9fe2f1b4f4be9aabeb3a1914df6c9.jpg','8a879323db854e6ba77f7854dcc29eb7.jpg'),(9,'Fanideaz Branded Mens Cotton Stripe Polo Full Sleeve T-Shirt','8ebaabde429f46afbed1fee011a6f58f.jpg',800.00,397.00,500,'Active',500,'Cotton Stripe Polo Full Sleeve T-Shirt',8,3,'c1bd285b883d4422a3ad061b84919fe5.jpg','dbf22a86da6441cab481d9fea2c2c347.jpg','fc4e71907e7b41dabfc9467866609a5a.jpg'),(10,'SheWill Printed Top with Contrast Tipping – Stylish Ethnic & Western Tops for Women – Summer Travel Wear, Trendy Tops for Jeans, Lightweight & Comfortable Casual Wear','2f28fffafa394038acad374d0a4f212f.jpg',500.00,200.00,1000,'Active',1000,'SheWill Printed Top with Contrast Tipping',9,3,'086958e4532e404f9aeccb53348c271e.jpg','ad292b9c39db40cd9bed41654d160d13.jpg','91405250178f4c239b3c1ebb6b0ab16c.jpg'),(11,'StitchX Men\'s Cotton Pique Regular Fit Full Sleeve Solid Knitted Shirt S-2XL','5ec2c8c732f54094a105640d3a837b04.jpg',900.00,300.00,700,'Active',700,'Men\'s Cotton Pique Regular Fit Shirt',1,3,'f6a6bc6ebffb4d04a840e7ca49424715.jpg','557d14d8c1de40c1a88f13a550bdff6e.jpg','b071293e634f41fc8e801b76feb42423.jpg'),(12,'KOTTY Men Mid Rise Straight Jeans','04108c61e9f9413ab6db96b87d8b04de.jpg',1000.00,400.00,200,'Active',200,'Men Mid Rise Straight Jeans',2,3,'43620550a31242d4ab3a56e3b02969d0.jpg','e030bfdd7a79439082a1ce1e56d9ea24.jpg','bff6d106c82a4b7c9bf2e93f91976c42.jpg'),(13,'Symbol Premium Women\'s Solid Sleeveless Wrap Top (Regular Fit | Desk-to-Dinner)','06cfb2dde16346dfa2641ff13bad2142.jpg',600.00,200.00,500,'Active',500,'Premium Women\'s Solid Sleeveless Wrap Top',9,3,'6fff0e842ce843fab5bd972212cfcd9c.jpg','182225f36ed0416d923e834c4d00af44.jpg','0476986606844e129cdb0fbeb3152f14.jpg'),(14,'StitchX Men\'s Cotton Pique Regular Fit Full Sleeve Solid Knitted Shirt S-2XL','6d44cacfc6934100a572e2a99b8a727a.jpg',900.00,400.00,500,'Deactivated',500,'Men\'s Regular Fit Full Sleeve Shirt',1,3,'abee5c5d758d47d2bd6309037c34643f.jpg','7de3c814d91241a7a8e5df75034a4ef7.jpg','b684f6f77fb54235b8742b90b8771e20.jpg'),(15,'KOTTY Men’s Relaxed Fit Straight-Leg Jeans|Comfortable & Durable Denim Jeans','46091fd8b9944cf8bfa1de8b778be28a.jpg',800.00,300.00,499,'Active',500,'Men’s Relaxed Fit Straight-Leg Jeans',2,3,'2f07f45182724676918fe9e8140bcdc6.jpg','f6890ba92a1a471e9e4d6856e781d7a9.jpg','2585b03930294f0ba43cdbdb1ad01ffb.jpg');
/*!40000 ALTER TABLE `product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `review`
--

DROP TABLE IF EXISTS `review`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `review` (
  `id` int NOT NULL AUTO_INCREMENT,
  `review` varchar(255) DEFAULT NULL,
  `star` int NOT NULL,
  `product_id` int DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKiyof1sindb9qiqr9o8npj8klt` (`product_id`),
  KEY `FKiyf57dy48lyiftdrf7y87rnxi` (`user_id`),
  CONSTRAINT `FKiyf57dy48lyiftdrf7y87rnxi` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKiyof1sindb9qiqr9o8npj8klt` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `review`
--

LOCK TABLES `review` WRITE;
/*!40000 ALTER TABLE `review` DISABLE KEYS */;
INSERT INTO `review` VALUES (1,'The product is really good',5,7,9),(2,'shirt fabric is really awesome',3,7,8),(3,'Shirt color is really attractive',5,7,8);
/*!40000 ALTER TABLE `review` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `email_id` varchar(255) DEFAULT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `phone_no` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `address_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_dhlcfg8h1drrgu0irs1ro3ohb` (`address_id`),
  CONSTRAINT `FKddefmvbrws3hvl5t0hnnsv8ox` FOREIGN KEY (`address_id`) REFERENCES `address` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'demo.admin@demo.com',NULL,NULL,'$2a$10$TuEqbUTQs/q9boVntOuyve63w4bI1Y8L9x6nHG4yF8r/OFJ//aDgC',NULL,'Admin',NULL),(2,'irfan@demo.com','Irfan','Khan','$2a$10$PFOYW1vZMpqxy8fGcD1iiO4OMJbkkcB3nn6zJhEgd6gesPbTOCz5S','1234567980','Delivery',1),(3,'sachin@demo.com','Sachin','Kumar','$2a$10$3kmBc5PLRzavKstPU6tSBOF0yh2fWo2nqM/KUAPTHO8uJhWe9Y.Xi','1324567890','Supplier',2),(4,'jafer@demo.com','Jafer','Khan','$2a$10$nhAfI8qeOzM69iPo6mIVQumRu5A.3HRK2abKauk6KI7W4H9p8JwWq','1234567890','Customer',3),(5,'contact.codewithmurad@gmail.com','Murad','Ali','$2a$10$/hNnJ1lI5s6FMcyWZGQ93eAXO/LEpG46lnFnBiDIPyNn.lurA4GsO','8767663594','Customer',4),(6,'slider8672@gmail.com','Slider','Ali','$2a$10$.1/xEM74NTqoMRyl0Iz57.oRWO/g7smH6gILAc3y2LEAE/PIsHkpK','7894561230','Customer',6),(7,'rohit@demo.com','Rohit','Kumar','$2a$10$k4JDezxnSlEuKCfqFGal0uqUV39YFi6im1DMBPx2l1XfIQ9sFSEei','1234567890','Delivery',7),(8,'ibrahim@demo.com','Ibrahim','Khan','$2a$10$VDfMzBSDDxlOfaK1LcCDQ.04/5ZawnszV0by1aMuekgCbM7WMoXiu','1234567890','Customer',8),(9,'mubarak@demo.com','Mubarak','Ali','$2a$10$2IZPFiKOPXHtktS0V4J/v.hrFAlvO354tyj3JeA5KlZc3xujE8jxy','7984561320','Customer',9);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wishlist`
--

DROP TABLE IF EXISTS `wishlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `wishlist` (
  `id` int NOT NULL AUTO_INCREMENT,
  `created_at` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  `user_id` int NOT NULL,
  `product_id` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKqchevbfw5wq0f4uqacns02rp7` (`product_id`),
  CONSTRAINT `FKqchevbfw5wq0f4uqacns02rp7` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wishlist`
--

LOCK TABLES `wishlist` WRITE;
/*!40000 ALTER TABLE `wishlist` DISABLE KEYS */;
INSERT INTO `wishlist` VALUES (1,'1759793714915','Deactivated',9,3),(2,'1759793714922','Deactivated',9,2),(3,'1759690672684','Deactivated',9,6),(4,'1759690672690','Deactivated',9,12),(5,'1759690672695','Deactivated',9,14),(6,'1759861347377','Deactivated',9,8),(7,'1760266205800','Deactivated',8,7),(8,'1760266205804','Deactivated',8,15),(9,'1760266500173','Active',8,8),(10,'1760266545056','Active',8,7),(11,'1760459408938','ACTIVE',8,10);
/*!40000 ALTER TABLE `wishlist` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-10-15  0:10:23

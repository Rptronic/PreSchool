-- MySQL dump 10.13  Distrib 8.0.30, for Win64 (x86_64)
--
-- Host: localhost    Database: pregalle
-- ------------------------------------------------------
-- Server version	8.0.30

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `pregalle`
--

/*!40000 DROP DATABASE IF EXISTS `pregalle`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `pregalle` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `pregalle`;

--
-- Table structure for table `addcourse`
--

DROP TABLE IF EXISTS `addcourse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `addcourse` (
  `idaddCourse` int NOT NULL AUTO_INCREMENT,
  `indexNo` varchar(45) DEFAULT NULL,
  `name` varchar(45) DEFAULT NULL,
  `Year` varchar(45) DEFAULT NULL,
  `cat` varchar(45) DEFAULT NULL,
  `installment` varchar(45) DEFAULT NULL,
  `amount` varchar(45) DEFAULT NULL,
  `date` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idaddCourse`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `addcourse`
--

LOCK TABLES `addcourse` WRITE;
/*!40000 ALTER TABLE `addcourse` DISABLE KEYS */;
INSERT INTO `addcourse` VALUES (1,'12','a','2022','PreSchool','3','24000.00','2022/09/06 11:43:19');
/*!40000 ALTER TABLE `addcourse` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(45) NOT NULL,
  `password` varchar(45) DEFAULT NULL,
  `type` varchar(45) DEFAULT NULL,
  `visblename` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username_UNIQUE` (`username`),
  UNIQUE KEY `visiblename_UNIQUE` (`visblename`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES (2,'a','CoZbe6q/yGkG/5R/W6Vl9Q==','Admin',NULL),(3,'upek123','twj/g7x550xCpUavatyI0w==','Admin','Upeksha');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `classpayments`
--

DROP TABLE IF EXISTS `classpayments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `classpayments` (
  `idclassPayments` int NOT NULL AUTO_INCREMENT,
  `indexno` varchar(45) DEFAULT NULL,
  `name` varchar(45) DEFAULT NULL,
  `reason` varchar(45) DEFAULT NULL,
  `paymentdate` varchar(45) DEFAULT NULL,
  `paidamount` varchar(45) DEFAULT NULL,
  `date` varchar(45) DEFAULT NULL,
  `invoice_no` varchar(45) DEFAULT NULL,
  `paidYear` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idclassPayments`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `classpayments`
--

LOCK TABLES `classpayments` WRITE;
/*!40000 ALTER TABLE `classpayments` DISABLE KEYS */;
INSERT INTO `classpayments` VALUES (1,'0','0','0','0','0','0','0',NULL),(2,'12','a','Day Care','2022/04/09','25000','2022/09/09 02:53:53','1','2022'),(7,'12','a','Day Care','2022/09/10','24000','2022/09/10 03:32:57','2','2022'),(8,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'');
/*!40000 ALTER TABLE `classpayments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `logusers`
--

DROP TABLE IF EXISTS `logusers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `logusers` (
  `idlogusers` int NOT NULL AUTO_INCREMENT,
  `date` varchar(45) DEFAULT NULL,
  `username` varchar(45) DEFAULT NULL,
  `visiblename` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idlogusers`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `logusers`
--

LOCK TABLES `logusers` WRITE;
/*!40000 ALTER TABLE `logusers` DISABLE KEYS */;
INSERT INTO `logusers` VALUES (1,'2022/09/13 01:03:08','a',NULL),(2,'2022/09/13 03:52:47',NULL,NULL),(3,'2022/09/13 03:53:26',NULL,NULL),(4,'2022/09/13 03:55:02',NULL,NULL),(5,'2022/09/13 03:57:13',NULL,NULL),(6,'2022/09/13 03:58:30',NULL,NULL),(7,'2022/09/13 03:59:07',NULL,NULL),(8,'2022/09/13 04:00:21',NULL,NULL),(9,'2022/09/13 04:01:56',NULL,NULL),(10,'2022/09/13 04:02:19','upek123','Upeksha'),(11,'2022/09/13 04:04:44','upek123','Upeksha'),(12,'2022/09/13 04:10:22','upek123','Upeksha'),(13,'2022/09/13 04:10:45','upek123','Upeksha');
/*!40000 ALTER TABLE `logusers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `st_reason`
--

DROP TABLE IF EXISTS `st_reason`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `st_reason` (
  `idst_reason` int NOT NULL AUTO_INCREMENT,
  `st_reason` varchar(45) DEFAULT NULL,
  `status` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idst_reason`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `st_reason`
--

LOCK TABLES `st_reason` WRITE;
/*!40000 ALTER TABLE `st_reason` DISABLE KEYS */;
INSERT INTO `st_reason` VALUES (5,'Concert Fee','Active'),(6,'Day Care','Active');
/*!40000 ALTER TABLE `st_reason` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student_detail`
--

DROP TABLE IF EXISTS `student_detail`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student_detail` (
  `idstudent_details` int NOT NULL AUTO_INCREMENT,
  `student_name` varchar(45) NOT NULL,
  `student_dob` varchar(45) DEFAULT NULL,
  `student_age` varchar(45) DEFAULT NULL,
  `student_type` varchar(45) DEFAULT NULL,
  `student_mname` varchar(45) DEFAULT NULL,
  `mjob` varchar(45) DEFAULT NULL,
  `fname` varchar(45) DEFAULT NULL,
  `fjob` varchar(45) DEFAULT NULL,
  `s_address` varchar(45) DEFAULT NULL,
  `p_address` varchar(45) DEFAULT NULL,
  `p_u_address` varchar(45) DEFAULT NULL,
  `f_mobile` varchar(45) DEFAULT NULL,
  `m_mobile` varchar(45) DEFAULT NULL,
  `landno` varchar(45) DEFAULT NULL,
  `whatsapp` varchar(45) DEFAULT NULL,
  `parent_state` varchar(45) DEFAULT NULL,
  `student_index` varchar(45) NOT NULL,
  `date` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idstudent_details`),
  UNIQUE KEY `student_index_UNIQUE` (`student_index`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student_detail`
--

LOCK TABLES `student_detail` WRITE;
/*!40000 ALTER TABLE `student_detail` DISABLE KEYS */;
INSERT INTO `student_detail` VALUES (2,'a','1991/09/10','20',NULL,'r','t','u','b','88','w','rt','076','077','041','0777','married','1234','2022/09/05 12:00:23'),(4,'a','1991/09/10','20',NULL,'r','t','u','b','88','w','rt','076','077','041','0777','married','12345','2022/09/05 12:04:21'),(5,'a','1991/09/10','14',NULL,'aa','ww','ar','ty','b','adrt','adyr','0777','076','0766','056','married','1','2022/09/05 12:07:49'),(6,'a','1991/09/10','14',NULL,'aa','ww','ar','ty','b','adrt','adyr','0777','076','0766','056','divorced','1s','2022/09/05 12:08:01');
/*!40000 ALTER TABLE `student_detail` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2022-09-13  5:06:16

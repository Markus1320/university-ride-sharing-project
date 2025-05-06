-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: sepdrive
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `dtype` varchar(31) NOT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `birth_date` date DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `otp_code` varchar(255) DEFAULT NULL,
  `otp_expiry` datetime(6) DEFAULT NULL,
  `otp_verified` bit(1) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `profile_pictureurl` varchar(255) DEFAULT NULL,
  `rating` double NOT NULL,
  `role` enum('CUSTOMER','DRIVER') DEFAULT NULL,
  `total_rides` int NOT NULL,
  `username` varchar(255) DEFAULT NULL,
  `car_class` enum('DELUXE','MEDIUM','SMALL') DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES ('User',2,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$rueCyWKkNpw//DloUBkcIeC0ad.MhRs.OqAoPkqi7rGG/vHXRQDUW',NULL,0,NULL,0,'Anna',NULL),('User',4,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$S82onj9XpvgV5xS.L2shTO7b9g0eIIxmMmGi6T0kfQy0rw3d6AVF.',NULL,0,NULL,0,'Anna',NULL),('User',6,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$fHk4yDe6aCjYdwNu8PbeouceJzi5i4HFSzl.NovxIUC8C94R3RVJu',NULL,0,NULL,0,'Anna',NULL),('User',8,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$uHJqYK7l5gjcS6bugb98HOXqAgW81T1x4U4oiXegVGn98RihO99Ba',NULL,0,NULL,0,'Anna',NULL),('User',10,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$gjZrfy4Wc2YO47.sJpr5Ee3x7QNzG1GDJfXQy84SLs9BuyqsGIKR2',NULL,0,NULL,0,'Anna',NULL),('User',12,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$LeFiWmMFZ8DOXE2uJ1T5tepX.dW9hdeDP..YmhTPqpVprGkTIaZwW',NULL,0,NULL,0,'Anna',NULL),('User',14,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$1JjAIGLg6jVhNoWzp6kjhuujGxveWbZtHfSF1EpyZajEJXlTveTnC',NULL,0,NULL,0,'Anna',NULL),('User',16,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$9RQyNOFGxQCbe8T26dEolOyZkrJ1QWjPxIuz.b5g16eLEU6./tOXm',NULL,0,NULL,0,'Anna',NULL),('User',18,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$7Yi4KCdG9B1.bTrAUUpaju823csrxDWGQ/nb9CVjiXNbWBhbOSyyK',NULL,0,NULL,0,'Anna',NULL),('User',20,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$NqA8hINxJZRbW8kLoTmd8O2Ps1ahVY5W3NNj.hRZLjBf16UQ5t6GC',NULL,0,NULL,0,'Anna',NULL),('User',22,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$9hAOhe.BZMRc3/.uHB4/MuCvb89nSOXXtUeouSWjQIBjRLe/SzRvm',NULL,0,NULL,0,'Anna',NULL),('User',24,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$ETYyj1k4ah7XrrzI4qQGh.4UqK3oI.l8miJ4LJMeziM0t0GlicANu',NULL,0,NULL,0,'Anna',NULL),('User',26,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$6tcIaTfpIkJhslIsHq6GBeYDMnFFrXJiB2edhkDWFHEp6PY7pZms6',NULL,0,NULL,0,'Anna',NULL),('User',27,NULL,'max.sepdrive@gmail.com',NULL,NULL,NULL,NULL,_binary '','$2a$10$t0J0a8rhR1MVdoc9WzhZJeew4G2tEi13ScWK/NF1fRvHxGhcnPM8y',NULL,0,NULL,0,'Max',NULL),('User',28,NULL,'anna@example.com',NULL,NULL,NULL,NULL,_binary '\0','$2a$10$c5tJG3RLCDoQL8H4OptdjuQDdP27g6HV55YUAxm7wBSq/oD1qEwIK',NULL,0,NULL,0,'Anna',NULL);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-06 10:45:41

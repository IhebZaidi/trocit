-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mer. 15 fév. 2023 à 15:01
-- Version du serveur : 10.4.27-MariaDB
-- Version de PHP : 8.2.0

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `trocit`
--

-- --------------------------------------------------------

--
-- Structure de la table `club`
--

CREATE TABLE `club` (
  `Id` int(250) NOT NULL,
  `Club_name` varchar(250) NOT NULL,
  `Manager_name` varchar(250) NOT NULL,
  `Capacity` int(250) NOT NULL,
  `Location` varchar(250) NOT NULL,
  `Id_communaute` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `club`
--

INSERT INTO `club` (`Id`, `Club_name`, `Manager_name`, `Capacity`, `Location`, `Id_communaute`) VALUES
(3, 'Innovation Geeks', 'Iheb_Zaidi', 10, 'FR', 8),
(4, 'dev', 'Yassine_Boulares', 10, 'TN', 9),
(5, 'devops', 'Hama', 12, 'FR', 10);

-- --------------------------------------------------------

--
-- Structure de la table `communauté`
--

CREATE TABLE `communauté` (
  `Id` int(250) NOT NULL,
  `Nom` varchar(250) NOT NULL,
  `Description` varchar(250) NOT NULL,
  `Type` varchar(250) NOT NULL,
  `Location` varchar(250) NOT NULL,
  `Date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `communauté`
--

INSERT INTO `communauté` (`Id`, `Nom`, `Description`, `Type`, `Location`, `Date`) VALUES
(8, 'BigData', 'aaaa', 'IT', 'tunis', '3923-01-02'),
(9, 'Informatique', 'bbbb', 'Science', 'Médenine', '3923-01-02'),
(10, 'BigData', 'cccc', 'Gestion', 'Sousse', '3923-01-02');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `club`
--
ALTER TABLE `club`
  ADD PRIMARY KEY (`Id`),
  ADD KEY `Id_communaute` (`Id_communaute`);

--
-- Index pour la table `communauté`
--
ALTER TABLE `communauté`
  ADD PRIMARY KEY (`Id`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `club`
--
ALTER TABLE `club`
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT pour la table `communauté`
--
ALTER TABLE `communauté`
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `club`
--
ALTER TABLE `club`
  ADD CONSTRAINT `club_communaute` FOREIGN KEY (`Id_communaute`) REFERENCES `communauté` (`Id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

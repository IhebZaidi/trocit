-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : dim. 05 mars 2023 à 17:03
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
(10, 'DEVOPS', 'Iheb Zaidi', 12, 'France', 17);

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
(11, 'IT', '', '', '', '2023-02-22'),
(12, 'HKVLH', 'UOGJGKJG', 'JLVJ?./', 'LJJ', '2023-02-22'),
(13, 'BigData', 'ccCCC', 'Gestion', 'Sousse', '2023-02-22'),
(14, 'NOM', 'YUFIDTC', 'LUHIK', 'AAA', '2023-02-22'),
(17, 'AA', 'AA', 'AA', 'AA', '2023-02-22'),
(18, 'Big Data', 'Hello', 'IT', 'Médenine', '2023-02-22'),
(20, 'IT', 'DEVOPES', 'informatique', 'France', '2023-02-23');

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
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT pour la table `communauté`
--
ALTER TABLE `communauté`
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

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

-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mar. 07 mars 2023 à 01:43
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
(33, 'inovation', 'IHEB', 12, 'FR', 18),
(34, 'TURING', 'JIHED', 12, 'ITALIE', 18),
(38, 'erger', 'dfqsf', 12, 'EFEF', 18),
(40, 'xccc', 'ccc', 12, 'FFF', 18);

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
(18, 'Big Data', 'Hello', 'IT', 'Médenine', '2023-02-22'),
(20, 'IT', 'DEVOPES', 'informatique', 'France', '2023-02-23'),
(32, 'JHUGU', 'JJBJB', 'KJJIKJK', 'KJHIH', '2023-03-06');

-- --------------------------------------------------------

--
-- Structure de la table `rating`
--

CREATE TABLE `rating` (
  `id` int(11) NOT NULL,
  `avis` varchar(255) NOT NULL,
  `rate` int(11) NOT NULL,
  `id_comm` int(11) NOT NULL,
  `id_utilisateur` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `rating`
--

INSERT INTO `rating` (`id`, `avis`, `rate`, `id_comm`, `id_utilisateur`) VALUES
(6, 'Nice', 5, 18, 1),
(7, '', 5, 18, 1),
(8, 'rhnt,è,tuk', 5, 18, 1),
(9, 'efùlkzrgr', 5, 18, 1),
(10, 'OJT4I3PTIZY', 5, 18, 1),
(11, 'QETYHSRJ', 5, 18, 1),
(12, 'EFERGER', 5, 18, 1),
(13, 'sdfz', 5, 20, 1),
(14, 'qFZFZE', 5, 18, 1),
(15, 'ZDERFG', 5, 18, 1),
(16, '', 5, 18, 1),
(17, 'dvevtrb', 2, 18, 1),
(18, 'qdfz', 3, 18, 1),
(19, 'rgege', 5, 18, 1);

-- --------------------------------------------------------

--
-- Structure de la table `utilisateur`
--

CREATE TABLE `utilisateur` (
  `id` int(11) NOT NULL,
  `nom` varchar(222) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `utilisateur`
--

INSERT INTO `utilisateur` (`id`, `nom`) VALUES
(1, 'DADAAD');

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
-- Index pour la table `rating`
--
ALTER TABLE `rating`
  ADD PRIMARY KEY (`id`),
  ADD KEY `da` (`id_comm`),
  ADD KEY `daa` (`id_utilisateur`);

--
-- Index pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `club`
--
ALTER TABLE `club`
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT pour la table `communauté`
--
ALTER TABLE `communauté`
  MODIFY `Id` int(250) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=33;

--
-- AUTO_INCREMENT pour la table `rating`
--
ALTER TABLE `rating`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- AUTO_INCREMENT pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `club`
--
ALTER TABLE `club`
  ADD CONSTRAINT `club_communaute` FOREIGN KEY (`Id_communaute`) REFERENCES `communauté` (`Id`);

--
-- Contraintes pour la table `rating`
--
ALTER TABLE `rating`
  ADD CONSTRAINT `da` FOREIGN KEY (`id_comm`) REFERENCES `communauté` (`Id`),
  ADD CONSTRAINT `daa` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateur` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

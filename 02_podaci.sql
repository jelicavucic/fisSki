SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE `mydb`.`REZULTAT_TIMA`;
TRUNCATE TABLE `mydb`.`SASTAV_TIMA`;
TRUNCATE TABLE `mydb`.`PRIJAVA_TIMA`;
TRUNCATE TABLE `mydb`.`TIM`;
TRUNCATE TABLE `mydb`.`REZULTAT_TRKE`;
TRUNCATE TABLE `mydb`.`PROLAZNO_VRIJEME`;
TRUNCATE TABLE `mydb`.`STARTNA_LISTA`;
TRUNCATE TABLE `mydb`.`PRIJAVA`;
TRUNCATE TABLE `mydb`.`REZULTAT_VOZNJE`;
TRUNCATE TABLE `mydb`.`VOZNJA`;
TRUNCATE TABLE `mydb`.`TRKA`;
TRUNCATE TABLE `mydb`.`TAKMICENJE`;
TRUNCATE TABLE `mydb`.`STAZA`;
TRUNCATE TABLE `mydb`.`MJESTO`;
TRUNCATE TABLE `mydb`.`DISCIPLINA`;
TRUNCATE TABLE `mydb`.`SEZONA`;
TRUNCATE TABLE `mydb`.`SKIJAS`;
TRUNCATE TABLE `mydb`.`NACIJA`;
-- ==========================================
-- 1. NACIJE
-- ==========================================
INSERT INTO `NACIJA` (`idNacija`, `kod`, `naziv`) VALUES 
(1, 'SUI', 'Svajcarska'), (2, 'NOR', 'Norveska'), (3, 'AUT', 'Austrija'),
(4, 'ITA', 'Italija'), (5, 'USA', 'SAD'), (6, 'SVK', 'Slovacka'),
(7, 'SLO', 'Slovenija'), (8, 'FRA', 'Francuska'), (9, 'GER', 'Njemacka'),
(10, 'CRO', 'Hrvatska'), (11, 'SWE', 'Svedska'), (12, 'CAN', 'Kanada');

-- ==========================================
-- 2. SKIJASI 
-- ==========================================
INSERT INTO `SKIJAS` (`fisCode`, `ime`, `prezime`, `datumRodjenja`, `pol`, `aktivan`, `NACIJA_idNacija`) VALUES 
(1, 'Marco', 'Odermatt', '1997-10-08', 'M', 1, 1),
(2, 'Aleksander', 'Kilde', '1992-09-21', 'M', 1, 2),
(3, 'Henrik', 'Kristoffersen', '1994-07-02', 'M', 1, 2),
(4, 'Lucas', 'Braathen', '2000-04-19', 'M', 1, 2),
(5, 'Manuel', 'Feller', '1992-10-13', 'M', 1, 3),
(6, 'Loic', 'Meillard', '1996-10-29', 'M', 1, 1),
(7, 'Vincent', 'Kriechmayr', '1991-10-01', 'M', 1, 3),
(8, 'Dominik', 'Paris', '1989-04-14', 'M', 1, 4),
(9, 'Linus', 'Strasser', '1992-11-06', 'M', 1, 9),
(10, 'Filip', 'Zubcic', '1993-01-27', 'M', 1, 10),
(11, 'Alexis', 'Pinturault', '1991-03-20', 'M', 1, 8),
(12, 'Clement', 'Noel', '1997-05-03', 'M', 1, 8),
(13, 'Dave', 'Ryding', '1986-12-05', 'M', 1, 9),
(14, 'Atle Lie', 'McGrath', '2000-04-21', 'M', 1, 2),
(15, 'Marco', 'Schwarz', '1995-08-16', 'M', 1, 3),
(16, 'Zan', 'Kranjec', '1992-11-15', 'M', 1, 7),
(17, 'River', 'Radamus', '1998-02-12', 'M', 1, 5),
(18, 'Mattia', 'Casse', '1990-02-19', 'M', 1, 4),
(19, 'Cyprien', 'Sarrazin', '1994-10-13', 'M', 1, 8),
(20, 'Cameron', 'Alexander', '1997-05-31', 'M', 1, 12),

(21, 'Mikaela', 'Shiffrin', '1995-03-13', 'F', 1, 5),
(22, 'Petra', 'Vlhova', '1995-06-13', 'F', 1, 6),
(23, 'Lara', 'Gut-Behrami', '1991-04-27', 'F', 1, 1),
(24, 'Federica', 'Brignone', '1990-07-14', 'F', 1, 4),
(25, 'Sofia', 'Goggia', '1992-11-15', 'F', 1, 4),
(26, 'Wendy', 'Holdener', '1993-05-12', 'F', 1, 1),
(27, 'Michelle', 'Gisin', '1993-12-05', 'F', 1, 1),
(28, 'Marta', 'Bassino', '1996-02-27', 'F', 1, 4),
(29, 'Corinne', 'Suter', '1994-09-28', 'F', 1, 1),
(30, 'Ilka', 'Stuhec', '1990-10-26', 'F', 1, 7),
(31, 'Sara', 'Hector', '1992-09-04', 'F', 1, 11),
(32, 'Alice', 'Robinson', '2001-12-01', 'F', 1, 1),
(33, 'Ester', 'Ledecka', '1995-03-23', 'F', 1, 6),
(34, 'Cornelia', 'Hutter', '1992-10-29', 'F', 1, 3),
(35, 'Stephanie', 'Venier', '1993-12-19', 'F', 1, 3),
(36, 'Katharina', 'Liensberger', '1997-04-01', 'F', 1, 3),
(37, 'Anna', 'Swenn-Larsson', '1991-06-18', 'F', 1, 11),
(38, 'Andreja', 'Slokar', '1997-10-15', 'F', 1, 7),
(39, 'Leona', 'Popovic', '1997-11-13', 'F', 1, 10),
(40, 'Paula', 'Moltzan', '1994-04-07', 'F', 1, 5);

-- ==========================================
-- 3. SEZONE 
-- ==========================================
INSERT INTO `SEZONA` (`idSezona`, `datumPocetka`, `datumZavrsetka`, `godina`, `naziv`) VALUES 
(1, '2023-10-01', '2024-03-31', 2024, '2023/2024'),
(2, '2024-10-01', '2025-03-31', 2025, '2024/2025'),
(3, '2025-10-01', '2026-03-31', 2026, '2025/2026');

-- ==========================================
-- 4. DISCIPLINE
-- ==========================================
INSERT INTO `DISCIPLINA` (`idDisciplina`, `naziv`, `oznaka`) VALUES 
(1, 'Spust', 'DH'), (2, 'Super-G', 'SG'), (3, 'Veleslalom', 'GS'), (4, 'Slalom', 'SL');

-- ==========================================
-- 5. MJESTA I STAZE
-- ==========================================
INSERT INTO `MJESTO` (`idMjesto`, `naziv`, `drzava`) VALUES 
(1, 'Kitzbuhel', 'Austrija'), (2, 'Schladming', 'Austrija'), (3, 'Cortina', 'Italija'),
(4, 'Adelboden', 'Svajcarska'), (5, 'Flachau', 'Austrija'), (6, 'Kranjska Gora', 'Slovenija'),
(7, 'Levi', 'Finska'), (8, 'St. Moritz', 'Svajcarska'), (9, 'Soelden', 'Austrija');

INSERT INTO `STAZA` (`idStaza`, `naziv`, `pocetnaVisina`, `zavrsnaVisina`, `visinskaRazlika`, `duzina`, `MJESTO_idMjesto`) VALUES 
(1, 'Streif', 1665, 805, 860, 3312, 1),
(2, 'Planai', 1749, 745, 1004, 3200, 2),
(3, 'Olympia', 2320, 1560, 760, 2560, 3),
(4, 'Chuenisbargli', 1730, 1290, 440, 1430, 4),
(5, 'Hermann Maier', 1146, 955, 191, 600, 5),
(6, 'Podkoren', 1278, 836, 442, 1200, 6),
(7, 'Levi Black', 438, 258, 180, 600, 7),
(8, 'Corviglia', 2685, 2040, 645, 2500, 8),
(9, 'Rettenbach', 3040, 2670, 370, 1100, 9);

-- ==========================================
-- 6. TAKMICENJA 
-- ==========================================
INSERT INTO `TAKMICENJE` (`idTakmicenje`, `naziv`, `datumPocetka`, `datumZavrsetka`, `SEZONA_idSezona`, `MJESTO_idMjesto`) VALUES 
-- Sezona 1
(1, 'Hahnenkamm', '2024-01-15', '2024-01-21', 1, 1),
(2, 'Night Race', '2024-01-23', '2024-01-24', 1, 2),
(3, 'Cortina Classic', '2024-01-25', '2024-01-28', 1, 3),
-- Sezona 2
(4, 'Adelboden Fest', '2025-01-05', '2025-01-07', 2, 4),
(5, 'Flachau Slalom', '2025-01-16', '2025-01-16', 2, 5),
(6, 'Pokal Vitranc', '2025-03-09', '2025-03-10', 2, 6),
-- Sezona 3
(7, 'Levi Opening', '2025-11-16', '2025-11-17', 3, 7),
(8, 'St. Moritz Speed', '2025-12-07', '2025-12-08', 3, 8),
(9, 'Soelden Opening', '2025-10-26', '2025-10-27', 3, 9);

-- ==========================================
-- 7. TRKE 
-- ==========================================
INSERT INTO `TRKA` (`idTrka`, `datumTrke`, `pol`, `format_trke`, `status`, `TAKMICENJE_idTakmicenje`, `DISCIPLINA_idDisciplina`, `STAZA_idStaza`) VALUES 
-- Sezona 1
(1, '2024-01-20', 'M', 'POJEDINACNO', 'ZAVRSENA', 1, 1, 1), 
(2, '2024-01-24', 'M', 'POJEDINACNO', 'ZAVRSENA', 2, 4, 2), 
(3, '2024-01-26', 'F', 'POJEDINACNO', 'ZAVRSENA', 3, 1, 3), 
-- Sezona 2
(4, '2025-01-06', 'M', 'POJEDINACNO', 'ZAVRSENA', 4, 3, 4), 
(5, '2025-01-16', 'F', 'POJEDINACNO', 'ZAVRSENA', 5, 4, 5), 
(6, '2025-03-09', 'F', 'POJEDINACNO', 'ZAVRSENA', 6, 3, 6), 
-- Sezona 3
(7, '2025-11-16', 'F', 'POJEDINACNO', 'ZAVRSENA', 7, 4, 7), 
(8, '2025-12-08', 'F', 'POJEDINACNO', 'ZAVRSENA', 8, 2, 8),
(9, '2025-10-27', 'M', 'POJEDINACNO', 'ZAVRSENA', 9, 3, 9); 

-- ==========================================
-- 8. STARTNE LISTE 
-- ==========================================
INSERT INTO `STARTNA_LISTA` (`startniBroj`, `TRKA_idTrka`, `SKIJAS_fisCode`) VALUES 
-- Trka 1 (M)
(1, 1, 1), (2, 1, 2), (3, 1, 7), (4, 1, 8), (5, 1, 18), (6, 1, 19),
-- Trka 2 (M)
(1, 2, 3), (2, 2, 4), (3, 2, 5), (4, 2, 9), (5, 2, 12), (6, 2, 13),
-- Trka 3 (F)
(1, 3, 23), (2, 3, 25), (3, 3, 29), (4, 3, 30), (5, 3, 34), (6, 3, 35),
-- Trka 4 (M)
(1, 4, 1), (2, 4, 3), (3, 4, 6), (4, 4, 10), (5, 4, 11), (6, 4, 16),
-- Trka 5 (F)
(1, 5, 21), (2, 5, 22), (3, 5, 26), (4, 5, 36), (5, 5, 37), (6, 5, 38), (7, 5, 39),
-- Trka 6 (F)
(1, 6, 21), (2, 6, 23), (3, 6, 24), (4, 6, 28), (5, 6, 31), (6, 6, 32),
-- Trka 7 (F)
(1, 7, 21), (2, 7, 22), (3, 7, 26), (4, 7, 36), (5, 7, 37), (6, 7, 40),
-- Trka 8 (F)
(1, 8, 23), (2, 8, 24), (3, 8, 25), (4, 8, 29), (5, 8, 33), (6, 8, 34),
-- Trka 9 (M)
(1, 9, 1), (2, 9, 3), (3, 9, 4), (4, 9, 5), (5, 9, 6), (6, 9, 10), (7, 9, 16);

-- ==========================================
-- 9. REZULTATI TRKA 
-- ==========================================
INSERT INTO `REZULTAT_TRKE` (`TRKA_idTrka`, `SKIJAS_fisCode`, `ukupnoVrijeme`, `plasman`, `bodovi`, `status`) VALUES 
-- Trka 1 (M Spust - Sezona 1)
(1, 1, '01:55:10', 1, 100, 'KLASIFIKOVAN'),
(1, 2, '01:55:40', 2, 80, 'KLASIFIKOVAN'), 
(1, 7, '01:56:15', 3, 60, 'KLASIFIKOVAN'),
(1, 8, '01:57:00', 4, 50, 'KLASIFIKOVAN'),
(1, 18, NULL, NULL, 0, 'DNF'),
(1, 19, NULL, NULL, 0, 'DSQ'),

-- Trka 2 (M Slalom - Sezona 1)
(2, 3, '01:40:20', 1, 100, 'KLASIFIKOVAN'),
(2, 4, '01:40:55', 2, 80, 'KLASIFIKOVAN'),
(2, 12, '01:41:10', 3, 60, 'KLASIFIKOVAN'),
(2, 9, '01:41:30', 4, 50, 'KLASIFIKOVAN'),
(2, 5, NULL, NULL, 0, 'DNF'),
(2, 13, NULL, NULL, 0, 'DNF'),

-- Trka 3 (F Spust - Sezona 1)
(3, 25, '01:33:40', 1, 100, 'KLASIFIKOVAN'),
(3, 29, '01:34:10', 2, 80, 'KLASIFIKOVAN'),
(3, 30, '01:34:45', 3, 60, 'KLASIFIKOVAN'),
(3, 34, '01:35:00', 4, 50, 'KLASIFIKOVAN'),
(3, 23, NULL, NULL, 0, 'DNF'),
(3, 35, NULL, NULL, 0, 'DNF'),

-- Trka 4 (M Veleslalom - Sezona 2)
(4, 1, '02:10:15', 1, 100, 'KLASIFIKOVAN'),
(4, 16, '02:10:40', 2, 80, 'KLASIFIKOVAN'), 
(4, 11, '02:11:05', 3, 60, 'KLASIFIKOVAN'),
(4, 6, '02:11:50', 4, 50, 'KLASIFIKOVAN'),
(4, 10, '02:12:10', 5, 45, 'KLASIFIKOVAN'),
(4, 3, NULL, NULL, 0, 'DNF'),

-- Trka 5 (F Slalom - Sezona 2)
(5, 21, '01:45:00', 1, 100, 'KLASIFIKOVAN'),
(5, 22, '01:45:30', 2, 80, 'KLASIFIKOVAN'),
(5, 26, '01:46:12', 3, 60, 'KLASIFIKOVAN'),
(5, 36, '01:46:40', 4, 50, 'KLASIFIKOVAN'),
(5, 37, '01:47:00', 5, 45, 'KLASIFIKOVAN'),
(5, 38, NULL, NULL, 0, 'DNF'),
(5, 39, NULL, NULL, 0, 'DSQ'),

-- Trka 6 (F Veleslalom - Sezona 2)
(6, 21, '02:05:10', 1, 100, 'KLASIFIKOVAN'),
(6, 28, '02:05:55', 2, 80, 'KLASIFIKOVAN'),
(6, 31, '02:06:20', 3, 60, 'KLASIFIKOVAN'),
(6, 24, '02:06:50', 4, 50, 'KLASIFIKOVAN'),
(6, 32, NULL, NULL, 0, 'DNF'),
(6, 23, NULL, NULL, 0, 'DNF'),

-- Trka 7 (F Slalom - Sezona 3)
(7, 22, '01:48:10', 1, 100, 'KLASIFIKOVAN'),
(7, 21, '01:48:25', 2, 80, 'KLASIFIKOVAN'),
(7, 36, '01:49:00', 3, 60, 'KLASIFIKOVAN'),
(7, 37, '01:49:50', 4, 50, 'KLASIFIKOVAN'),
(7, 40, '01:50:10', 5, 45, 'KLASIFIKOVAN'),
(7, 26, NULL, NULL, 0, 'DNF'),

-- Trka 8 (F Super G - Sezona 3)
(8, 23, '01:15:20', 1, 100, 'KLASIFIKOVAN'),
(8, 25, '01:15:45', 2, 80, 'KLASIFIKOVAN'),
(8, 24, '01:16:05', 3, 60, 'KLASIFIKOVAN'),
(8, 29, '01:16:40', 4, 50, 'KLASIFIKOVAN'),
(8, 33, NULL, NULL, 0, 'DNF'),
(8, 34, NULL, NULL, 0, 'DSQ'),

-- Trka 9 (M Veleslalom - Sezona 3)
(9, 1, '02:08:15', 1, 100, 'KLASIFIKOVAN'),
(9, 4, '02:08:45', 2, 80, 'KLASIFIKOVAN'),
(9, 16, '02:09:10', 3, 60, 'KLASIFIKOVAN'),
(9, 10, '02:09:55', 4, 50, 'KLASIFIKOVAN'),
(9, 6, '02:10:20', 5, 45, 'KLASIFIKOVAN'),
(9, 5, NULL, NULL, 0, 'DNF'),
(9, 3, NULL, NULL, 0, 'DNF');

SET FOREIGN_KEY_CHECKS=1;
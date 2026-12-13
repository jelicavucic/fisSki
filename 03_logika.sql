-- ============================================================
--  TRIGGER
-- ============================================================
DROP TRIGGER IF EXISTS trg_rezultat_dnf;
DELIMITER //
CREATE TRIGGER trg_rezultat_dnf
BEFORE INSERT ON REZULTAT_TRKE
FOR EACH ROW
BEGIN
    IF NEW.status != 'KLASIFIKOVAN' THEN
        SET NEW.bodovi = 0;
        SET NEW.plasman = NULL;
        SET NEW.ukupnoVrijeme = NULL;
    END IF;
END;
//
DELIMITER ;

-- ============================================================
--  PROCEDURE
-- ============================================================

-- 1. Poredak po sezoni 
DROP PROCEDURE IF EXISTS poredak_po_sezoni;
DELIMITER //
CREATE PROCEDURE poredak_po_sezoni(IN p_idSezona INT, IN p_pol VARCHAR(10))
BEGIN
    SELECT
        ROW_NUMBER() OVER (ORDER BY SUM(rt.bodovi) DESC) AS redni_broj,
        s.fisCode, s.ime, s.prezime, n.naziv AS nacija,
        SUM(rt.bodovi) AS ukupno_bodova, COUNT(rt.TRKA_idTrka) AS broj_trka
    FROM REZULTAT_TRKE rt
    JOIN SKIJAS s ON rt.SKIJAS_fisCode = s.fisCode
    JOIN NACIJA n ON s.NACIJA_idNacija = n.idNacija
    JOIN TRKA t   ON rt.TRKA_idTrka = t.idTrka
    JOIN TAKMICENJE tak ON t.TAKMICENJE_idTakmicenje = tak.idTakmicenje
    WHERE tak.SEZONA_idSezona = p_idSezona
      AND (p_pol = 'Svi' OR t.pol = p_pol)
      AND rt.status = 'KLASIFIKOVAN'
    GROUP BY s.fisCode, s.ime, s.prezime, n.naziv
    ORDER BY ukupno_bodova DESC;
END;
//
DELIMITER ;

-- 2. Poredak nacija 
DROP PROCEDURE IF EXISTS poredak_nacija_po_sezoni;
DELIMITER //
CREATE PROCEDURE poredak_nacija_po_sezoni(IN p_idSezona INT)
BEGIN
    SELECT
        ROW_NUMBER() OVER (ORDER BY SUM(rt.bodovi) DESC) AS redni_broj,
        n.idNacija, n.kod, n.naziv AS nacija,
        SUM(rt.bodovi) AS ukupno_bodova, COUNT(DISTINCT s.fisCode) AS broj_skijasa
    FROM REZULTAT_TRKE rt
    JOIN SKIJAS s ON rt.SKIJAS_fisCode = s.fisCode
    JOIN NACIJA n ON s.NACIJA_idNacija = n.idNacija
    JOIN TRKA t   ON rt.TRKA_idTrka = t.idTrka
    JOIN TAKMICENJE tak ON t.TAKMICENJE_idTakmicenje = tak.idTakmicenje
    WHERE tak.SEZONA_idSezona = p_idSezona
      AND rt.status = 'KLASIFIKOVAN'
    GROUP BY n.idNacija, n.kod, n.naziv
    ORDER BY ukupno_bodova DESC;
END;
//
DELIMITER ;

-- 3. Poredak po disciplini 
DROP PROCEDURE IF EXISTS poredak_po_disciplini;
DELIMITER //
CREATE PROCEDURE poredak_po_disciplini(IN p_idDisciplina INT, IN p_idSezona INT, IN p_pol VARCHAR(10))
BEGIN
    SELECT
        ROW_NUMBER() OVER (ORDER BY SUM(rt.bodovi) DESC) AS redni_broj,
        s.fisCode, s.ime, s.prezime, n.naziv AS nacija,
        SUM(rt.bodovi) AS ukupno_bodova
    FROM REZULTAT_TRKE rt
    JOIN SKIJAS s ON rt.SKIJAS_fisCode = s.fisCode
    JOIN NACIJA n ON s.NACIJA_idNacija = n.idNacija
    JOIN TRKA t   ON rt.TRKA_idTrka = t.idTrka
    JOIN TAKMICENJE tak ON t.TAKMICENJE_idTakmicenje = tak.idTakmicenje
    WHERE t.DISCIPLINA_idDisciplina = p_idDisciplina
      AND tak.SEZONA_idSezona = p_idSezona
      AND (p_pol = 'Svi' OR t.pol = p_pol)
      AND rt.status = 'KLASIFIKOVAN'
    GROUP BY s.fisCode, s.ime, s.prezime, n.naziv
    ORDER BY ukupno_bodova DESC;
END;
//
DELIMITER ;

CREATE OR REPLACE VIEW pogled_rezultati_skijasa AS
SELECT 
    rt.TRKA_idTrka, 
    rt.ukupnoVrijeme, 
    rt.plasman, 
    rt.bodovi, 
    rt.status, 
    s.fisCode, 
    s.ime, 
    s.prezime, 
    s.pol, 
    s.aktivan, 
    n.idNacija, 
    n.kod, 
    n.naziv AS nazivNacije 
FROM REZULTAT_TRKE rt
JOIN SKIJAS s ON rt.SKIJAS_fisCode = s.fisCode
JOIN NACIJA n ON s.NACIJA_idNacija = n.idNacija;

USE `mydb`;
-- ======================================================================
-- 1. POGLED ZA SKIJAŠE 
-- ======================================================================
CREATE OR REPLACE VIEW `pogled_svi_skijasi` AS
SELECT 
    s.fisCode, 
    s.ime, 
    s.prezime, 
    s.datumRodjenja, 
    s.pol, 
    s.aktivan,
    n.idNacija, 
    n.kod, 
    n.naziv AS nazivNacije
FROM `SKIJAS` s
INNER JOIN `NACIJA` n ON s.NACIJA_idNacija = n.idNacija;


USE `mydb`;


-- ======================================================================
-- 2. POGLED ZA TRKE 
-- ======================================================================


USE `mydb`;


CREATE OR REPLACE VIEW `pogled_detalji_trka` AS
SELECT 
    t.idTrka, 
    t.datumTrke, 
    t.pol, 
    t.format_trke, 
    t.status,
    
    -- Takmicenje
    tak.idTakmicenje, 
    tak.naziv AS nazivTak,
    tak.datumPocetka, 
    tak.datumZavrsetka, 
    
    -- Disciplina
    d.idDisciplina, 
    d.naziv AS nazivDisc, 
    d.oznaka, 
    
    -- Staza
    st.idStaza, 
    st.naziv AS nazivStaze,
    st.pocetnaVisina, 
    st.zavrsnaVisina, 
    st.visinskaRazlika,
    st.duzina,        
    
    -- Sezona
    sez.idSezona, 
    sez.naziv AS nazivSezone,
    sez.godina,
    sez.datumPocetka AS datumPocetkaSezone,
    sez.datumZavrsetka AS datumZavrsetkaSezone,
    
    -- Mjesto
    m.idMjesto, 
    m.naziv AS nazivMjesta,
    m.drzava
FROM `TRKA` t
INNER JOIN `TAKMICENJE` tak ON t.TAKMICENJE_idTakmicenje = tak.idTakmicenje
INNER JOIN `DISCIPLINA` d ON t.DISCIPLINA_idDisciplina = d.idDisciplina
INNER JOIN `STAZA` st ON t.STAZA_idStaza = st.idStaza
INNER JOIN `MJESTO` m ON st.MJESTO_idMjesto = m.idMjesto
INNER JOIN `SEZONA` sez ON tak.SEZONA_idSezona = sez.idSezona;
SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

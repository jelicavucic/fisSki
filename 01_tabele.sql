-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
DROP SCHEMA IF EXISTS `mydb` ;

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `mydb` DEFAULT CHARACTER SET utf8 ;
USE `mydb` ;

-- -----------------------------------------------------
-- Table `mydb`.`NACIJA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`NACIJA` (
  `idNacija` INT NOT NULL AUTO_INCREMENT,
  `kod` CHAR(3) NOT NULL,
  `naziv` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`idNacija`),
  UNIQUE INDEX `kod_UNIQUE` (`kod` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`SKIJAS`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`SKIJAS` (
  `fisCode` INT NOT NULL,
  `ime` VARCHAR(45) NOT NULL,
  `prezime` VARCHAR(45) NOT NULL,
  `datumRodjenja` DATE NOT NULL,
  `pol` ENUM('M', 'F') NOT NULL,
  `aktivan` TINYINT NOT NULL,
  `NACIJA_idNacija` INT NOT NULL,
  PRIMARY KEY (`fisCode`),
  UNIQUE INDEX `fisCode_UNIQUE` (`fisCode` ASC) VISIBLE,
  INDEX `fk_SKIJAS_NACIJA1_idx` (`NACIJA_idNacija` ASC) VISIBLE,
  CONSTRAINT `fk_SKIJAS_NACIJA1`
    FOREIGN KEY (`NACIJA_idNacija`)
    REFERENCES `mydb`.`NACIJA` (`idNacija`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`SEZONA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`SEZONA` (
  `idSezona` INT NOT NULL AUTO_INCREMENT,
  `datumPocetka` DATE NULL,
  `datumZavrsetka` DATE NULL,
  `godina` INT NULL,
  `naziv` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`idSezona`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`DISCIPLINA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`DISCIPLINA` (
  `idDisciplina` INT NOT NULL AUTO_INCREMENT,
  `naziv` VARCHAR(45) NOT NULL,
  `oznaka` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`idDisciplina`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`MJESTO`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`MJESTO` (
  `idMjesto` INT NOT NULL AUTO_INCREMENT,
  `naziv` VARCHAR(45) NOT NULL,
  `drzava` VARCHAR(45) NULL,
  PRIMARY KEY (`idMjesto`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`STAZA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`STAZA` (
  `idStaza` INT NOT NULL AUTO_INCREMENT,
  `naziv` VARCHAR(45) NOT NULL,
  `pocetnaVisina` INT NOT NULL,
  `zavrsnaVisina` INT NOT NULL,
  `visinskaRazlika` INT NOT NULL,
  `duzina` DOUBLE NOT NULL,
  `MJESTO_idMjesto` INT NOT NULL,
  PRIMARY KEY (`idStaza`),
  INDEX `fk_STAZA_MJESTO1_idx` (`MJESTO_idMjesto` ASC) VISIBLE,
  CONSTRAINT `fk_STAZA_MJESTO1`
    FOREIGN KEY (`MJESTO_idMjesto`)
    REFERENCES `mydb`.`MJESTO` (`idMjesto`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`TAKMICENJE`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`TAKMICENJE` (
  `idTakmicenje` INT NOT NULL AUTO_INCREMENT,
  `naziv` VARCHAR(45) NOT NULL,
  `datumPocetka` DATE NOT NULL,
  `datumZavrsetka` DATE NOT NULL,
  `SEZONA_idSezona` INT NOT NULL,
  `MJESTO_idMjesto` INT NOT NULL,
  PRIMARY KEY (`idTakmicenje`),
  INDEX `fk_TAKMICENJE_SEZONA_idx` (`SEZONA_idSezona` ASC) VISIBLE,
  INDEX `fk_TAKMICENJE_MJESTO1_idx` (`MJESTO_idMjesto` ASC) VISIBLE,
  CONSTRAINT `fk_TAKMICENJE_SEZONA`
    FOREIGN KEY (`SEZONA_idSezona`)
    REFERENCES `mydb`.`SEZONA` (`idSezona`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_TAKMICENJE_MJESTO1`
    FOREIGN KEY (`MJESTO_idMjesto`)
    REFERENCES `mydb`.`MJESTO` (`idMjesto`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`TRKA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`TRKA` (
  `idTrka` INT NOT NULL auto_increment,
  `datumTrke` DATE NOT NULL,
  `pol` ENUM('M', 'F') NOT NULL,
  `format_trke` ENUM('TIM', 'POJEDINACNO') NOT NULL,
  `status` ENUM('PLANIRANA', 'U_TOKU', 'ZAVRSENA', 'OTKAZANA', 'ODLOZENA') NOT NULL,
  `TAKMICENJE_idTakmicenje` INT NOT NULL,
  `DISCIPLINA_idDisciplina` INT NOT NULL,
  `STAZA_idStaza` INT NOT NULL,
  PRIMARY KEY (`idTrka`),
  INDEX `fk_TRKA_TAKMICENJE1_idx` (`TAKMICENJE_idTakmicenje` ASC) VISIBLE,
  INDEX `fk_TRKA_DISCIPLINA1_idx` (`DISCIPLINA_idDisciplina` ASC) VISIBLE,
  INDEX `fk_TRKA_STAZA1_idx` (`STAZA_idStaza` ASC) VISIBLE,
  CONSTRAINT `fk_TRKA_TAKMICENJE1`
    FOREIGN KEY (`TAKMICENJE_idTakmicenje`)
    REFERENCES `mydb`.`TAKMICENJE` (`idTakmicenje`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_TRKA_DISCIPLINA1`
    FOREIGN KEY (`DISCIPLINA_idDisciplina`)
    REFERENCES `mydb`.`DISCIPLINA` (`idDisciplina`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_TRKA_STAZA1`
    FOREIGN KEY (`STAZA_idStaza`)
    REFERENCES `mydb`.`STAZA` (`idStaza`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`VOZNJA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`VOZNJA` (
  `brojVoznje` INT NOT NULL,
  `vrijemePocetka` TIME NOT NULL,
  `brojZavrsenih` INT NOT NULL,
  `TRKA_idTrka` INT NOT NULL,
  PRIMARY KEY (`TRKA_idTrka`, `brojVoznje`),
  CONSTRAINT `fk_VOZNJA_TRKA1`
    FOREIGN KEY (`TRKA_idTrka`)
    REFERENCES `mydb`.`TRKA` (`idTrka`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`REZULTAT_VOZNJE`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`REZULTAT_VOZNJE` (
  `vrijemeUkupno` TIME,
  `status` ENUM('ZAVRSIO', 'DNF', 'DSQ') NOT NULL,
  `SKIJAS_fisCode` INT NOT NULL,
  `VOZNJA_TRKA_idTrka` INT NOT NULL,
  `VOZNJA_brojVoznje` INT NOT NULL,
  PRIMARY KEY (`VOZNJA_TRKA_idTrka`, `VOZNJA_brojVoznje`, `SKIJAS_fisCode`),
  INDEX `fk_REZULTAT_VOZNJE_SKIJAS1_idx` (`SKIJAS_fisCode` ASC) VISIBLE,
  INDEX `fk_REZULTAT_VOZNJE_VOZNJA1_idx` (`VOZNJA_TRKA_idTrka` ASC, `VOZNJA_brojVoznje` ASC) VISIBLE,
  CONSTRAINT `fk_REZULTAT_VOZNJE_SKIJAS1`
    FOREIGN KEY (`SKIJAS_fisCode`)
    REFERENCES `mydb`.`SKIJAS` (`fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_REZULTAT_VOZNJE_VOZNJA1`
    FOREIGN KEY (`VOZNJA_TRKA_idTrka` , `VOZNJA_brojVoznje`)
    REFERENCES `mydb`.`VOZNJA` (`TRKA_idTrka` , `brojVoznje`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`PRIJAVA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`PRIJAVA` (
  `status` ENUM('PRIJAVLJEN', 'DNS') NOT NULL,
  `TRKA_idTrka` INT NOT NULL,
  `SKIJAS_fisCode` INT NOT NULL,
  PRIMARY KEY (`TRKA_idTrka`, `SKIJAS_fisCode`),
  INDEX `fk_PRIJAVA_TRKA1_idx` (`TRKA_idTrka` ASC) VISIBLE,
  INDEX `fk_PRIJAVA_SKIJAS1_idx` (`SKIJAS_fisCode` ASC) VISIBLE,
  CONSTRAINT `fk_PRIJAVA_TRKA1`
    FOREIGN KEY (`TRKA_idTrka`)
    REFERENCES `mydb`.`TRKA` (`idTrka`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_PRIJAVA_SKIJAS1`
    FOREIGN KEY (`SKIJAS_fisCode`)
    REFERENCES `mydb`.`SKIJAS` (`fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`STARTNA_LISTA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`STARTNA_LISTA` (
  `startniBroj` INT NOT NULL,
  `TRKA_idTrka` INT NOT NULL,
  `SKIJAS_fisCode` INT NOT NULL,
  PRIMARY KEY (`TRKA_idTrka`, `SKIJAS_fisCode`),
  INDEX `fk_STARTNA_LISTA_SKIJAS1_idx` (`SKIJAS_fisCode` ASC) VISIBLE,
  CONSTRAINT `fk_STARTNA_LISTA_TRKA1`
    FOREIGN KEY (`TRKA_idTrka`)
    REFERENCES `mydb`.`TRKA` (`idTrka`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_STARTNA_LISTA_SKIJAS1`
    FOREIGN KEY (`SKIJAS_fisCode`)
    REFERENCES `mydb`.`SKIJAS` (`fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`PROLAZNO_VRIJEME`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`PROLAZNO_VRIJEME` (
  `brojProlaza` INT NOT NULL,
  `vrijeme`TIME NOT NULL,
  `REZULTAT_VOZNJE_VOZNJA_TRKA_idTrka` INT NOT NULL,
  `REZULTAT_VOZNJE_VOZNJA_brojVoznje` INT NOT NULL,
  `REZULTAT_VOZNJE_SKIJAS_fisCode` INT NOT NULL,
  PRIMARY KEY (`REZULTAT_VOZNJE_VOZNJA_TRKA_idTrka`, `REZULTAT_VOZNJE_VOZNJA_brojVoznje`, `REZULTAT_VOZNJE_SKIJAS_fisCode`),
  CONSTRAINT `fk_PROLAZNO_VRIJEME_REZULTAT_VOZNJE1`
    FOREIGN KEY (`REZULTAT_VOZNJE_VOZNJA_TRKA_idTrka` , `REZULTAT_VOZNJE_VOZNJA_brojVoznje` , `REZULTAT_VOZNJE_SKIJAS_fisCode`)
    REFERENCES `mydb`.`REZULTAT_VOZNJE` (`VOZNJA_TRKA_idTrka` , `VOZNJA_brojVoznje` , `SKIJAS_fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`REZULTAT_TRKE`
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Table `mydb`.`REZULTAT_TRKE`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`REZULTAT_TRKE` (
  `ukupnoVrijeme` TIME NULL,
  `plasman` INT NULL,
  `bodovi` INT NOT NULL DEFAULT 0,
  `status` ENUM('KLASIFIKOVAN', 'DNF', 'DSQ', 'DNS') NOT NULL DEFAULT 'KLASIFIKOVAN',
  `TRKA_idTrka` INT NOT NULL,
  `SKIJAS_fisCode` INT NOT NULL,
  PRIMARY KEY (`TRKA_idTrka`, `SKIJAS_fisCode`),
  INDEX `fk_REZULTAT_TRKE_SKIJAS1_idx` (`SKIJAS_fisCode` ASC) VISIBLE,
  CONSTRAINT `fk_REZULTAT_TRKE_TRKA1`
    FOREIGN KEY (`TRKA_idTrka`)
    REFERENCES `mydb`.`TRKA` (`idTrka`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_REZULTAT_TRKE_SKIJAS1`
    FOREIGN KEY (`SKIJAS_fisCode`)
    REFERENCES `mydb`.`SKIJAS` (`fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_REZULTAT_TRKE_STARTNA_LISTA1`
    FOREIGN KEY (`TRKA_idTrka` , `SKIJAS_fisCode`)
    REFERENCES `mydb`.`STARTNA_LISTA` (`TRKA_idTrka` , `SKIJAS_fisCode`)
    ON DELETE CASCADE
    ON UPDATE NO ACTION)
ENGINE = InnoDB;



-- -----------------------------------------------------
-- Table `mydb`.`TIM`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`TIM` (
  `idTim` INT NOT NULL AUTO_INCREMENT,
  `NACIJA_idNacija` INT NOT NULL,
  PRIMARY KEY (`idTim`),
  INDEX `fk_TIM_NACIJA1_idx` (`NACIJA_idNacija` ASC) VISIBLE,
  CONSTRAINT `fk_TIM_NACIJA1`
    FOREIGN KEY (`NACIJA_idNacija`)
    REFERENCES `mydb`.`NACIJA` (`idNacija`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`PRIJAVA_TIMA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`PRIJAVA_TIMA` (
  `status` ENUM('PRIJAVLJEN', 'DNS') NOT NULL,
  `TIM_idTim` INT NOT NULL,
  `TRKA_idTrka` INT NOT NULL,
  INDEX `fk_PRIJAVA_TIMA_TIM1_idx` (`TIM_idTim` ASC) VISIBLE,
  PRIMARY KEY (`TIM_idTim`, `TRKA_idTrka`),
  INDEX `fk_PRIJAVA_TIMA_TRKA1_idx` (`TRKA_idTrka` ASC) VISIBLE,
  CONSTRAINT `fk_PRIJAVA_TIMA_TIM1`
    FOREIGN KEY (`TIM_idTim`)
    REFERENCES `mydb`.`TIM` (`idTim`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_PRIJAVA_TIMA_TRKA1`
    FOREIGN KEY (`TRKA_idTrka`)
    REFERENCES `mydb`.`TRKA` (`idTrka`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`SASTAV_TIMA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`SASTAV_TIMA` (
  `SKIJAS_fisCode` INT NOT NULL,
  `PRIJAVA_TIMA_TIM_idTim` INT NOT NULL,
  PRIMARY KEY (`SKIJAS_fisCode`, `PRIJAVA_TIMA_TIM_idTim`),
  INDEX `fk_SASTAV_TIMA_SKIJAS1_idx` (`SKIJAS_fisCode` ASC) VISIBLE,
  INDEX `fk_SASTAV_TIMA_PRIJAVA_TIMA1_idx` (`PRIJAVA_TIMA_TIM_idTim` ASC) VISIBLE,
  CONSTRAINT `fk_SASTAV_TIMA_SKIJAS1`
    FOREIGN KEY (`SKIJAS_fisCode`)
    REFERENCES `mydb`.`SKIJAS` (`fisCode`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_SASTAV_TIMA_PRIJAVA_TIMA1`
    FOREIGN KEY (`PRIJAVA_TIMA_TIM_idTim`)
    REFERENCES `mydb`.`PRIJAVA_TIMA` (`TIM_idTim`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mydb`.`REZULTAT_TIMA`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mydb`.`REZULTAT_TIMA` (
  `ukupnoVrijeme` DECIMAL(10,3) NOT NULL,
  `plasman` INT NULL,
  `bodovi` INT NULL,
  `status` ENUM('DSQ', 'KLASIFIKOVAN') NULL,
  `PRIJAVA_TIMA_TIM_idTim` INT NOT NULL,
  PRIMARY KEY (`PRIJAVA_TIMA_TIM_idTim`),
  CONSTRAINT `fk_REZULTAT_TIMA_PRIJAVA_TIMA1`
    FOREIGN KEY (`PRIJAVA_TIMA_TIM_idTim`)
    REFERENCES `mydb`.`PRIJAVA_TIMA` (`TIM_idTim`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;



USE `mydb` ;
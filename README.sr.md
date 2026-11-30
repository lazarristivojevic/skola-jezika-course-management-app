# Škola stranih jezika – aplikacija za upravljanje kursevima

[English](README.md) | [Srpski](README.sr.md)

## O projektu

Java desktop aplikacija razvijena u okviru predmeta Baze podataka 2 na studijama informacionih tehnologija na Univerzitetu u Novom Sadu. Projekat je usmeren na upravljanje polaznicima i upisom na kurseve stranih jezika uz korišćenje relacione baze i JPA.

## Funkcionalnosti

- Dodavanje i brisanje polaznika.
- Upis polaznika na kurs uz proveru duplog upisa.
- Pregled polaznika odabranog kursa.
- Mapiranje entiteta i njihovih veza pomoću JPA.
- Korišćenje JPQL upita i transakcija za rad sa bazom.

## Tehnologije

Java 21, Swing, JPA 2.2, Hibernate, Oracle Database, Eclipse.

## Struktura projekta

| Paket | Namena |
| --- | --- |
| model | JPA entiteti kurseva, polaznika, predavača, nivoa, upisa i provera znanja |
| crud | Operacije nad bazom i upiti |
| gui | Swing prozori i dijalozi |
| utils | Konfiguracija EntityManager-a |
| main | Konzolni primer prikaza polaznika kursa |

## Pokretanje

1. Klonirati repozitorijum.
2. Uvesti postojeći Java projekat u Eclipse uz JDK 21.
3. Podesiti Hibernate/JPA 2.2 biblioteke i Oracle JDBC drajver u Build Path-u.
4. Pripremiti Oracle bazu sa tabelama i podacima koje zahtevaju JPA entiteti. Originalni projekat koristio je fakultetsku bazu; skripta za samostalno kreiranje baze nije uključena.
5. U Eclipse Run Configuration (kartica Environment) postaviti promenljive DB_URL, DB_USER i DB_PASSWORD sa sopstvenim pristupnim podacima. Primer URL-a: `jdbc:oracle:thin:@localhost:1521/FREEPDB1`.
6. Pokrenuti klasu `gui.GlavniProzor` kao Java aplikaciju.

Grafički interfejs je na srpskom jeziku. Za povezivanje je potrebna odgovarajuća Oracle šema.

## Prikaz aplikacije

Originalni snimci ekrana nastali su dok je fakultetska baza bila dostupna. Imena drugih polaznika su prekrivena.

### Glavni meni

![Glavni meni](images/main-window.png)

### Unos polaznika

![Unos polaznika](images/add-student.png)

### Brisanje polaznika

![Brisanje polaznika](images/delete-student.png)

### Upis na kurs

![Upis na kurs](images/enrolment.png)

### Izbor kursa

![Izbor kursa](images/course-selection.png)

### Polaznici kursa

![Polaznici kursa](images/course-students.png)

## Autor

Lazar Ristivojević – student informacionih tehnologija

[LinkedIn](https://www.linkedin.com/in/lazar-ristivojevic-968675338/)

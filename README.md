# [ Ranking Gier Komputerowych ]

Projekt zaliczeniowy - Programowanie aplikacji internetowych MVC
Autor : [ Jakub Kozłowski ] , nr albumu [ 164785 ]

## Temat

Aplikacja która będzie rozwijana w moim projekcie to Ranking Gier Komputerowych. Użytkownicy będą mogli rejestrować się, logować oraz oceniać gry komputerowe według skali 1-5 gwiazdek w kilku kategoriach.

## Struktura repozytorium
- czesc1-servlet-jsp - aplikacja Servlet + JSP + JSTL (Tomcat 10.1)
- czesc2-spring-boot - aplikacja Spring Boot + Thymeleaf
- docs - dokumentacja projektu

## Uruchomienie części I
## Uruchomienie aplikacji

1. **Wymagania:** JDK 21, Maven 3.9+, Apache Tomcat 10.1
2. Przejdź do katalogu projektu:
   ```bash
   cd czesc1-servlet-jsp/RankingGry
   ```
3. Zbuduj aplikację:
   ```bash
   mvn clean package
   ```
4. Skopiuj plik `target/RankingGry.war` do katalogu `[tomcat]/webapps` i uruchom serwer Tomcat.
5. Otwórz w przeglądarce: `http://localhost:8080/RankingGry/games`

# Boty Mod (Fabric, Minecraft 1.20.1)

Dodaje komende `/boty <ilosc>`, ktora tworzy podana liczbe fikcyjnych graczy
(botow) w miejscu gracza wywolujacego komende. Boty stoja w miejscu - nie maja
AI, nie chodza, nie walcza. Wymagane uprawnienia: poziom 2 (OP).

## Jak zbudowac

1. Zainstaluj **JDK 17** oraz posiadaj dostep do internetu (potrzebny do
   pobrania bibliotek Minecraft/Fabric/Yarn przy pierwszym buildzie).
2. Otworz folder projektu w **IntelliJ IDEA** (polecane: wtyczka
   "Minecraft Development"), poczekaj az Gradle zaimportuje projekt.
3. Z terminala w folderze projektu uruchom:
   - Linux/macOS: `./gradlew build`
   - Windows: `gradlew.bat build`
4. Gotowy plik `.jar` znajdziesz w `build/libs/boty-mod-1.0.0.jar`.
5. Wrzuc ten plik do folderu `mods` na serwerze Fabric (serwer musi miec
   zainstalowany **Fabric Loader** oraz **Fabric API** w tej samej wersji
   co w `gradle.properties`).

## Wazne uwagi

- **To jest punkt startowy, nie gotowy, przetestowany produkt.** Tworzenie
  fikcyjnych graczy ("fake players") w Fabric wymaga recznego podlaczenia
  `ServerPlayerEntity` do serwera bez prawdziwego polaczenia sieciowego -
  Fabric, w odroznieniu od Forge, nie ma do tego gotowej, oficjalnej klasy
  w publicznym API. Klasy `FakePlayerFactory` i `FakeClientConnection`
  implementuja ten mechanizm, ale dokladne sygnatury metod/konstruktorow
  Minecrafta potrafia sie zmieniac nawet miedzy drobnymi wersjami (1.20.1
  vs 1.20.4 itd.), wiec **bardzo mozliwe, ze po pierwszym imporcie w IDE
  zobaczysz czerwone podkreslenia** - wtedy trzeba dopasowac wywolanie do
  sygnatury, ktora podpowie IDE (Ctrl+klik na klase, zeby zobaczyc
  zdekompilowane zrodlo dla Twojej wersji).
- Jesli wolisz gotowe, przetestowane rozwiazanie zamiast pisania wlasnego -
  rozwaz skorzystanie z istniejacego, popularnego moda **Carpet Mod**
  (open-source, dostepny na GitHubie), ktory ma polecenie `/player <nazwa>
  spawn` robiace dokladnie to samo i jest utrzymywany przez spolecznosc.
  Mozesz tez zerknac na jego kod jako referencje, jesli cos w powyzszej
  implementacji nie zadziala.
- `/boty 1000` przy jednym wywolaniu to i tak bardzo duzo encji na raz -
  licz sie ze spadkiem TPS serwera przy duzych liczbach. Limit 1000 na
  jedno wywolanie komendy mozna zmienic w `BotyMod.java` (stala
  `MAX_PER_CALL`), nie ma twardego limitu laczniej stworzonych botow.
- Mod dziala tylko po stronie serwera (`"environment": "server"` w
  `fabric.mod.json`) - gracze laczacy sie z serwerem nie musza go miec
  zainstalowanego u siebie.

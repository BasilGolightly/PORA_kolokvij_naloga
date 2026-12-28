# Predstavitev KsPrefs

<img src='pictures/ksprefs_logo.png' width='50' alt='KsPrefs Logo'/>

Zaradi potrebe po shranjevanju nastavitev hitro naletimo na `SharedPreferences` na Androidu. 
Ta je zelo uporaben za shranjevanje manjših količin podatkov v obliki ključ-vrednost (*key-value*), vendar ima tudi nekatere pomanjkljivosti.

Povezava do KsPrefs repozitorija: [GitHub – cioccarellia/ksprefs](https://github.com/cioccarellia/ksprefs) 

Knjižnica **KsPrefs (Kotlin Shared Preferences)** odpravi nekatere od teh pomanjkljivosti in olajša delo s `SharedPreferences`. Poleg enostavnejšega API-ja ponuja tudi različne možnosti šifriranja shranjenih podatkov.

## Način delovanja

<img src='pictures/shema_delovanja.png' width='500' alt='Shema delovanja'/>

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs).*

## Prednosti

- **Enostavnejši API:** Namesto neposrednega dela z `SharedPreferences.Editor` lahko uporabljamo preprosti funkciji `push()` za shranjevanje in `pull()` za pridobivanje podatkov.
- **Šifriranje podatkov:** Podpira različne načine šifriranja, med drugim AES in integracijo z Android Keystore.
- **Podpora različnim podatkovnim tipom:** Omogoča shranjevanje različnih tipov podatkov, vključno z lastnimi objekti in enumeracijami.
- **Prilagodljivost:** Ob inicializaciji lahko nastavimo način šifriranja, strategijo shranjevanja, samodejno shranjevanje in druge parametre.
- **Samodejno shranjevanje:** Po privzetih nastavitvah se spremembe samodejno shranijo v trajno shrambo.
- **PrefsCenter:** Omogoča organizacijo dostopa do nastavitev v ločene razrede, kar izboljša preglednost in vzdrževanje kode.
- **Dynamic Delegates:** Omogoča uporabo dinamičnih lastnosti, katerih vrednosti so neposredno povezane s shranjenimi nastavitvami.

## Slabosti

- **Odvisnost od SharedPreferences:** Knjižnica še vedno temelji na Android `SharedPreferences`, zato podeduje nekatere njegove omejitve.
- **Zastarel pristop shranjevanja:** Google za novejše aplikacije priporoča uporabo Jetpack DataStore, ki ponuja modernejši pristop k shranjevanju nastavitev.
- **Dodatna odvisnost:** Projekt mora vključevati zunanjo knjižnico, kar poveča kompleksnost odvisnosti.
- **Vpliv šifriranja na zmogljivost:** Šifriranje in dešifriranje zahtevata dodatno procesorsko delo, zato je dostop do podatkov lahko počasnejši.
- **Ni primerna za velike količine podatkov:** SharedPreferences je namenjen predvsem manjšim količinam nastavitev in ne nadomešča podatkovnih baz.
- **Potrebna je pravilna konfiguracija:** Privzeti način shranjevanja je `PlainText`, kar pomeni, da podatki niso šifrirani. Šifriranje je treba ustrezno konfigurirati.
- **Omejeno vzdrževanje:** Projekt že nekaj časa ni prejel nove izdaje, kar lahko predstavlja težavo pri prihodnjih različicah Androida.
- **NEDELUJOČE združevanje sprememb:** V dokumentaciji je zapisano da lahko z uporabo funkcij `queue()` in `save()` združimo večje število sprememb in jih shranimo s samo eno operacijo, vendar v trenutni verziji ta funkcionalnost NE deluje.

Pomembno: Base64 je kodiranje in ne šifriranje. Prav tako vsi načini AES niso enako varni; za nove implementacije je primernejši način AES-GCM kot na primer AES-ECB.

Pomembno: Uporaba Android Keystore zagotavlja varnejše upravljanje šifrirnih ključev, vendar sama po sebi ne zagotavlja varnosti vseh podatkov v aplikaciji. Pomembna je tudi pravilna konfiguracija šifriranja in upravljanje dostopa do podatkov.

## Licenca

Knjižnica uporablja licenco **Apache License 2.0**.

Ta licenca omogoča:
- Brezplačno uporabo knjižnice.
- Uporabo v odprtokodnih in komercialnih projektih.
- Spreminjanje izvorne kode.
- Distribucijo izvirne in spremenjene različice.

Pri distribuciji je treba upoštevati licenčne pogoje, med drugim ohraniti ustrezna obvestila o avtorskih pravicah in licenci.

Več informacij: [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0).

## Število uporabnikov

Natančnega števila uporabnikov knjižnice ni mogoče določiti, saj GitHub ne prikazuje števila dejanskih uporabnikov.

Kot približen pokazatelj priljubljenosti lahko uporabimo statistiko GitHub repozitorija:

- Stars: **226**
- Forks: **18**
- Watchers: **10**

Stars predstavljajo število uporabnikov, ki so projekt označili z zvezdico, forks pa število kopij repozitorija.

Ti podatki kažejo, da gre za manjši odprtokodni projekt, ki pa ima določeno skupnost uporabnikov.

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs), datum: 28.12.2026*

## Vzdrževanje

Glavni razvijalec in vzdrževalec knjižnice je Andrea Cioccarelli (`cioccarellia`).

Projekt je napisan v programskem jeziku Kotlin in je javno dostopen na GitHubu.

- Število glavnih vzdrževalcev: 1
- Zadnja izdana različica: 2.4.1
- Datum zadnje izdaje: 28. 2. 2024
- Zadnji zabeleženi push v repozitorij: 28. 2. 2024.

Projekt ima odprto kodo in javno dostopno dokumentacijo, vendar je njegova aktivnost v zadnjih letih omejena. To je treba upoštevati pri uporabi v večjih ali dolgoročnih projektih.

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs), datum: 28.12.2026*

## Časovna in prostorska zahtevnost

Časovna in prostorska zahtevnost knjižnice sta odvisni predvsem od količine shranjenih podatkov, njihove velikosti in izbranega načina šifriranja.

**Časovna zahtevnost:**
- Branje podatkov: dostop do vrednosti v pomnilniški predstavitvi je praviloma zelo hiter.
- Shranjevanje podatkov: poleg obdelave vrednosti vključuje tudi zapis v datoteko XML.
- Šifriranje in dešifriranje: časovna zahtevnost je odvisna od velikosti podatkov in uporabljenega algoritma.
- Predvidena uporaba `queue()` in `save()` omogoča združevanje več sprememb, vendar pri testiranju v uporabljeni različici pričakovano delovanje ni bilo doseženo.

Pri obdelavi podatkov velikosti n je samo šifriranje z običajnimi simetričnimi algoritmi, kot je AES, linearno glede na velikost podatkov O(n). 
Celotne časovne zahtevnosti posameznih operacij pa ni mogoče natančno določiti brez meritev.

**Prostorska zahtevnost:**
- Podatki se hranijo v pomnilniku in v trajni XML datoteki.
- Poraba pomnilnika je odvisna od količine in velikosti shranjenih podatkov.
- Šifriranje lahko zaradi dodatnih metapodatkov in kodiranja nekoliko poveča velikost shranjenih vrednosti.
- Pri uporabi `queue()` se do shranjevanja spremembe zadržujejo tudi v pomnilniku.

Knjižnica je namenjena predvsem shranjevanju manjših količin podatkov, kot so nastavitve in uporabniške preference, zato ni primerna kot nadomestilo za podatkovno bazo.

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs).*

# Scenariji uporabe (5–10)

1. **Shranjevanje uporabniških nastavitev:** Shranjevanje teme aplikacije, jezika, velikosti pisave in drugih nastavitev.
2. **Shranjevanje uporabniških podatkov:** Shranjevanje uporabniškega imena, elektronskega naslova in drugih podatkov.
3. **Shranjevanje avtentikacijskih podatkov:** shranjevanje občutljivih podatkov, pri čemer lahko uporabimo ustrezno šifriranje in Android Keystore.
4. **Shranjevanje nastavitev obvestil:** Shranjevanje uporabnikovih nastavitev glede prejemanja obvestil.
5. **Shranjevanje števcev:** Beleženje števila zagonov aplikacije ali števila izvedenih operacij.
6. **Shranjevanje uporabniških preferenc:** Beleženje priljubljenih kategorij, filtrov in drugih uporabniških izbir.
7. **Shranjevanje stanja aplikacije:** Shranjevanje podatkov, ki omogočajo nadaljevanje uporabe aplikacije po ponovnem zagonu.
8. **Shranjevanje konfiguracije:** Shranjevanje nastavitev povezave s strežnikom in drugih konfiguracijskih podatkov.
9. **Shranjevanje manjših podatkovnih objektov:** Shranjevanje objektov, ki jih aplikacija potrebuje za svoje delovanje.

Natančne vrste izjem so odvisne od implementacije posameznih operacij in jih je treba preveriti oziroma demonstrirati v aplikaciji.

# Demo aplikacija

## Navodila za uporabo

1. Prenos projekta in odprtje v Android Studiu
2. Sinhronizacija z Gradle
3. Zagon aplikacije na Android emulatorju oz. telefonu
4. Izberemo eno od možnosti šifriranja nastavitev - klik na eno izmed:
    - Brez šifriranja (plain text),
    - S šifriranjem (uporaba Android Keystore),
    - Z uporabo čakalne vrste (NEDELUJOČE - pomankljiva implementacija*),
    - Base64 (kodiranje nastavitev z Base64)
5. V oknu vpišemo podatke (username, password, app_name) in kliknemo na "Shrani". Potem se vpisane nastavitve shranijo na lokacijo `/data/data/[package.name]/shared_prefs/ksp_[encryption_format].xml` in takoj naložijo v posamične text field-e. V prej omenjeni datoteki si lahko ogledamo kako se shranijo nastavitve (bodisi v berljivi obliki, bodisi v šifrirani). 
6. Po končanem delu lahko kliknemo "Nazaj" in "Izhod", če želimo zapreti aplikacijo

## Primeri delovanja

### 1. Osnovni meni

| Osnovni zgled |
| :----------: |
| <img src='pictures/demo_menu.png' width='200' alt='Demo aplikacija (glavni meni)'/> 

### 2. Brež šifriranja (Plain text)

| Osnovni zgled |  Primer delovanja | Primer v datoteki |
| :----------: | :----------: | :----------: |
| <img src='pictures/demo_standard.png' width='200' alt='Plain text'/> | <img src='pictures/demo_standard_2.png' width='200' alt='Plain text (shranjevanje)'/> | <img src='pictures/demo_standard_file.png' height='200' alt='Plain text - primer v datoteki'> |

### 3. S šifriranjem (Android Keystore) 

| Osnovni zgled |  Primer delovanja | Primer v datoteki |
| :----------: | :----------: | :----------: |
| <img src='pictures/demo_crypto.png' width='200' alt='Crypto'/> | <img src='pictures/demo_crypto_2.png' width='200' alt='Crypto (shranjevanje)'/> | <img src='pictures/demo_crypto_file.png' height='200' alt='Crypto - primer v datoteki'> |


### 4. Z uporabo čakalno vrste (`queue()`) - NEDELUJOČE

| Osnovni zgled |  Primer delovanja | Primer delovanja 2 | Primer v datoteki |
| :----------: | :----------: | :----------: | :----------: | 
| <img src='pictures/demo_queue.png' width='200' alt='Queue'/> | <img src='pictures/demo_queue_2.png' width='200' alt='Queue (uvrščanje)'/> | <img src='pictures/demo_queue_3.png' width='200' alt='Queue (Shranjevanje)'/> | <img src='pictures/demo_queue_file.png' height='200' alt='Queue - primer v datoteki'> |

### 5. Z uporabo Base 64 kodiranja

| Osnovni zgled |  Primer delovanja | Primer v datoteki |
| :----------: | :----------: | :----------: |
| <img src='pictures/demo_base64.png' width='200' alt='Base64'/> | <img src='pictures/demo_base64_2.png' width='200' alt='Base64 (shranjevanje)'/> | <img src='pictures/demo_base64_file.png' height='200' alt='Base64 - primer v datoteki'> |


## Primeri izjem

Pri uporabi knjižnice lahko pride do različnih napak, predvsem zaradi nepravilne konfiguracije, dostopa do podatkov ali (de)šifriranja.

Primeri:
- **Manjkajoč ključ:** Pri uporabi `pull()` brez privzete vrednosti lahko pride do situacije, ko zahtevani ključ ne obstaja.
- **Neujemanje podatkovnih tipov:** Pri branju podatka z napačnim pričakovanim podatkovnim tipom lahko pride do napake pri pretvorbi.
- **Napaka pri dešifriranju:** Do nje lahko pride, če uporabimo napačen ključ ali če so shranjeni podatki poškodovani.
- **Neveljaven ključ preference:** Če je nastavljena omejitev `keyRegex`, lahko ključ, ki ne ustreza izrazu, povzroči napako.
- **Napaka pri shranjevanju:** Pri zapisu podatkov lahko pride do težav z dostopom do datoteke ali shrambo.
- **Nepopolna implementacija `queue()`:** Pri testiranju funkcionalnosti `queue()` in `save()` spremembe niso bile zapisane v XML-datoteko, kot sem pričakoval na podlagi dokumentacije. Funkcionalnost zato v demo aplikaciji ni bila uspešno demonstrirana.

# Uporaba v lastnem projektu

KsPrefs uporabljam pri aplikaciji FlatOut za shranjevanje nastavitev:
- Tema oz. svetlobni način aplikacije (svetla / temna),
- Jezik,
- Pošiljanje obvestil,
- ... 

| Svetla tema :sun_with_face: | Temna tema :last_quarter_moon: |
| :-------------------------: | :----------------------------: |
| <img src='pictures/settings_light.png' width='200' alt='FlatOut Nastavitve (svetla tema)'/> | <img src='pictures/settings_dark.png' width='200' alt='FlatOut Nastavitve (temna tema)'/> |

| Slovenščina :slovenia: | Angleščina :uk: | 
| :--------------------: | :-------------: |
| <img src='pictures/settings_slo.png' width='200' alt='FlatOut Nastavitve - slovenščina'/> | <img src='pictures/settings_eng.png' width='200' alt='FlatOut Nastavitve - angleščina'/> | 


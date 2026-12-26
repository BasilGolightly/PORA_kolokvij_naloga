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
- **Združevanje sprememb:** S funkcijo `queue()` lahko pripravimo več sprememb in jih nato z enim klicem `save()` shranimo.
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

Pomembno: Base64 je kodiranje in ne šifriranje. Prav tako vsi načini AES niso enako varni; za nove implementacije je primernejši način AES-GCM kot na primer AES-ECB.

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

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs).*

## Vzdrževanje

Glavni razvijalec in vzdrževalec knjižnice je Andrea Cioccarelli (`cioccarellia`).

Projekt je napisan v programskem jeziku Kotlin in je javno dostopen na GitHubu.

- Število glavnih vzdrževalcev: 1
- Zadnja izdana različica: 2.4.1
- Datum zadnje izdaje: 28. 2. 2024
- Zadnji zabeleženi push v repozitorij: 28. 2. 2024.

Projekt ima odprto kodo in javno dostopno dokumentacijo, vendar je njegova aktivnost v zadnjih letih omejena. To je treba upoštevati pri uporabi v večjih ali dolgoročnih projektih.

*vir: [KsPrefs GitHub](https://github.com/cioccarellia/ksprefs).*

## Časovna in prostorska zahtevnost

Časovna in prostorska zahtevnost knjižnice sta odvisni predvsem od količine shranjenih podatkov, njihove velikosti in izbranega načina šifriranja.

**Časovna zahtevnost:**
- Branje podatkov: dostop do vrednosti v pomnilniški predstavitvi je praviloma zelo hiter.
- Shranjevanje podatkov: poleg obdelave vrednosti vključuje tudi zapis v datoteko XML.
- Šifriranje in dešifriranje: časovna zahtevnost je odvisna od velikosti podatkov in uporabljenega algoritma.
- Uporaba `queue()` in `save()`: omogoča združevanje več sprememb in zmanjšanje števila zapisov v datoteko.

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
3. **Shranjevanje avtentikacijskih podatkov:** Varno shranjevanje občutljivih podatkov, pri čemer uporabimo ustrezno šifriranje in Android Keystore.
4. **Shranjevanje nastavitev obvestil:** Shranjevanje uporabnikovih nastavitev glede prejemanja obvestil.
5. **Shranjevanje števcev:** Beleženje števila zagonov aplikacije ali števila izvedenih operacij.
6. **Shranjevanje uporabniških preferenc:** Beleženje priljubljenih kategorij, filtrov in drugih uporabniških izbir.
7. **Shranjevanje stanja aplikacije:** Shranjevanje podatkov, ki omogočajo nadaljevanje uporabe aplikacije po ponovnem zagonu.
8. **Shranjevanje konfiguracije:** Shranjevanje nastavitev povezave s strežnikom in drugih konfiguracijskih podatkov.
9. **Shranjevanje manjših podatkovnih objektov:** Shranjevanje objektov, ki jih aplikacija potrebuje za svoje delovanje.

Natančne vrste izjem so odvisne od implementacije posameznih operacij in jih je treba preveriti oziroma demonstrirati v aplikaciji.

# Demo aplikacija

*Ta razdelek bo dopolnjen po implementaciji demonstracijske aplikacije.*

## Primeri izjem

Pri uporabi knjižnice lahko pride do različnih napak, predvsem zaradi nepravilne konfiguracije, dostopa do podatkov ali (de)šifriranja.

Primeri:
- **Manjkajoč ključ:** Pri uporabi `pull()` brez privzete vrednosti lahko pride do situacije, ko zahtevani ključ ne obstaja.
- **Neujemanje podatkovnih tipov:** Pri branju podatka z napačnim pričakovanim podatkovnim tipom lahko pride do napake pri pretvorbi.
- **Napaka pri dešifriranju:** Do nje lahko pride, če uporabimo napačen ključ ali če so shranjeni podatki poškodovani.
- **Neveljaven ključ preference:** Če je nastavljena omejitev `keyRegex`, lahko ključ, ki ne ustreza izrazu, povzroči napako.
- **Napaka pri shranjevanju:** Pri zapisu podatkov lahko pride do težav z dostopom do datoteke ali shrambo.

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


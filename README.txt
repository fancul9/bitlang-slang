========================================================================
BitLang - implementacia doménovo specifickeho jazyka v prostredi SLANG
Predmet: Semantika programovacich jazykov (SPJ)
========================================================================

1. STRUCNY OPIS RIESENIA
------------------------
BitLang je deterministicky imperativny jazyk (DSL) pracujuci s jedinym
8-bitovym registrom bez znamienka (Byte = {0, 1, ..., 255}) s pociatocnou
hodnotou 0.

Kompletna formalna specifikacia jazyka sa nachadza v subore BitLang.txt
a obsahuje vsetky pozadovane casti:
  - Abstraktna syntax (domains):
      * IntLit = Pos[NUM] + Neg[NUM]
        (podporuje aj zaporne cisla, aby neplatne operandy ako "shl -1"
        odhalil priamo typovy system SLANG)
      * Stmt = Load, And, Or, Xor, Not, Shl, Shr, Rol, Ror,
               SetBit, ResetBit, ToggleBit, Skip, Seq[Stmt, Stmt]
      * Program = Prog[Stmt]
  - Printer (printer):
      * prevod AST spat na konkretnu textovu reprezentaciu programu
  - Konkretna syntax / Parser (parser antlr4):
      * pravidla pre vsetky instrukcie jazyka
      * sekvencia instrukcii je pravoasociativna podla principu head/tail:
        <assoc=right> s1=dStmt ';' s2=dStmt  =>  S1; S2; S3 = S1; (S2; S3)
  - Typova kontrola (judgment / inference):
      * byteVal  : 0 <= n <= 255 pre load, and, or, xor
      * bitIndex : 0 <= i <= 7   pre setbit, resetbit, togglebit
      * nonNeg   : n >= 0        pre shl, shr, rol, ror
      * neplatne operandy sa neorezavaju a vyvolaju vynimku BitLang.TypeError
  - Denotacna semantika (function B[[Stmt]] : Integer -> Integer):
      * transformacia stavu registra podla zadanych matematickych funkcii
      * sekvencia: B[[S1; S2]](x) = B[[S2]](B[[S1]](x))
      * program zacina v stave x = 0: B[[Prog[s]]] = B[[s]](0)
  - Prirodzena operacna semantika / big-step (transition <Stmt, Integer> -> Integer):
      * prechodove pravidla pre vsetky instrukcie a sekvenciu head/tail:
        <S1, x> -> x1, <S2, x1> -> y  =>  <S1; S2, x> -> y
      * vysledky denotacnej a operacnej semantiky su vzdy zhodne

Hlavny program Main.java nacita program zo suboru (argument prikazoveho
riadka) alebo zo standardneho vstupu, vytlaci ho pomocou printera, spusti
typovu kontrolu, vyhodnoti ho oboma semantikami, overi ich zhodu a priamo
vo funkcii main zobrazi vysledok vo formatoch DEC, BIN (8 cifier) a HEX
(2 cifry s prefixom 0x).

Subor BitLangTest.java obsahuje 101 automatickych testov (vsetky instrukcie,
hranicne hodnoty 0 a 255, posuny a rotacie o 0/1/7/8/>8, bity 0 a 7,
struktura head/tail, neplatne operandy, zhoda semantik a semanticke
ekvivalencie not;not === skip, xor n;xor n === skip, rol n;ror n === skip
overene pre vsetkych 256 stavov registra).


2. STRUKTURA ADRESARA Slang
---------------------------
  BitLang.txt       - kompletna SLANG specifikacia jazyka BitLang
  Main.java         - spustenie interpretera a formatovanie DEC/BIN/HEX
  BitLangTest.java  - automatizovana testovacia sada (101 testov)
  README.txt        - tato dokumentacia
  make.bat / make.sh - skripty pre generovanie (SLANG + ANTLR4) a kompilaciu
  run.bat  / run.sh  - skripty pre spustenie interpretera
  test.bat / test.sh - skripty pre spustenie testovacej sady
  tests/*.bl        - ukazkove testovacie programy (korektne aj nekorektne)
  lib/SLANG.jar     - kniznica SLANG 1.0.3
  lib/antlr4.jar    - kniznica ANTLR 4.13.0
  lang/bitlang/     - vygenerovane Java a ANTLR4 subory


3. POZIADAVKY A SPUSTENIE
-------------------------
Poziadavka: Java Development Kit (JDK) 21 alebo novsi.

Windows (PowerShell):
  .\make.bat
  .\run.bat tests\01_spec_example.bl
  "load 129; rol 1" | .\run.bat
  .\test.bat

Windows (CMD):
  make.bat
  run.bat tests\01_spec_example.bl
  test.bat

Linux / macOS:
  chmod +x make.sh run.sh test.sh
  ./make.sh
  ./run.sh tests/01_spec_example.bl
  echo "load 129; rol 1" | ./run.sh
  ./test.sh


4. PRIKLADY VYSTUPU
-------------------
Priklad 1 (tests/01_spec_example.bl: "load 13; shl 2; xor 7; not"):
  Program: load 13; shl 2; xor 7; not
  DEC: 204
  BIN: 11001100
  HEX: 0xCC

Priklad 2 (tests/02_shift_example.bl: "load 200; shl 2"):
  Program: load 200; shl 2
  DEC: 32
  BIN: 00100000
  HEX: 0x20

Priklad 3 (tests/03_rotate_example.bl: "load 129; rol 1"):
  Program: load 129; rol 1
  DEC: 3
  BIN: 00000011
  HEX: 0x03

Priklad 4 (tests/04_format_173.bl: "load 173"):
  Program: load 173
  DEC: 173
  BIN: 10101101
  HEX: 0xAD

Priklad 5 (nekorektny operand - tests/06_invalid_load.bl: "load 256"):
  Program: load 256
  TypeError: byte operand 256 is out of range [0, 255]

Priklad 6 (nekorektny operand - tests/07_invalid_shl.bl: "shl -1"):
  Program: shl -1
  TypeError: shift/rotation operand -1 must be >= 0

Priklad 7 (spustenie testov - .\test.bat):
  ...
  =========================================
  SUMMARY: 101 passed, 0 failed.
  =========================================

import java.io.File;
import lang.bitlang.*;

/**
 * Hlavny vstupny bod interpretera jazyka BitLang vygenerovaneho v SLANG.
 *
 * Pouzitie:
 *   java -cp ".;lib/*" Main <subor_s_programom>
 *   java -cp ".;lib/*" Main                      (nacita program zo stdin)
 */
public class Main
{
  public static void main(String[] args)
  {
    try
    {
      // 1. Parsovanie zdrojoveho programu (zo suboru alebo zo standardneho vstupu)
      Program program;
      if (args.length > 0)
      {
        program = BitLang_parser.parseProgram(new File(args[0]));
      }
      else
      {
        program = BitLang_parser.parseProgram();
      }

      // 2. Vypis abstraktneho syntaktickeho stromu pomocou printera
      System.out.println("Program: " + program);

      // 3. Staticka typova kontrola (overenie obmedzeni operandov)
      Program_program.operation(program).apply();

      // 4. Vyhodnotenie denotacnou semantikou: B[[P]]
      int denotResult = Program_B.operation(program).apply();

      // 5. Vyhodnotenie prirodzenou operacnou semantikou (big-step): <P> -> y
      int opResult = Program_.operation(program).apply();

      // 6. Kontrola zhody oboch semantik
      if (denotResult != opResult)
      {
        throw new IllegalStateException(
            "Nezhoda semantik: denotacna=" + denotResult +
            ", operacna=" + opResult);
      }

      // 7. Formatovanie vysledku priamo vo funkcii main (DEC, BIN 8 cifier, HEX 2 cifry)
      String bin = String.format("%8s", Integer.toBinaryString(denotResult)).replace(' ', '0');
      String hex = String.format("0x%02X", denotResult);

      System.out.println("DEC: " + denotResult);
      System.out.println("BIN: " + bin);
      System.out.println("HEX: " + hex);
    }
    catch (BitLang.TypeError e)
    {
      System.err.println(e.getMessage());
      System.exit(1);
    }
    catch (Exception e)
    {
      System.err.println("Error: " + e.getMessage());
      System.exit(1);
    }
  }
}

import lang.bitlang.*;

/**
 * Comprehensive automated test suite for BitLang.
 *
 * Verifies:
 *  - Every BitLang instruction
 *  - Boundary register values (0 and 255)
 *  - Logical shifts by 0, 1, 7, 8, and > 8 positions
 *  - Cyclic rotations by 0, 1, 7, 8, and > 8 positions
 *  - Bit operations on bit 0 (LSB) and bit 7 (MSB)
 *  - Multi-instruction programs and head/tail AST associativity
 *  - Printer round-trip correctness
 *  - Invalid operands rejected by the SLANG type system
 *  - Agreement between denotational and operational semantics
 *  - Semantic equivalences across all 256 possible initial register states:
 *      not; not        === skip
 *      xor n; xor n    === skip
 *      rol n; ror n    === skip
 */
public class BitLangTest
{
  private static int passed = 0;
  private static int failed = 0;

  private static void assertValid(String name, String source, int expected)
  {
    try
    {
      Program prog = BitLang_parser.parseProgram(source);
      Program_program.operation(prog).apply();

      int denot = Program_B.operation(prog).apply();
      int oper  = Program_.operation(prog).apply();

      if (denot != oper)
      {
        fail(name, "Semantic mismatch: denot=" + denot + ", oper=" + oper);
        return;
      }
      if (denot < 0 || denot > 255)
      {
        fail(name, "Result out of 8-bit Byte range: " + denot);
        return;
      }
      if (denot != expected)
      {
        fail(name, "Expected " + expected + ", got " + denot + " (program: " + prog + ")");
        return;
      }

      // Verify printer -> parser round-trip produces the exact same AST
      String printed = prog.toString();
      Program reparsed = BitLang_parser.parseProgram(printed);
      if (!prog.equals(reparsed))
      {
        fail(name, "Round-trip mismatch: original=" + prog + ", reparsed=" + reparsed);
        return;
      }

      pass(name + " => " + denot);
    }
    catch (Exception e)
    {
      fail(name, "Unexpected exception: " + e.getMessage());
    }
  }

  private static void assertTypeError(String name, String source)
  {
    try
    {
      Program prog = BitLang_parser.parseProgram(source);
      Program_program.operation(prog).apply();
      fail(name, "Expected TypeError for '" + source + "', but type checking succeeded");
    }
    catch (BitLang.TypeError e)
    {
      pass(name + " => rejected (" + e.getMessage() + ")");
    }
    catch (Exception e)
    {
      fail(name, "Expected BitLang.TypeError, got " + e.getClass().getSimpleName() + ": " + e.getMessage());
    }
  }

  private static void assertHeadTailStructure()
  {
    String name = "Head/tail right-associative AST structure";
    Program prog = BitLang_parser.parseProgram("load 13; shl 2; xor 7; not");
    Program expected = new Program.Prog(
        new Stmt.Seq(
            new Stmt.Load(new IntLit.Pos("13")),
            new Stmt.Seq(
                new Stmt.Shl(new IntLit.Pos("2")),
                new Stmt.Seq(
                    new Stmt.Xor(new IntLit.Pos("7")),
                    new Stmt.Not()))));
    if (prog.equals(expected))
    {
      pass(name + " => Seq(Load(13), Seq(Shl(2), Seq(Xor(7), Not)))");
    }
    else
    {
      fail(name, "Expected right-associative Seq tree, got: " + prog);
    }
  }

  private static void assertEquivalentAllStates(String name, String progA, String progB)
  {
    try
    {
      Program pA = BitLang_parser.parseProgram(progA);
      Program pB = BitLang_parser.parseProgram(progB);
      Program_program.operation(pA).apply();
      Program_program.operation(pB).apply();

      Stmt sA = ((Program.Prog) pA)._1();
      Stmt sB = ((Program.Prog) pB)._1();

      var denotA = Stmt_B.operation(sA);
      var denotB = Stmt_B.operation(sB);
      var operA  = Stmt_.operation(sA);
      var operB  = Stmt_.operation(sB);

      for (int x = 0; x <= 255; x++)
      {
        int dA = denotA.apply(x);
        int dB = denotB.apply(x);
        int oA = operA.apply(x);
        int oB = operB.apply(x);

        if (dA != dB || oA != oB || dA != oA)
        {
          fail(name, "Equivalence failed for initial x=" + x +
              ": dA=" + dA + ", dB=" + dB + ", oA=" + oA + ", oB=" + oB);
          return;
        }
      }
      pass(name + " (verified for all 256 states)");
    }
    catch (Exception e)
    {
      fail(name, "Unexpected exception: " + e.getMessage());
    }
  }

  private static void pass(String msg)
  {
    passed++;
    System.out.println("[PASS] " + msg);
  }

  private static void fail(String name, String reason)
  {
    failed++;
    System.out.println("[FAIL] " + name + ": " + reason);
  }

  public static void main(String[] args)
  {
    System.out.println("=== 1. Basic & Single-Instruction Tests ===");
    assertValid("Initial register with skip",       "skip",          0);
    assertValid("Load 0",                           "load 0",        0);
    assertValid("Load 173 (0xAD)",                  "load 173",      173);
    assertValid("Load 255",                         "load 255",      255);
    assertValid("Not on initial 0 -> 255",          "not",           255);
    assertValid("Load 255 then not -> 0",           "load 255; not", 0);
    assertValid("AND operation",                    "load 240; and 170", 160);
    assertValid("OR operation",                     "load 240; or 15",   255);
    assertValid("XOR operation",                    "load 170; xor 255", 85);

    System.out.println("\n=== 2. Boundary Register Values (0 and 255) ===");
    assertValid("Boundary 0 AND 255",               "load 0; and 255",   0);
    assertValid("Boundary 0 OR 0",                  "load 0; or 0",      0);
    assertValid("Boundary 255 AND 0",               "load 255; and 0",   0);
    assertValid("Boundary 255 OR 255",              "load 255; or 255",  255);
    assertValid("Boundary 255 XOR 255",             "load 255; xor 255", 0);
    assertValid("Boundary 0 XOR 255",               "load 0; xor 255",   255);

    System.out.println("\n=== 3. Logical Shifts (0, 1, 2, 7, 8, >8) ===");
    assertValid("SHL 0 (unchanged)",                "load 173; shl 0",   173);
    assertValid("SHL 1",                            "load 1; shl 1",     2);
    assertValid("SHL 2 (spec example: 200 << 2)",   "load 200; shl 2",   32);
    assertValid("SHL 7 (LSB to MSB)",               "load 1; shl 7",     128);
    assertValid("SHL 8 (all bits out -> 0)",        "load 255; shl 8",   0);
    assertValid("SHL 9 (>8 -> 0)",                  "load 255; shl 9",   0);
    assertValid("SHL 32 (Java << 32 edge case)",    "load 255; shl 32",  0);
    assertValid("SHL huge operand",                 "load 255; shl 999999999999", 0);

    assertValid("SHR 0 (unchanged)",                "load 173; shr 0",   173);
    assertValid("SHR 1",                            "load 128; shr 1",   64);
    assertValid("SHR 7 (MSB to LSB)",               "load 255; shr 7",   1);
    assertValid("SHR 8 (all bits out -> 0)",        "load 255; shr 8",   0);
    assertValid("SHR 12 (>8 -> 0)",                 "load 255; shr 12",  0);
    assertValid("SHR 32 (Java >>> 32 edge case)",   "load 255; shr 32",  0);

    System.out.println("\n=== 4. Cyclic Rotations (0, 1, 7, 8, >8) ===");
    assertValid("ROL 0 (unchanged)",                "load 129; rol 0",   129);
    assertValid("ROL 1 (spec example: 129 rol 1)",  "load 129; rol 1",   3);
    assertValid("ROL 7 (same as ror 1)",            "load 3; rol 7",     129);
    assertValid("ROL 8 (full cycle -> unchanged)",  "load 129; rol 8",   129);
    assertValid("ROL 9 (9 mod 8 = 1)",              "load 129; rol 9",   3);
    assertValid("ROL 100 (100 mod 8 = 4)",          "load 240; rol 100", 15);

    assertValid("ROR 0 (unchanged)",                "load 129; ror 0",   129);
    assertValid("ROR 1 (inverse of 129 rol 1)",     "load 3; ror 1",     129);
    assertValid("ROR 7 (same as rol 1)",            "load 129; ror 7",   3);
    assertValid("ROR 8 (full cycle -> unchanged)",  "load 129; ror 8",   129);
    assertValid("ROR 9 (9 mod 8 = 1)",              "load 3; ror 9",     129);
    assertValid("ROR 100 (100 mod 8 = 4)",          "load 15; ror 100",  240);

    System.out.println("\n=== 5. Bit Operations (bits 0 and 7) ===");
    assertValid("setbit 0 on 0 -> 1",               "setbit 0",                     1);
    assertValid("setbit 7 on 0 -> 128",             "setbit 7",                     128);
    assertValid("setbit 0 and 7 -> 129",            "setbit 0; setbit 7",           129);
    assertValid("resetbit 0 on 255 -> 254",         "load 255; resetbit 0",         254);
    assertValid("resetbit 7 on 255 -> 127",         "load 255; resetbit 7",         127);
    assertValid("resetbit 0 on 0 -> 0",             "load 0; resetbit 0",           0);
    assertValid("togglebit 0 on 0 -> 1",            "togglebit 0",                  1);
    assertValid("togglebit 7 on 0 -> 128",          "togglebit 7",                  128);
    assertValid("togglebit 0 on 255 -> 254",        "load 255; togglebit 0",        254);
    assertValid("togglebit 7 on 255 -> 127",        "load 255; togglebit 7",        127);
    assertValid("togglebit 3 twice -> unchanged",   "load 42; togglebit 3; togglebit 3", 42);

    System.out.println("\n=== 6. Multi-Instruction Programs & Head/Tail AST ===");
    assertHeadTailStructure();
    assertValid("Spec example (load 13; shl 2; xor 7; not)",
                "load 13;\nshl 2;\nxor 7;\nnot", 204);
    assertValid("Complex pipeline -> 173 (0xAD)",
                "load 82; not; skip; rol 8; ror 8", 173);
    assertValid("Order sensitivity (shl then or vs or then shl)",
                "load 1; shl 1; or 1", 3);
    assertValid("Order sensitivity reversed",
                "load 1; or 1; shl 1", 2);
    assertValid("All instructions combined",
                "load 170; and 240; or 15; xor 85; not; shl 1; shr 1; rol 3; ror 3; setbit 7; resetbit 0; togglebit 4; skip",
                148);

    System.out.println("\n=== 7. Invalid Operands (Type Checking) ===");
    assertTypeError("load 256 (spec example)",      "load 256");
    assertTypeError("and 300 (spec example)",       "and 300");
    assertTypeError("setbit 8 (spec example)",      "setbit 8");
    assertTypeError("resetbit 10 (spec example)",   "resetbit 10");
    assertTypeError("shl -1 (spec example)",        "shl -1");
    assertTypeError("or 256",                       "or 256");
    assertTypeError("xor 999",                      "xor 999");
    assertTypeError("load -1",                      "load -1");
    assertTypeError("togglebit 8",                  "togglebit 8");
    assertTypeError("togglebit -1",                 "togglebit -1");
    assertTypeError("shr -1",                       "shr -1");
    assertTypeError("rol -2",                       "rol -2");
    assertTypeError("ror -10",                      "ror -10");
    assertTypeError("Invalid operand inside sequence", "load 10; setbit 8; not");
    assertTypeError("Huge byte operand",            "load 999999999999");

    System.out.println("\n=== 8. Semantic Equivalences (Exhaustive over Byte = 0..255) ===");
    assertEquivalentAllStates("not; not === skip", "not; not", "skip");

    // Exhaustively test xor n; xor n === skip for ALL n in 0..255 and ALL x in 0..255
    boolean allXorOk = true;
    for (int n = 0; n <= 255; n++)
    {
      Program pXor = BitLang_parser.parseProgram("xor " + n + "; xor " + n);
      Program_program.operation(pXor).apply();
      Stmt sXor = ((Program.Prog) pXor)._1();
      var dXor = Stmt_B.operation(sXor);
      var oXor = Stmt_.operation(sXor);
      for (int x = 0; x <= 255; x++)
      {
        if (dXor.apply(x) != x || oXor.apply(x) != x)
        {
          fail("xor n; xor n === skip", "Failed at n=" + n + ", x=" + x);
          allXorOk = false;
          break;
        }
      }
      if (!allXorOk) break;
    }
    if (allXorOk)
    {
      pass("xor n; xor n === skip (verified for all 256 x 256 = 65,536 pairs)");
    }

    int[] rotAmounts = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 15, 16, 100 };
    for (int n : rotAmounts)
    {
      assertEquivalentAllStates("rol " + n + "; ror " + n + " === skip",
          "rol " + n + "; ror " + n, "skip");
      assertEquivalentAllStates("ror " + n + "; rol " + n + " === skip",
          "ror " + n + "; rol " + n, "skip");
    }

    System.out.println("\n=========================================");
    System.out.println("SUMMARY: " + passed + " passed, " + failed + " failed.");
    System.out.println("=========================================");
    if (failed > 0) System.exit(1);
  }
}

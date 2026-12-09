
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
import java.io.*;
import java.nio.charset.*;
import java.util.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
public final class BitLang_parser
{
  private static class ErrorListener extends BaseErrorListener
  {
    private int errors = 0;
    public void syntaxError(Recognizer<?,?> recognizer,
      Object offendingSymbol, int line, int charPositionInLine,
      String msg, RecognitionException e)
    {
      errors++;
    }
  }
  public static IntLit parseIntLit()
  {
     return parseIntLit(new BufferedReader(new InputStreamReader(System.in)));
  }
  public static IntLit parseIntLit(File file) throws FileNotFoundException
  {
     return parseIntLit(new FileReader(file));
  }
  public static IntLit parseIntLit(String text)
  {
     return parseIntLit(new StringReader(text));
  }
  public static IntLit parseIntLit(Reader reader)
  {
    try
    {
      var input = CharStreams.fromReader(reader);
      var lexer = new BitLangLexer(input);
      var tokens = new CommonTokenStream(lexer);
      var parser = new BitLangParser(tokens);
      var listener = new ErrorListener();
      parser.addErrorListener(listener);
      var result = parser.dIntLit()._result;
    if (listener.errors > 0)
    {
      // System.out.println(listener.errors + " syntax errors.");
      throw new RuntimeException(listener.errors + " syntax errors");
    }
    return result;
    }
    catch(Exception e)
    {
      // var writer = new StringWriter();
      // e.printStackTrace(new PrintWriter(writer));
      // System.out.println("parser error (" + writer.toString() +")");
      throw new RuntimeException("parser error (" + e.getMessage() +")");
    }
  }
  public static Stmt parseStmt()
  {
     return parseStmt(new BufferedReader(new InputStreamReader(System.in)));
  }
  public static Stmt parseStmt(File file) throws FileNotFoundException
  {
     return parseStmt(new FileReader(file));
  }
  public static Stmt parseStmt(String text)
  {
     return parseStmt(new StringReader(text));
  }
  public static Stmt parseStmt(Reader reader)
  {
    try
    {
      var input = CharStreams.fromReader(reader);
      var lexer = new BitLangLexer(input);
      var tokens = new CommonTokenStream(lexer);
      var parser = new BitLangParser(tokens);
      var listener = new ErrorListener();
      parser.addErrorListener(listener);
      var result = parser.dStmt()._result;
    if (listener.errors > 0)
    {
      // System.out.println(listener.errors + " syntax errors.");
      throw new RuntimeException(listener.errors + " syntax errors");
    }
    return result;
    }
    catch(Exception e)
    {
      // var writer = new StringWriter();
      // e.printStackTrace(new PrintWriter(writer));
      // System.out.println("parser error (" + writer.toString() +")");
      throw new RuntimeException("parser error (" + e.getMessage() +")");
    }
  }
  public static Program parseProgram()
  {
     return parseProgram(new BufferedReader(new InputStreamReader(System.in)));
  }
  public static Program parseProgram(File file) throws FileNotFoundException
  {
     return parseProgram(new FileReader(file));
  }
  public static Program parseProgram(String text)
  {
     return parseProgram(new StringReader(text));
  }
  public static Program parseProgram(Reader reader)
  {
    try
    {
      var input = CharStreams.fromReader(reader);
      var lexer = new BitLangLexer(input);
      var tokens = new CommonTokenStream(lexer);
      var parser = new BitLangParser(tokens);
      var listener = new ErrorListener();
      parser.addErrorListener(listener);
      var result = parser.dProgram()._result;
    if (listener.errors > 0)
    {
      // System.out.println(listener.errors + " syntax errors.");
      throw new RuntimeException(listener.errors + " syntax errors");
    }
    return result;
    }
    catch(Exception e)
    {
      // var writer = new StringWriter();
      // e.printStackTrace(new PrintWriter(writer));
      // System.out.println("parser error (" + writer.toString() +")");
      throw new RuntimeException("parser error (" + e.getMessage() +")");
    }
  }
}

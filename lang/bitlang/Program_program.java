
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class Program_program
{
  public static interface _Operation
  {
    public void apply();
  }
  public static interface _BeforeEffect
  {
    public void apply();
  }
  public static interface _AfterEffect
  {
    public void apply();
  }
  public static _Operation operation(Program _phrase)
  {
    switch (_phrase)
    {
      case Program.Prog(var s) ->
      {
        var _1 = Stmt_stmt.operation(s);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
    }
  }
}

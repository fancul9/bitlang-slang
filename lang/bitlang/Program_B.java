
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class Program_B
{
  public static interface _Operation
  {
    public Integer apply();
  }
  public static interface _BeforeEffect
  {
    public void apply();
  }
  public static interface _AfterEffect
  {
    public void apply(Integer _1);
  }
  public static _Operation operation(Program _phrase)
  {
    switch (_phrase)
    {
      case Program.Prog(var s) ->
      {
        var _1 = Stmt_B.operation(s);
        return (_Operation)() -> 
        {
          Integer y;
          Integer x0 =  0 ;
          y = _1.apply(x0);
          return y;
        };
      }
    }
  }
}


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class IntLit_N
{
  public static interface _Operation
  {
    public BigInteger apply();
  }
  public static interface _BeforeEffect
  {
    public void apply();
  }
  public static interface _AfterEffect
  {
    public void apply(BigInteger _1);
  }
  public static _Operation operation(IntLit _phrase)
  {
    switch (_phrase)
    {
      case IntLit.Pos(var n) ->
      {
        return (_Operation)() -> 
        {
          BigInteger v;
          v =  new BigInteger(n) ;
          return v;
        };
      }
      case IntLit.Neg(var n) ->
      {
        return (_Operation)() -> 
        {
          BigInteger v;
          v =  new BigInteger(n).negate() ;
          return v;
        };
      }
    }
  }
}

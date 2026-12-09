
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class IntLit_bitIndex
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
  public static _Operation operation(IntLit _phrase)
  {
    switch (_phrase)
    {
      case IntLit.Pos(var n) ->
      {
        return (_Operation)() -> 
        {
           checkBitIndex(new BigInteger(n)); 
        };
      }
      case IntLit.Neg(var n) ->
      {
        return (_Operation)() -> 
        {
           checkBitIndex(new BigInteger(n).negate()); 
        };
      }
    }
  }
}


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public sealed interface IntLit permits
IntLit.Pos, IntLit.Neg
{
  public record Pos(String _1) implements IntLit
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = n; 
      return _result;
    }
  }
  public record Neg(String _1) implements IntLit
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "-" + n; 
      return _result;
    }
  }
}


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public sealed interface Program permits
Program.Prog
{
  public record Prog(Stmt _1) implements Program
  {
    public String toString()
    {
      var s = _1;
      String _result;
       _result = s.toString(); 
      return _result;
    }
  }
}

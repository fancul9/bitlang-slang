
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public sealed interface Stmt permits
Stmt.Load, Stmt.And, Stmt.Or, Stmt.Xor, Stmt.Not, Stmt.Shl, Stmt.Shr, Stmt.Rol, Stmt.Ror, Stmt.SetBit, Stmt.ResetBit, Stmt.ToggleBit, Stmt.Skip, Stmt.Seq
{
  public record Load(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "load " + n; 
      return _result;
    }
  }
  public record And(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "and " + n; 
      return _result;
    }
  }
  public record Or(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "or " + n; 
      return _result;
    }
  }
  public record Xor(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "xor " + n; 
      return _result;
    }
  }
  public record Not() implements Stmt
  {
    public String toString()
    {
      String _result;
       _result = "not"; 
      return _result;
    }
  }
  public record Shl(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "shl " + n; 
      return _result;
    }
  }
  public record Shr(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "shr " + n; 
      return _result;
    }
  }
  public record Rol(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "rol " + n; 
      return _result;
    }
  }
  public record Ror(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var n = _1;
      String _result;
       _result = "ror " + n; 
      return _result;
    }
  }
  public record SetBit(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var i = _1;
      String _result;
       _result = "setbit " + i; 
      return _result;
    }
  }
  public record ResetBit(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var i = _1;
      String _result;
       _result = "resetbit " + i; 
      return _result;
    }
  }
  public record ToggleBit(IntLit _1) implements Stmt
  {
    public String toString()
    {
      var i = _1;
      String _result;
       _result = "togglebit " + i; 
      return _result;
    }
  }
  public record Skip() implements Stmt
  {
    public String toString()
    {
      String _result;
       _result = "skip"; 
      return _result;
    }
  }
  public record Seq(Stmt _1, Stmt _2) implements Stmt
  {
    public String toString()
    {
      var s1 = _1;
      var s2 = _2;
      String _result;
       _result = s1 + "; " + s2; 
      return _result;
    }
  }
}

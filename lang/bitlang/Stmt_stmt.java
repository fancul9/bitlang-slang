
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class Stmt_stmt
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
  public static _Operation operation(Stmt _phrase)
  {
    switch (_phrase)
    {
      case Stmt.Load(var n) ->
      {
        var _1 = IntLit_byteVal.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.And(var n) ->
      {
        var _1 = IntLit_byteVal.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Or(var n) ->
      {
        var _1 = IntLit_byteVal.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Xor(var n) ->
      {
        var _1 = IntLit_byteVal.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Not() ->
      {
        return (_Operation)() -> 
        {
        };
      }
      case Stmt.Shl(var n) ->
      {
        var _1 = IntLit_nonNeg.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Shr(var n) ->
      {
        var _1 = IntLit_nonNeg.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Rol(var n) ->
      {
        var _1 = IntLit_nonNeg.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Ror(var n) ->
      {
        var _1 = IntLit_nonNeg.operation(n);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.SetBit(var i) ->
      {
        var _1 = IntLit_bitIndex.operation(i);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.ResetBit(var i) ->
      {
        var _1 = IntLit_bitIndex.operation(i);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.ToggleBit(var i) ->
      {
        var _1 = IntLit_bitIndex.operation(i);
        return (_Operation)() -> 
        {
          _1.apply();
        };
      }
      case Stmt.Skip() ->
      {
        return (_Operation)() -> 
        {
        };
      }
      case Stmt.Seq(var s1, var s2) ->
      {
        var _1 = Stmt_stmt.operation(s1);
        var _2 = Stmt_stmt.operation(s2);
        return (_Operation)() -> 
        {
          _1.apply();
          _2.apply();
        };
      }
    }
  }
}

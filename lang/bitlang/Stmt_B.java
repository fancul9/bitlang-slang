
      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class Stmt_B
{
  public static interface _Operation
  {
    public Integer apply(Integer _1);
  }
  public static interface _BeforeEffect
  {
    public void apply(Integer _1);
  }
  public static interface _AfterEffect
  {
    public void apply(Integer _1, Integer _2);
  }
  public static _Operation operation(Stmt _phrase)
  {
    switch (_phrase)
    {
      case Stmt.Load(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  v.intValue() ;
          return y;
        };
      }
      case Stmt.And(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  x & v.intValue() ;
          return y;
        };
      }
      case Stmt.Or(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  x | v.intValue() ;
          return y;
        };
      }
      case Stmt.Xor(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  x ^ v.intValue() ;
          return y;
        };
      }
      case Stmt.Not() ->
      {
        return (_Operation)(var x) -> 
        {
          Integer y;
          y =  255 ^ x ;
          return y;
        };
      }
      case Stmt.Shl(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  shl8(x, v) ;
          return y;
        };
      }
      case Stmt.Shr(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  shr8(x, v) ;
          return y;
        };
      }
      case Stmt.Rol(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  rol8(x, v) ;
          return y;
        };
      }
      case Stmt.Ror(var n) ->
      {
        var _1 = IntLit_N.operation(n);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger v = _1.apply();
          y =  ror8(x, v) ;
          return y;
        };
      }
      case Stmt.SetBit(var i) ->
      {
        var _1 = IntLit_N.operation(i);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger idx = _1.apply();
          y =  x | (1 << idx.intValue()) ;
          return y;
        };
      }
      case Stmt.ResetBit(var i) ->
      {
        var _1 = IntLit_N.operation(i);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger idx = _1.apply();
          y =  x & (255 ^ (1 << idx.intValue())) ;
          return y;
        };
      }
      case Stmt.ToggleBit(var i) ->
      {
        var _1 = IntLit_N.operation(i);
        return (_Operation)(var x) -> 
        {
          Integer y;
          BigInteger idx = _1.apply();
          y =  x ^ (1 << idx.intValue()) ;
          return y;
        };
      }
      case Stmt.Skip() ->
      {
        return (_Operation)(var x) -> 
        {
          Integer y;
          y = x;
          return y;
        };
      }
      case Stmt.Seq(var s1, var s2) ->
      {
        var _1 = Stmt_B.operation(s1);
        var _2 = Stmt_B.operation(s2);
        return (_Operation)(var x) -> 
        {
          Integer y;
          Integer x1 = _1.apply(x);
          y = _2.apply(x1);
          return y;
        };
      }
    }
  }
}


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
public final class BitLang
{

    public static final BigInteger ZERO  = BigInteger.ZERO;
    public static final BigInteger SEVEN = BigInteger.valueOf(7);
    public static final BigInteger EIGHT = BigInteger.valueOf(8);
    public static final BigInteger MAX_BYTE = BigInteger.valueOf(255);

    public static class TypeError extends RuntimeException
    {
      public TypeError(String msg) { super(msg); }
    }

    public static void check(boolean cond, String msg)
    {
      if (!cond) throw new TypeError(msg);
    }

    public static void checkByte(BigInteger n)
    {
      check(n.compareTo(ZERO) >= 0 && n.compareTo(MAX_BYTE) <= 0,
            "TypeError: byte operand " + n + " is out of range [0, 255]");
    }

    public static void checkBitIndex(BigInteger i)
    {
      check(i.compareTo(ZERO) >= 0 && i.compareTo(SEVEN) <= 0,
            "TypeError: bit index " + i + " is out of range [0, 7]");
    }

    public static void checkNonNeg(BigInteger n)
    {
      check(n.compareTo(ZERO) >= 0,
            "TypeError: shift/rotation operand " + n + " must be >= 0");
    }

    // Logical shift left over an 8-bit unsigned register: (x * 2^n) mod 256
    // For n >= 8, all bits are shifted out, yielding 0.
    public static int shl8(int x, BigInteger n)
    {
      if (n.compareTo(EIGHT) >= 0) return 0;
      int shift = n.intValue();
      return (x << shift) & 0xFF;
    }

    // Logical shift right over an 8-bit unsigned register: floor(x / 2^n)
    // For n >= 8, all bits are shifted out, yielding 0.
    public static int shr8(int x, BigInteger n)
    {
      if (n.compareTo(EIGHT) >= 0) return 0;
      int shift = n.intValue();
      return (x & 0xFF) >>> shift;
    }

    // Cyclic rotation left over 8 bits: k = n mod 8
    // For k = 0: x; for 1 <= k <= 7: ((x << k) | (x >>> (8 - k))) & 255
    public static int rol8(int x, BigInteger n)
    {
      int k = n.mod(EIGHT).intValue();
      if (k == 0) return x & 0xFF;
      int v = x & 0xFF;
      return ((v << k) | (v >>> (8 - k))) & 0xFF;
    }

    // Cyclic rotation right over 8 bits: k = n mod 8
    // For k = 0: x; for 1 <= k <= 7: ((x >>> k) | (x << (8 - k))) & 255
    public static int ror8(int x, BigInteger n)
    {
      int k = n.mod(EIGHT).intValue();
      if (k == 0) return x & 0xFF;
      int v = x & 0xFF;
      return ((v >>> k) | (v << (8 - k))) & 0xFF;
    }
  
}

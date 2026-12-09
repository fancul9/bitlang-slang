grammar BitLang;
options { language = Java; }
@header
{

      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    
}
dIntLit returns [ IntLit _result ] :
   n=dNUM { $_result = new IntLit.Pos($n._result); }
|  '-' n=dNUM { $_result = new IntLit.Neg($n._result); }
;
dStmt returns [ Stmt _result ] :
   'load' n=dIntLit { $_result = new Stmt.Load($n._result); }
|  'and' n=dIntLit { $_result = new Stmt.And($n._result); }
|  'or' n=dIntLit { $_result = new Stmt.Or($n._result); }
|  'xor' n=dIntLit { $_result = new Stmt.Xor($n._result); }
|  'not' { $_result = new Stmt.Not(); }
|  'shl' n=dIntLit { $_result = new Stmt.Shl($n._result); }
|  'shr' n=dIntLit { $_result = new Stmt.Shr($n._result); }
|  'rol' n=dIntLit { $_result = new Stmt.Rol($n._result); }
|  'ror' n=dIntLit { $_result = new Stmt.Ror($n._result); }
|  'setbit' i=dIntLit { $_result = new Stmt.SetBit($i._result); }
|  'resetbit' i=dIntLit { $_result = new Stmt.ResetBit($i._result); }
|  'togglebit' i=dIntLit { $_result = new Stmt.ToggleBit($i._result); }
|  'skip' { $_result = new Stmt.Skip(); }
|  <assoc=right> s1=dStmt ';' s2=dStmt { $_result = new Stmt.Seq($s1._result, $s2._result); }
|  '(' s=dStmt ')' {  $_result = $s._result;  }
;
dProgram returns [ Program _result ] :
   s=dStmt EOF { $_result = new Program.Prog($s._result); }
;
dNUM returns [ String _result ] : n=NUM { $_result = $n.text; } ;
dID returns [ String _result ] : i=ID { $_result = $i.text; } ;
dSTR returns [ String _result ] : s=STR { $_result = $s.text; } ;
NUM : [0-9]+ ;
ID : [a-zA-Z][a-zA-Z_0-9]* ;
STR : '"' (ESC|.)*? '"' ;
fragment ESC : '\\"' | '\\n' | '\\%' | '\\\\';
WHITESPACE  : [ \t\r\n\f]+ -> skip ;
LINECOMMENT : '//' .*? '\r'? ('\n' | EOF) -> skip ;
COMMENT     : '/*' .*? '*/' -> skip ;
ERROR : . ;

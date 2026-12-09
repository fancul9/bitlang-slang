// Generated from D:\spj\Slang\lang\bitlang\BitLang.g4 by ANTLR 4.13.0


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class BitLangParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		NUM=18, ID=19, STR=20, WHITESPACE=21, LINECOMMENT=22, COMMENT=23, ERROR=24;
	public static final int
		RULE_dIntLit = 0, RULE_dStmt = 1, RULE_dProgram = 2, RULE_dNUM = 3, RULE_dID = 4, 
		RULE_dSTR = 5;
	private static String[] makeRuleNames() {
		return new String[] {
			"dIntLit", "dStmt", "dProgram", "dNUM", "dID", "dSTR"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'-'", "'load'", "'and'", "'or'", "'xor'", "'not'", "'shl'", "'shr'", 
			"'rol'", "'ror'", "'setbit'", "'resetbit'", "'togglebit'", "'skip'", 
			"';'", "'('", "')'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, "NUM", "ID", "STR", "WHITESPACE", 
			"LINECOMMENT", "COMMENT", "ERROR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "BitLang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public BitLangParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DIntLitContext extends ParserRuleContext {
		public IntLit _result;
		public DNUMContext n;
		public DNUMContext dNUM() {
			return getRuleContext(DNUMContext.class,0);
		}
		public DIntLitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dIntLit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDIntLit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDIntLit(this);
		}
	}

	public final DIntLitContext dIntLit() throws RecognitionException {
		DIntLitContext _localctx = new DIntLitContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_dIntLit);
		try {
			setState(19);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUM:
				enterOuterAlt(_localctx, 1);
				{
				setState(12);
				((DIntLitContext)_localctx).n = dNUM();
				 ((DIntLitContext)_localctx)._result =  new IntLit.Pos(((DIntLitContext)_localctx).n._result); 
				}
				break;
			case T__0:
				enterOuterAlt(_localctx, 2);
				{
				setState(15);
				match(T__0);
				setState(16);
				((DIntLitContext)_localctx).n = dNUM();
				 ((DIntLitContext)_localctx)._result =  new IntLit.Neg(((DIntLitContext)_localctx).n._result); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DStmtContext extends ParserRuleContext {
		public Stmt _result;
		public DStmtContext s1;
		public DIntLitContext n;
		public DIntLitContext i;
		public DStmtContext s;
		public DStmtContext s2;
		public DIntLitContext dIntLit() {
			return getRuleContext(DIntLitContext.class,0);
		}
		public List<DStmtContext> dStmt() {
			return getRuleContexts(DStmtContext.class);
		}
		public DStmtContext dStmt(int i) {
			return getRuleContext(DStmtContext.class,i);
		}
		public DStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDStmt(this);
		}
	}

	public final DStmtContext dStmt() throws RecognitionException {
		return dStmt(0);
	}

	private DStmtContext dStmt(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DStmtContext _localctx = new DStmtContext(_ctx, _parentState);
		DStmtContext _prevctx = _localctx;
		int _startState = 2;
		enterRecursionRule(_localctx, 2, RULE_dStmt, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__1:
				{
				setState(22);
				match(T__1);
				setState(23);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Load(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__2:
				{
				setState(26);
				match(T__2);
				setState(27);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.And(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__3:
				{
				setState(30);
				match(T__3);
				setState(31);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Or(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__4:
				{
				setState(34);
				match(T__4);
				setState(35);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Xor(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__5:
				{
				setState(38);
				match(T__5);
				 ((DStmtContext)_localctx)._result =  new Stmt.Not(); 
				}
				break;
			case T__6:
				{
				setState(40);
				match(T__6);
				setState(41);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Shl(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__7:
				{
				setState(44);
				match(T__7);
				setState(45);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Shr(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__8:
				{
				setState(48);
				match(T__8);
				setState(49);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Rol(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__9:
				{
				setState(52);
				match(T__9);
				setState(53);
				((DStmtContext)_localctx).n = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.Ror(((DStmtContext)_localctx).n._result); 
				}
				break;
			case T__10:
				{
				setState(56);
				match(T__10);
				setState(57);
				((DStmtContext)_localctx).i = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.SetBit(((DStmtContext)_localctx).i._result); 
				}
				break;
			case T__11:
				{
				setState(60);
				match(T__11);
				setState(61);
				((DStmtContext)_localctx).i = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.ResetBit(((DStmtContext)_localctx).i._result); 
				}
				break;
			case T__12:
				{
				setState(64);
				match(T__12);
				setState(65);
				((DStmtContext)_localctx).i = dIntLit();
				 ((DStmtContext)_localctx)._result =  new Stmt.ToggleBit(((DStmtContext)_localctx).i._result); 
				}
				break;
			case T__13:
				{
				setState(68);
				match(T__13);
				 ((DStmtContext)_localctx)._result =  new Stmt.Skip(); 
				}
				break;
			case T__15:
				{
				setState(70);
				match(T__15);
				setState(71);
				((DStmtContext)_localctx).s = dStmt(0);
				setState(72);
				match(T__16);
				  ((DStmtContext)_localctx)._result =  ((DStmtContext)_localctx).s._result;  
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(84);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new DStmtContext(_parentctx, _parentState);
					_localctx.s1 = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_dStmt);
					setState(77);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(78);
					match(T__14);
					setState(79);
					((DStmtContext)_localctx).s2 = dStmt(2);
					 ((DStmtContext)_localctx)._result =  new Stmt.Seq(((DStmtContext)_localctx).s1._result, ((DStmtContext)_localctx).s2._result); 
					}
					} 
				}
				setState(86);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DProgramContext extends ParserRuleContext {
		public Program _result;
		public DStmtContext s;
		public TerminalNode EOF() { return getToken(BitLangParser.EOF, 0); }
		public DStmtContext dStmt() {
			return getRuleContext(DStmtContext.class,0);
		}
		public DProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dProgram; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDProgram(this);
		}
	}

	public final DProgramContext dProgram() throws RecognitionException {
		DProgramContext _localctx = new DProgramContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_dProgram);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			((DProgramContext)_localctx).s = dStmt(0);
			setState(88);
			match(EOF);
			 ((DProgramContext)_localctx)._result =  new Program.Prog(((DProgramContext)_localctx).s._result); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DNUMContext extends ParserRuleContext {
		public String _result;
		public Token n;
		public TerminalNode NUM() { return getToken(BitLangParser.NUM, 0); }
		public DNUMContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dNUM; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDNUM(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDNUM(this);
		}
	}

	public final DNUMContext dNUM() throws RecognitionException {
		DNUMContext _localctx = new DNUMContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_dNUM);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			((DNUMContext)_localctx).n = match(NUM);
			 ((DNUMContext)_localctx)._result =  (((DNUMContext)_localctx).n!=null?((DNUMContext)_localctx).n.getText():null); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DIDContext extends ParserRuleContext {
		public String _result;
		public Token i;
		public TerminalNode ID() { return getToken(BitLangParser.ID, 0); }
		public DIDContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dID; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDID(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDID(this);
		}
	}

	public final DIDContext dID() throws RecognitionException {
		DIDContext _localctx = new DIDContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_dID);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			((DIDContext)_localctx).i = match(ID);
			 ((DIDContext)_localctx)._result =  (((DIDContext)_localctx).i!=null?((DIDContext)_localctx).i.getText():null); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DSTRContext extends ParserRuleContext {
		public String _result;
		public Token s;
		public TerminalNode STR() { return getToken(BitLangParser.STR, 0); }
		public DSTRContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dSTR; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).enterDSTR(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BitLangListener ) ((BitLangListener)listener).exitDSTR(this);
		}
	}

	public final DSTRContext dSTR() throws RecognitionException {
		DSTRContext _localctx = new DSTRContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_dSTR);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			((DSTRContext)_localctx).s = match(STR);
			 ((DSTRContext)_localctx)._result =  (((DSTRContext)_localctx).s!=null?((DSTRContext)_localctx).s.getText():null); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 1:
			return dStmt_sempred((DStmtContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean dStmt_sempred(DStmtContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0018e\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0003\u0000\u0014\b\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001L\b"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001S\b\u0001\n\u0001\f\u0001V\t\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0000"+
		"\u0001\u0002\u0006\u0000\u0002\u0004\u0006\b\n\u0000\u0000m\u0000\u0013"+
		"\u0001\u0000\u0000\u0000\u0002K\u0001\u0000\u0000\u0000\u0004W\u0001\u0000"+
		"\u0000\u0000\u0006[\u0001\u0000\u0000\u0000\b^\u0001\u0000\u0000\u0000"+
		"\na\u0001\u0000\u0000\u0000\f\r\u0003\u0006\u0003\u0000\r\u000e\u0006"+
		"\u0000\uffff\uffff\u0000\u000e\u0014\u0001\u0000\u0000\u0000\u000f\u0010"+
		"\u0005\u0001\u0000\u0000\u0010\u0011\u0003\u0006\u0003\u0000\u0011\u0012"+
		"\u0006\u0000\uffff\uffff\u0000\u0012\u0014\u0001\u0000\u0000\u0000\u0013"+
		"\f\u0001\u0000\u0000\u0000\u0013\u000f\u0001\u0000\u0000\u0000\u0014\u0001"+
		"\u0001\u0000\u0000\u0000\u0015\u0016\u0006\u0001\uffff\uffff\u0000\u0016"+
		"\u0017\u0005\u0002\u0000\u0000\u0017\u0018\u0003\u0000\u0000\u0000\u0018"+
		"\u0019\u0006\u0001\uffff\uffff\u0000\u0019L\u0001\u0000\u0000\u0000\u001a"+
		"\u001b\u0005\u0003\u0000\u0000\u001b\u001c\u0003\u0000\u0000\u0000\u001c"+
		"\u001d\u0006\u0001\uffff\uffff\u0000\u001dL\u0001\u0000\u0000\u0000\u001e"+
		"\u001f\u0005\u0004\u0000\u0000\u001f \u0003\u0000\u0000\u0000 !\u0006"+
		"\u0001\uffff\uffff\u0000!L\u0001\u0000\u0000\u0000\"#\u0005\u0005\u0000"+
		"\u0000#$\u0003\u0000\u0000\u0000$%\u0006\u0001\uffff\uffff\u0000%L\u0001"+
		"\u0000\u0000\u0000&\'\u0005\u0006\u0000\u0000\'L\u0006\u0001\uffff\uffff"+
		"\u0000()\u0005\u0007\u0000\u0000)*\u0003\u0000\u0000\u0000*+\u0006\u0001"+
		"\uffff\uffff\u0000+L\u0001\u0000\u0000\u0000,-\u0005\b\u0000\u0000-.\u0003"+
		"\u0000\u0000\u0000./\u0006\u0001\uffff\uffff\u0000/L\u0001\u0000\u0000"+
		"\u000001\u0005\t\u0000\u000012\u0003\u0000\u0000\u000023\u0006\u0001\uffff"+
		"\uffff\u00003L\u0001\u0000\u0000\u000045\u0005\n\u0000\u000056\u0003\u0000"+
		"\u0000\u000067\u0006\u0001\uffff\uffff\u00007L\u0001\u0000\u0000\u0000"+
		"89\u0005\u000b\u0000\u00009:\u0003\u0000\u0000\u0000:;\u0006\u0001\uffff"+
		"\uffff\u0000;L\u0001\u0000\u0000\u0000<=\u0005\f\u0000\u0000=>\u0003\u0000"+
		"\u0000\u0000>?\u0006\u0001\uffff\uffff\u0000?L\u0001\u0000\u0000\u0000"+
		"@A\u0005\r\u0000\u0000AB\u0003\u0000\u0000\u0000BC\u0006\u0001\uffff\uffff"+
		"\u0000CL\u0001\u0000\u0000\u0000DE\u0005\u000e\u0000\u0000EL\u0006\u0001"+
		"\uffff\uffff\u0000FG\u0005\u0010\u0000\u0000GH\u0003\u0002\u0001\u0000"+
		"HI\u0005\u0011\u0000\u0000IJ\u0006\u0001\uffff\uffff\u0000JL\u0001\u0000"+
		"\u0000\u0000K\u0015\u0001\u0000\u0000\u0000K\u001a\u0001\u0000\u0000\u0000"+
		"K\u001e\u0001\u0000\u0000\u0000K\"\u0001\u0000\u0000\u0000K&\u0001\u0000"+
		"\u0000\u0000K(\u0001\u0000\u0000\u0000K,\u0001\u0000\u0000\u0000K0\u0001"+
		"\u0000\u0000\u0000K4\u0001\u0000\u0000\u0000K8\u0001\u0000\u0000\u0000"+
		"K<\u0001\u0000\u0000\u0000K@\u0001\u0000\u0000\u0000KD\u0001\u0000\u0000"+
		"\u0000KF\u0001\u0000\u0000\u0000LT\u0001\u0000\u0000\u0000MN\n\u0002\u0000"+
		"\u0000NO\u0005\u000f\u0000\u0000OP\u0003\u0002\u0001\u0002PQ\u0006\u0001"+
		"\uffff\uffff\u0000QS\u0001\u0000\u0000\u0000RM\u0001\u0000\u0000\u0000"+
		"SV\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000"+
		"\u0000U\u0003\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000WX\u0003"+
		"\u0002\u0001\u0000XY\u0005\u0000\u0000\u0001YZ\u0006\u0002\uffff\uffff"+
		"\u0000Z\u0005\u0001\u0000\u0000\u0000[\\\u0005\u0012\u0000\u0000\\]\u0006"+
		"\u0003\uffff\uffff\u0000]\u0007\u0001\u0000\u0000\u0000^_\u0005\u0013"+
		"\u0000\u0000_`\u0006\u0004\uffff\uffff\u0000`\t\u0001\u0000\u0000\u0000"+
		"ab\u0005\u0014\u0000\u0000bc\u0006\u0005\uffff\uffff\u0000c\u000b\u0001"+
		"\u0000\u0000\u0000\u0003\u0013KT";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
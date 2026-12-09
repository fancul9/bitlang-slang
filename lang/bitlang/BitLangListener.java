// Generated from D:\spj\Slang\lang\bitlang\BitLang.g4 by ANTLR 4.13.0


      package lang.bitlang;
      import java.math.BigInteger;
      import java.util.*;
      import static lang.bitlang.BitLang.*;
    

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link BitLangParser}.
 */
public interface BitLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dIntLit}.
	 * @param ctx the parse tree
	 */
	void enterDIntLit(BitLangParser.DIntLitContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dIntLit}.
	 * @param ctx the parse tree
	 */
	void exitDIntLit(BitLangParser.DIntLitContext ctx);
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dStmt}.
	 * @param ctx the parse tree
	 */
	void enterDStmt(BitLangParser.DStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dStmt}.
	 * @param ctx the parse tree
	 */
	void exitDStmt(BitLangParser.DStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dProgram}.
	 * @param ctx the parse tree
	 */
	void enterDProgram(BitLangParser.DProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dProgram}.
	 * @param ctx the parse tree
	 */
	void exitDProgram(BitLangParser.DProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dNUM}.
	 * @param ctx the parse tree
	 */
	void enterDNUM(BitLangParser.DNUMContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dNUM}.
	 * @param ctx the parse tree
	 */
	void exitDNUM(BitLangParser.DNUMContext ctx);
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dID}.
	 * @param ctx the parse tree
	 */
	void enterDID(BitLangParser.DIDContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dID}.
	 * @param ctx the parse tree
	 */
	void exitDID(BitLangParser.DIDContext ctx);
	/**
	 * Enter a parse tree produced by {@link BitLangParser#dSTR}.
	 * @param ctx the parse tree
	 */
	void enterDSTR(BitLangParser.DSTRContext ctx);
	/**
	 * Exit a parse tree produced by {@link BitLangParser#dSTR}.
	 * @param ctx the parse tree
	 */
	void exitDSTR(BitLangParser.DSTRContext ctx);
}
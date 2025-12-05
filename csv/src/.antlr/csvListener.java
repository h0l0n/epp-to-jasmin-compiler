// Generated from d:/Dani/UAH/Cuarto/Compiladores/PL3/csv/src/csv.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link csvParser}.
 */
public interface csvListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link csvParser#structure}.
	 * @param ctx the parse tree
	 */
	void enterStructure(csvParser.StructureContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#structure}.
	 * @param ctx the parse tree
	 */
	void exitStructure(csvParser.StructureContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#semi_file}.
	 * @param ctx the parse tree
	 */
	void enterSemi_file(csvParser.Semi_fileContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#semi_file}.
	 * @param ctx the parse tree
	 */
	void exitSemi_file(csvParser.Semi_fileContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#comma_file}.
	 * @param ctx the parse tree
	 */
	void enterComma_file(csvParser.Comma_fileContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#comma_file}.
	 * @param ctx the parse tree
	 */
	void exitComma_file(csvParser.Comma_fileContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#bar_file}.
	 * @param ctx the parse tree
	 */
	void enterBar_file(csvParser.Bar_fileContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#bar_file}.
	 * @param ctx the parse tree
	 */
	void exitBar_file(csvParser.Bar_fileContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#semi_header}.
	 * @param ctx the parse tree
	 */
	void enterSemi_header(csvParser.Semi_headerContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#semi_header}.
	 * @param ctx the parse tree
	 */
	void exitSemi_header(csvParser.Semi_headerContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#comma_header}.
	 * @param ctx the parse tree
	 */
	void enterComma_header(csvParser.Comma_headerContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#comma_header}.
	 * @param ctx the parse tree
	 */
	void exitComma_header(csvParser.Comma_headerContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#bar_header}.
	 * @param ctx the parse tree
	 */
	void enterBar_header(csvParser.Bar_headerContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#bar_header}.
	 * @param ctx the parse tree
	 */
	void exitBar_header(csvParser.Bar_headerContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#semi_content}.
	 * @param ctx the parse tree
	 */
	void enterSemi_content(csvParser.Semi_contentContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#semi_content}.
	 * @param ctx the parse tree
	 */
	void exitSemi_content(csvParser.Semi_contentContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#comma_content}.
	 * @param ctx the parse tree
	 */
	void enterComma_content(csvParser.Comma_contentContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#comma_content}.
	 * @param ctx the parse tree
	 */
	void exitComma_content(csvParser.Comma_contentContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#bar_content}.
	 * @param ctx the parse tree
	 */
	void enterBar_content(csvParser.Bar_contentContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#bar_content}.
	 * @param ctx the parse tree
	 */
	void exitBar_content(csvParser.Bar_contentContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#semi_line}.
	 * @param ctx the parse tree
	 */
	void enterSemi_line(csvParser.Semi_lineContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#semi_line}.
	 * @param ctx the parse tree
	 */
	void exitSemi_line(csvParser.Semi_lineContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#comma_line}.
	 * @param ctx the parse tree
	 */
	void enterComma_line(csvParser.Comma_lineContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#comma_line}.
	 * @param ctx the parse tree
	 */
	void exitComma_line(csvParser.Comma_lineContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#bar_line}.
	 * @param ctx the parse tree
	 */
	void enterBar_line(csvParser.Bar_lineContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#bar_line}.
	 * @param ctx the parse tree
	 */
	void exitBar_line(csvParser.Bar_lineContext ctx);
	/**
	 * Enter a parse tree produced by {@link csvParser#field}.
	 * @param ctx the parse tree
	 */
	void enterField(csvParser.FieldContext ctx);
	/**
	 * Exit a parse tree produced by {@link csvParser#field}.
	 * @param ctx the parse tree
	 */
	void exitField(csvParser.FieldContext ctx);
}
// Generated from csv/src/csv.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link csvParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface csvVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link csvParser#structure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStructure(csvParser.StructureContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#semi_file}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSemi_file(csvParser.Semi_fileContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#comma_file}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComma_file(csvParser.Comma_fileContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#bar_file}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBar_file(csvParser.Bar_fileContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#semi_header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSemi_header(csvParser.Semi_headerContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#comma_header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComma_header(csvParser.Comma_headerContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#bar_header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBar_header(csvParser.Bar_headerContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#semi_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSemi_content(csvParser.Semi_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#comma_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComma_content(csvParser.Comma_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#bar_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBar_content(csvParser.Bar_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#semi_line}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSemi_line(csvParser.Semi_lineContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#comma_line}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComma_line(csvParser.Comma_lineContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#bar_line}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBar_line(csvParser.Bar_lineContext ctx);
	/**
	 * Visit a parse tree produced by {@link csvParser#field}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitField(csvParser.FieldContext ctx);
}
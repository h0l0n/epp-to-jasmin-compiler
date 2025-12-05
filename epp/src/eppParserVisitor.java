// Generated from epp/src/eppParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link eppParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface eppParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link eppParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(eppParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(eppParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#instruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion(eppParser.InstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#instruccion_simple}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion_simple(eppParser.Instruccion_simpleContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#instruccion_bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion_bloque(eppParser.Instruccion_bloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(eppParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#declaracion_simple}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion_simple(eppParser.Declaracion_simpleContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#declaracion_funcion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion_funcion(eppParser.Declaracion_funcionContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#asignacion_valor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion_valor(eppParser.Asignacion_valorContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#asignacion_funcion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion_funcion(eppParser.Asignacion_funcionContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#condicional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicional(eppParser.CondicionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#mientras}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMientras(eppParser.MientrasContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#para}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPara(eppParser.ParaContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#impresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImpresion(eppParser.ImpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#funcion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion(eppParser.FuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#devolver}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDevolver(eppParser.DevolverContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Mayor}
	 * labeled alternative in {@link eppParser#comparacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMayor(eppParser.MayorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Menor}
	 * labeled alternative in {@link eppParser#comparacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMenor(eppParser.MenorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Igual}
	 * labeled alternative in {@link eppParser#comparacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIgual(eppParser.IgualContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Distinto}
	 * labeled alternative in {@link eppParser#comparacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistinto(eppParser.DistintoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Menos}
	 * labeled alternative in {@link eppParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMenos(eppParser.MenosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Mas}
	 * labeled alternative in {@link eppParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMas(eppParser.MasContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprTermino}
	 * labeled alternative in {@link eppParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprTermino(eppParser.ExprTerminoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TermFactor}
	 * labeled alternative in {@link eppParser#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTermFactor(eppParser.TermFactorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Producto}
	 * labeled alternative in {@link eppParser#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProducto(eppParser.ProductoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Division}
	 * labeled alternative in {@link eppParser#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivision(eppParser.DivisionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FactorParentesis}
	 * labeled alternative in {@link eppParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactorParentesis(eppParser.FactorParentesisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncionFactor}
	 * labeled alternative in {@link eppParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncionFactor(eppParser.FuncionFactorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FactorValor}
	 * labeled alternative in {@link eppParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactorValor(eppParser.FactorValorContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#lista_arit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLista_arit(eppParser.Lista_aritContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#valor_arit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValor_arit(eppParser.Valor_aritContext ctx);
	/**
	 * Visit a parse tree produced by {@link eppParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(eppParser.LiteralContext ctx);
}
parser grammar eppParser;

options {
	tokenVocab = eppLexer;
}

/*
 ========================================
 PARSER
 ========================================
 */

// ----------- NIVEL SUPERIOR -------------

programa: instruccion* EOF;

bloque: INI_BLOQUE instruccion* FIN_BLOQUE;

instruccion: instruccion_simple | instruccion_bloque;

instruccion_simple: (declaracion_simple | sentencia) FIN_INSTR;

instruccion_bloque:
	condicional
	| declaracion_funcion
	| mientras
	| para;

sentencia: asignacion_valor | devolver | funcion | impresion;

// ------------- NIVEL INTERMEDIO ---------

declaracion_simple: ASIGNAR asignacion_valor;

declaracion_funcion: ASIGNAR asignacion_funcion;

asignacion_valor: valor IGUAL_ASIG expresion;

asignacion_funcion:
	ID PAR_IZQ (expresion (COMMA expresion)*)? PAR_DER bloque;

condicional: (comparacion | BOOLEANO) MARCA_COND SI bloque (
		NO bloque
	)?;

mientras: (comparacion | BOOLEANO) MARCA_COND MIENTRAS bloque;

para:
	PARA PAR_IZQ declaracion_simple COMMA comparacion COMMA expresion PAR_DER bloque;

// ------------- ACCIONES -----------------

impresion: MOSTRAR expresion;

// ------------- NIVEL BAJO ----------------

funcion: ID PAR_IZQ (expresion (COMMA expresion)*)? PAR_DER;

devolver: DEVOLVER expresion;

// ------------- ARITMÉTICA ----------------

comparacion:
	expresion MAYOR expresion		# Mayor
	| expresion MENOR expresion		# Menor
	| expresion IGUAL expresion		# Igual
	| expresion DISTINTO expresion	# Distinto;

expresion:
	expresion MAS termino		# Mas
	| expresion MENOS termino	# Menos
	| termino					# ExprTermino;

termino:
	termino MULT factor		# Producto
	| termino DIV factor	# Division
	| factor				# TermFactor;

factor:
	PAR_IZQ expresion PAR_DER	# FactorParentesis
	| funcion					# FuncionFactor
	| valor						# FactorValor;

// ------------- NIVEL ATÓMICO -------------

valor: ID | literal;

literal: ENTERO | FLOTANTE | BOOLEANO | CADENA;

// TODO: decidir si se queda o no el hexadecimal ^^^^
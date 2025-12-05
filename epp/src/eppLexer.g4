lexer grammar eppLexer;
/*
 ========================================
 LEXER
 ========================================
 */

// ----------- SÍMBOLOS -------------------
FIN_INSTR: ';P'; // fin de instrucción
IGUAL_ASIG: '='; // solo de asignación
MARCA_COND: '???'; // marcador de condición del if

PAR_IZQ: '(';
PAR_DER: ')';
COMMA: ',';

INI_BLOQUE: '->';
FIN_BLOQUE: 'terminar';

DEVOLVER: 'devolver';

INI_LISTA: '{';
FIN_LISTA: '}';

// ----------- PALABRAS CLAVE -------------

ASIGNAR: 'asignar';
MOSTRAR: 'mostrar';
SI: 'si';
NO: 'no';
MIENTRAS: 'mientras';
PARA: 'para';

// ----------- OPERADORES ARITMÉTICOS -----

MAS: '+';
MENOS: '-';
MULT: '*';
DIV: '/';

// ----------- COMPARADORES ---------------

MAYOR: '>';
MENOR: '<';
IGUAL: '==';
DISTINTO: '!=';

// ----------- IDENTIFICADOR --------------

ID: [A-Za-z_][A-Za-z0-9_]*; // variable o constante

// ----------- NÚMEROS Y CADENAS ----------

HEXADECIMAL: '0x' [0-9]+;

FLOTANTE: '.' FRACCION | [1-9][0-9]* '.' FRACCION;

fragment FRACCION: [0-9]* [1-9];

ENTERO: [1-9][0-9]* | '0';

CADENA: '"' (ESCAPE | .)*? '"';

fragment ESCAPE: '\\' [bnrt"\\];

BOOLEANO: 'verdadero' | 'falso';

// ----------- ESPACIOS Y COMENTARIOS -----

ESPACIOS: [ \t\r\n]+ -> skip;

COMENTARIO_LINEA: '#' ~[\r\n]* -> skip;
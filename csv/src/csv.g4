grammar csv;

structure: semi_file | comma_file | bar_file;

// tipos de archivos (un separador por archivo)
semi_file: header = semi_header content = semi_content EOF;
comma_file: header = comma_header content = comma_content EOF;
bar_file: header = bar_header content = bar_content EOF;

// tipos de encabezado
semi_header: semi_line NEWLINE;
comma_header: comma_line NEWLINE;
bar_header: bar_line NEWLINE;

// tipos de contenido
semi_content: (semi_line NEWLINE)* semi_line?;
comma_content: (comma_line NEWLINE)* comma_line?;
bar_content: (bar_line NEWLINE)* bar_line?;

// tipos de linea, si no hay minimo un separador, no se considera csv
semi_line: field (SEMICOLON field)+;
comma_line: field (COMMA field)+;
bar_line: field (BAR field)+;

field: (UNQUOTED | QUOTED)?;

// terminales
QUOTED: '"' ( ESC | . | NEWLINE)*? '"';
UNQUOTED: (~[;\n\r",|])+;
SEMICOLON: ';';
COMMA: ',';
BAR: '|';
NEWLINE: [\r\n]+;
WS: [ \t]+ -> skip; // espacio en blanco y tabulación

// fragments
fragment ESC: '\\' [bnrt"\\];
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import org.antlr.v4.runtime.tree.ParseTree;

public class SemanticVisitor extends eppParserBaseVisitor<String> {
    private final SymbolTable _table;
    private final Map<ParseTree, EppType> _types = new IdentityHashMap<>();
    private List<EppSemanticError> _errors = new ArrayList<>();
    private int _nextLocalSlot = 0;
    private int _maxLocalSlots = 0;
    private int _nextLabelNumber = 0;
    private final Stack<Integer> _scopeStartSlots = new Stack<>();

    SemanticVisitor(SymbolTable table) {
        this._table = table;
    }

    // ----------------- BASES DEL PROGRAMA ----------------
    @Override
    public String visitPrograma(eppParser.ProgramaContext ctx) {
        StringBuilder code = new StringBuilder();

        for (eppParser.InstruccionContext instr : ctx.instruccion()) {
            String instrCode = visit(instr);
            if (instrCode != null) {
                code.append(instrCode).append("\n");
            }
        }

        return code.toString();
    }

    @Override
    public String visitBloque(eppParser.BloqueContext ctx) {
        // Guardar el estado actual de slots antes de entrar al scope
        this._scopeStartSlots.push(this._nextLocalSlot);
        this._table.enterScope();

        StringBuilder code = new StringBuilder();

        for (eppParser.InstruccionContext instr : ctx.instruccion()) {
            String instrCode = visit(instr);
            if (instrCode != null) {
                code.append(instrCode).append("\n");
            }
        }

        // Restaurar el estado de slots al salir del scope
        this._table.exitScope();
        this._nextLocalSlot = this._scopeStartSlots.pop();

        return code.toString();
    }

    @Override
    public String visitInstruccion(eppParser.InstruccionContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public String visitInstruccion_simple(eppParser.Instruccion_simpleContext ctx) {
        // (declaracion_simple | sentencia) FIN_INSTR
        if (ctx.declaracion_simple() != null)
            return visit(ctx.declaracion_simple());
        if (ctx.sentencia() != null)
            return visit(ctx.sentencia());
        return "";
    }

    @Override
    public String visitInstruccion_bloque(eppParser.Instruccion_bloqueContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public String visitSentencia(eppParser.SentenciaContext ctx) {
        return visitChildren(ctx);
    }

    // --------- BUCLES -------------
    @Override
    public String visitMientras(eppParser.MientrasContext ctx) {
        int labelId = this._nextLabelNumber++;

        String condCode = visit(ctx.comparacion());
        String bodyCode = visit(ctx.bloque());

        return """
                WHILE_START%d:
                    %s
                    ifeq WHILE_END%d
                    %s
                    goto WHILE_START%d
                WHILE_END%d:
                """.formatted(
                labelId,
                condCode,
                labelId,
                bodyCode,
                labelId,
                labelId);

    }

    @Override
    public String visitPara(eppParser.ParaContext ctx) {
        // Guardar el estado actual de slots antes de entrar al scope del for
        // La variable declarada en el for solo debe ser visible dentro del bucle
        this._scopeStartSlots.push(this._nextLocalSlot);
        this._table.enterScope();

        int labelId = this._nextLabelNumber++;

        String initCode = visit(ctx.declaracion_simple());
        String condCode = visit(ctx.comparacion());

        String updateCode = visit(ctx.asignacion_valor());

        // Visitar el bloque (que ya maneja su propio scope internamente)
        String bodyCode = visit(ctx.bloque());

        // Restaurar el estado de slots al salir del scope del for
        this._table.exitScope();
        this._nextLocalSlot = this._scopeStartSlots.pop();

        return """
                ; declaracion
                %s
                FOR_START%d:
                ; comparacion
                %s
                ifeq FOR_END%d

                ; bloque
                %s
                %s
                goto FOR_START%d
                FOR_END%d:
                        """.formatted(
                initCode,
                labelId,
                condCode,
                labelId,
                bodyCode,
                updateCode,
                labelId,
                labelId);
    }

    @Override
    public String visitCondicional(eppParser.CondicionalContext ctx) {
        int labelId = this._nextLabelNumber++;
        String code = "";

        // 1. Condición
        String condCode = visit(ctx.comparacion());

        // 2. Bloque verdadero
        String thenCode = visit(ctx.bloque(0));

        boolean hasElse = ctx.bloque().size() == 2;
        if (!hasElse) {
            code = """
                    %s
                    ifeq IF_END%d
                    %s
                    IF_END%d:
                    """.formatted(
                    condCode,
                    labelId,
                    thenCode,
                    labelId);
        } else {
            String elseCode = visit(ctx.bloque(1));
            code = """
                    %s
                    ifeq IF_FALSE%d
                    %s
                    goto IF_END%d

                    IF_FALSE%d:
                    %s

                    IF_END%d:
                    """.formatted(
                    condCode,
                    labelId,
                    thenCode,
                    labelId,
                    labelId,
                    elseCode,
                    labelId);
        }
        return code;

    }

    @Override
    public String visitImpresion(eppParser.ImpresionContext ctx) {
        // 1) Código que deja el valor en la pila
        String exprCode = visit(ctx.expresion());
        EppType type = getType(ctx.expresion());

        // 2) Elegir la firma de println
        String descriptor = switch (type) {
            case INT, BOOL -> "(I)V"; // bool como int 0/1
            case FLOAT -> "(F)V";
            case STRING -> "(Ljava/lang/String;)V";
            default -> {
                setType(ctx, EppType.ERROR);
                yield null;
            }
        };

        if (descriptor == null)
            return "";

        // 3) System.out + expr + println
        return """
                getstatic java/lang/System/out Ljava/io/PrintStream;
                %s
                invokevirtual java/io/PrintStream/println%s
                """.formatted(exprCode, descriptor);
    }

    // ------- COMPARACION -----------
    @Override
    public String visitComparacion(eppParser.ComparacionContext ctx) {
        // 1. Visitar hijos y obtener código
        String leftCode = visit(ctx.left);
        String rightCode = visit(ctx.right);

        EppType leftType = getType(ctx.left);
        EppType rightType = getType(ctx.right);

        String opText = ctx.op.getText(); // ">", "<", "==", "!="

        // 2. Comprobación de tipos básicos
        if (leftType != rightType) {
            setType(ctx, EppType.ERROR);
            this._errors.add(
                    new OperationTypeError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            opText,
                            leftType,
                            rightType));
            return "";
        }

        EppType type = leftType;

        if (type == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // No se permite STRING en comparaciones
        if (type == EppType.STRING) {
            setType(ctx, EppType.ERROR);
            this._errors.add(
                    new OperationTypeError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            opText,
                            leftType,
                            rightType));
            return "";
        }

        // El resultado de cualquier comparación es BOOL
        setType(ctx, EppType.BOOL);

        // 3. Generación de código según tipo
        String code = """
                %s
                %s
                """.formatted(leftCode, rightCode);

        int labelId = this._nextLabelNumber++;
        String suffix = getCmpSuffix(opText); // "gt", "lt", "eq", "ne"

        switch (type) {
            case INT -> {
                code += emitIntComparison(suffix, labelId);
            }
            case FLOAT -> {
                code += emitFloatComparison(suffix, labelId);
            }
            case BOOL -> {
                // Para BOOL solo tienen sentido == y != (eq/ne)
                if (!(suffix.equals("eq") || suffix.equals("ne"))) {
                    setType(ctx, EppType.ERROR);
                    this._errors.add(new OperationTypeError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            opText, leftType, rightType));
                    return "";
                }
                code += emitBoolComparison(suffix, labelId);
            }
            default -> throw new AssertionError("Unexpected type in comparison: " + type);
        }
        return code;
    }

    // -------- EXPRESION ------------

    @Override
    public String visitMas(eppParser.MasContext ctx) {
        String leftCode = visit(ctx.expresion());
        String rightCode = visit(ctx.termino());
        EppType leftType = getType(ctx.expresion());
        EppType rightType = getType(ctx.termino());

        return handleBinaryArithmeticOp(
                leftCode, rightCode,
                leftType, rightType,
                "+", "add",
                ctx);
    }

    @Override
    public String visitMenos(eppParser.MenosContext ctx) {
        String leftCode = visit(ctx.expresion());
        String rightCode = visit(ctx.termino());
        EppType leftType = getType(ctx.expresion());
        EppType rightType = getType(ctx.termino());

        return handleBinaryArithmeticOp(
                leftCode, rightCode,
                leftType, rightType,
                "-", "sub",
                ctx);
    }

    @Override
    public String visitExprTermino(eppParser.ExprTerminoContext ctx) {
        String code = visit(ctx.termino());
        EppType type = getType(ctx.termino());
        setType(ctx, type);
        return code;
    }

    // ---------- TERMINO ------------

    @Override
    public String visitProducto(eppParser.ProductoContext ctx) {
        String leftCode = visit(ctx.termino());
        String rightCode = visit(ctx.factor());
        EppType leftType = getType(ctx.termino());
        EppType rightType = getType(ctx.factor());

        return handleBinaryArithmeticOp(
                leftCode, rightCode,
                leftType, rightType,
                "*", "mul",
                ctx);
    }

    @Override
    public String visitDivision(eppParser.DivisionContext ctx) {
        String leftCode = visit(ctx.termino());
        String rightCode = visit(ctx.factor());
        EppType leftType = getType(ctx.termino());
        EppType rightType = getType(ctx.factor());

        return handleBinaryArithmeticOp(
                leftCode, rightCode,
                leftType, rightType,
                "/", "div",
                ctx);
    }

    @Override
    public String visitTermFactor(eppParser.TermFactorContext ctx) {
        String code = visit(ctx.factor());
        EppType type = getType(ctx.factor());
        setType(ctx, type);
        return code;
    }

    // --------- FACTOR -----------

    @Override
    public String visitFactorParentesis(eppParser.FactorParentesisContext ctx) {
        String code = visit(ctx.expresion());
        EppType exprType = getType(ctx.expresion());
        setType(ctx, exprType);
        return code;
    }

    @Override
    public String visitFactorValor(eppParser.FactorValorContext ctx) {
        String code = visit(ctx.valor());
        EppType type = getType(ctx.valor());
        setType(ctx, type);
        return code;
    }

    @Override
    public String visitValor(eppParser.ValorContext ctx) {
        EppType symbolType;
        String code = "";

        if (ctx.ID() != null) {
            String name = ctx.ID().getText();
            Symbol symbol = this._table.resolve(name);
            if (symbol != null) {
                // declared
                symbolType = symbol.type();
                char tchar = getCharType(symbolType);
                code = "%cload %d".formatted(tchar, symbol.pos());
            } else {
                // not declared
                symbolType = EppType.ERROR;
                this._errors.add(
                        new UndefinedSymbolError(
                                ctx.getStart().getLine(),
                                ctx.getStart().getCharPositionInLine(),
                                name));
            }
        } else {
            String litCode = visit(ctx.literal());
            symbolType = getType(ctx.literal());
            code = litCode;
        }
        setType(ctx, symbolType);
        return code;
    }

    @Override
    public String visitDeclaracion_simple(eppParser.Declaracion_simpleContext ctx) {
        // 1. Genero el código de la expresión y, de paso, visito todos sus hijos
        String code = visit(ctx.asignacion_valor().expresion());
        // 2. Después de visitarla, ya puedo recuperar su tipo
        EppType exprType = getType(ctx.asignacion_valor().expresion());
        String name = ctx.asignacion_valor().ID().getText();
        setType(ctx, exprType);

        if (this._table.isDefinedLocal(name)) {
            this._errors.add(
                    new SymbolRedeclarationError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            this._table.resolveLocal(name)));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // no realizar nada si ha dado error en un hijo
        if (exprType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        Symbol symbol = new Symbol(name, exprType, this._nextLocalSlot);
        this._table.define(symbol);
        this._nextLocalSlot++;

        // Actualizar el máximo de slots usados
        if (this._nextLocalSlot > this._maxLocalSlots) {
            this._maxLocalSlots = this._nextLocalSlot;
        }

        char tchar = getCharType(exprType);

        return """
                %s
                %cstore %d \t ; %s
                """.formatted(code, tchar, symbol.pos(), symbol.name());
    }

    @Override
    public String visitAsignacion_valor(eppParser.Asignacion_valorContext ctx) {
        String name = ctx.ID().getText();
        // 1 visitamos la expresion para guardar el tipo y las operaciones
        String code = visit(ctx.expresion());
        // 2 recogemos el tipo
        EppType exprType = getType(ctx.expresion());

        // buscamos en la tabla de simbolos y comprobamos su existencia
        Symbol symbol = this._table.resolve(name);
        if (symbol == null) {
            this._errors.add(
                    new UndefinedSymbolError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            name));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // comprobamos si la expresion o la asignacion dan error
        if (exprType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // comprobamos la compatibilidad de tipos
        if (symbol.type() != exprType) {
            this._errors.add(
                    new IncompatibleTypesError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            symbol,
                            exprType));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // la variable esta definida, no ha dado error y es del mismo tipo que el
        // simbolo
        setType(ctx, exprType);

        char tchar = getCharType(exprType);

        return """
                %s
                %cstore %d \t ; %s
                """.formatted(code, tchar, symbol.pos(), symbol.name());
    }

    @Override
    public String visitLiteral(eppParser.LiteralContext ctx) {
        if (ctx.BOOLEANO() != null) {
            setType(ctx, EppType.BOOL);
            return ctx.BOOLEANO().getText().equals("verdadero")
                    ? "iconst_1"
                    : "iconst_0";
        }

        if (ctx.CADENA() != null) {
            setType(ctx, EppType.STRING);
            return "ldc " + ctx.getText(); // ya viene con comillas
        }

        if (ctx.ENTERO() != null) {
            setType(ctx, EppType.INT);
            return "ldc " + ctx.getText();
        }

        if (ctx.FLOTANTE() != null) {
            setType(ctx, EppType.FLOAT);
            return "ldc " + ctx.getText();
        }

        setType(ctx, EppType.ERROR);
        this._errors.add(
                new LiteralTypeError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        ctx.getText()));
        return "";
    }

    private void setType(ParseTree node, EppType type) {
        this._types.put(node, type);
    }

    public EppType getType(ParseTree node) {
        EppType type = this._types.get(node);
        return type != null ? type : EppType.ERROR;
    }

    public Map<ParseTree, EppType> getAllTypes() {
        return this._types;
    }

    public SymbolTable getSymbolTable() {
        return this._table;
    }

    public List<EppSemanticError> getErrors() {
        return this._errors;
    }

    public int getMaxLocalSlots() {
        return this._maxLocalSlots;
    }

    // FUNCIONES DE UTILIDAD

    /**
     * Método genérico para manejar operaciones binarias aritméticas (+, -, *, /)
     * con soporte para promoción de tipos (type coercion)
     *
     * @param leftCode  código Jasmin del operando izquierdo
     * @param rightCode código Jasmin del operando derecho
     * @param leftType  tipo del operando izquierdo
     * @param rightType tipo del operando derecho
     * @param operator  símbolo del operador ("+", "-", "*", "/")
     * @param jasminOp  operación Jasmin ("add", "sub", "mul", "div")
     * @param ctx       contexto para reportar errores
     * @return código Jasmin generado
     */
    private String handleBinaryArithmeticOp(
            String leftCode,
            String rightCode,
            EppType leftType,
            EppType rightType,
            String operator,
            String jasminOp,
            org.antlr.v4.runtime.ParserRuleContext ctx) {

        // 1. Si alguno de los operandos ya tiene error, propagar el error
        if (leftType == EppType.ERROR || rightType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // 2. CASO ESPECIAL: Concatenación de strings (SOLO con operador +)
        if (operator.equals("+") &&
                (leftType == EppType.STRING || rightType == EppType.STRING)) {

            setType(ctx, EppType.STRING);
            StringBuilder code = new StringBuilder();

            code.append("""
                    ; --- String concatenation ---
                    new java/lang/StringBuilder
                    dup
                    invokespecial java/lang/StringBuilder/<init>()V
                    """);

            // Append left operand
            code.append(leftCode).append("\n");
            code.append(getAppendDescriptor(leftType));

            // Append right operand
            code.append(rightCode).append("\n");
            code.append(getAppendDescriptor(rightType));

            code.append("invokevirtual java/lang/StringBuilder/toString()Ljava/lang/String;\n");

            return code.toString();
        }

        // 3. Verificar que ambos operandos sean numéricos (INT o FLOAT)
        boolean leftIsNumeric = (leftType == EppType.INT || leftType == EppType.FLOAT);
        boolean rightIsNumeric = (rightType == EppType.INT || rightType == EppType.FLOAT);

        if (!leftIsNumeric || !rightIsNumeric) {
            setType(ctx, EppType.ERROR);
            this._errors.add(
                    new OperationTypeError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            operator,
                            leftType,
                            rightType));
            return "";
        }

        // 4. Determinar el tipo resultante y aplicar promoción de tipos si es necesario
        EppType resultType;
        StringBuilder code = new StringBuilder();

        if (leftType == EppType.FLOAT && rightType == EppType.FLOAT) {
            // FLOAT op FLOAT = FLOAT
            resultType = EppType.FLOAT;
            code.append(leftCode).append("\n");
            code.append(rightCode).append("\n");
        } else if (leftType == EppType.INT && rightType == EppType.INT) {
            // INT op INT = INT
            resultType = EppType.INT;
            code.append(leftCode).append("\n");
            code.append(rightCode).append("\n");
        } else if (leftType == EppType.INT && rightType == EppType.FLOAT) {
            // INT op FLOAT = FLOAT (promover INT a FLOAT)
            resultType = EppType.FLOAT;
            code.append(leftCode).append("\n");
            code.append("i2f  ; convert int to float\n");
            code.append(rightCode).append("\n");
        } else { // leftType == EppType.FLOAT && rightType == EppType.INT
            // FLOAT op INT = FLOAT (promover INT a FLOAT)
            resultType = EppType.FLOAT;
            code.append(leftCode).append("\n");
            code.append(rightCode).append("\n");
            code.append("i2f  ; convert int to float\n");
        }

        setType(ctx, resultType);

        // 5. Generar la operación Jasmin correspondiente
        char typeChar = getCharType(resultType);
        code.append(typeChar).append(jasminOp);

        return code.toString();
    }

    /**
     * Retorna el descriptor correcto de StringBuilder.append() según el tipo
     *
     * @param type tipo del operando a concatenar
     * @return instrucción Jasmin invokevirtual con el descriptor apropiado
     */
    private String getAppendDescriptor(EppType type) {
        return switch (type) {
            case STRING ->
                "invokevirtual java/lang/StringBuilder/append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n";
            case INT -> "invokevirtual java/lang/StringBuilder/append(I)Ljava/lang/StringBuilder;\n";
            case FLOAT -> "invokevirtual java/lang/StringBuilder/append(F)Ljava/lang/StringBuilder;\n";
            case BOOL -> "invokevirtual java/lang/StringBuilder/append(Z)Ljava/lang/StringBuilder;\n";
            default -> throw new AssertionError("Unexpected type in string concatenation: " + type);
        };
    }

    private char getCharType(EppType type) {
        switch (type) {
            case INT, BOOL:
                return 'i';
            case FLOAT:
                return 'f';
            case STRING:
                return 'a';
            default:
                throw new AssertionError("Unexpected ERROR type in assign");
        }
    }

    private String getCmpSuffix(String opCmp) {
        switch (opCmp) {
            case "==":
                return "eq";
            case "!=":
                return "ne";
            case ">":
                return "gt";
            case "<":
                return "lt";
            case ">=":
                return "ge";
            case "<=":
                return "le";
            default:
                throw new AssertionError("Unexpected comparation operation: " + opCmp);
        }
    }

    private String emitIntComparison(String opSuffix, int labelId) {
        // Genera el patrón estándar: deja 0 o 1 en la pila
        return """
                if_icmp%s ICMP_TRUE%d
                    iconst_0
                    goto ICMP_END%d

                ICMP_TRUE%d:
                    iconst_1

                ICMP_END%d:
                """.formatted(
                opSuffix,
                labelId,
                labelId,
                labelId,
                labelId);
    }

    private String emitFloatComparison(String opSuffix, int labelId) {
        return """
                fcmpl
                if%s FCMP_TRUE%d
                    iconst_0
                    goto FCMP_END%d

                FCMP_TRUE%d:
                    iconst_1

                FCMP_END%d:
                """.formatted(
                opSuffix,
                labelId,
                labelId,
                labelId,
                labelId);
    }

    private String emitBoolComparison(String opSuffix, int labelId) {
        return """
                if_icmp%s BCMP_TRUE%d
                    iconst_0
                    goto BCMP_END%d

                BCMP_TRUE%d:
                    iconst_1

                BCMP_END%d:
                """.formatted(
                opSuffix, // "eq" o "ne"
                labelId, // TRUE label
                labelId, // END jump
                labelId, // TRUE block
                labelId // END block
        );
    }
}

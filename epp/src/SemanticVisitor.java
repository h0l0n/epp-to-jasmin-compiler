import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import javax.print.attribute.SetOfIntegerSyntax;

import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.CharStream;

public class SemanticVisitor extends eppParserBaseVisitor<String> {
    private final CharStream _input;
    private final SymbolTable _table;
    private final Map<ParseTree, EppType> _types = new IdentityHashMap<>();
    private List<EppSemanticError> _errors = new ArrayList<>();
    private int _nextLocalSlot = 0;
    private int _nextLabelNumber = 0;

    SemanticVisitor(CharStream input, SymbolTable table) {
        this._input = input;
        this._table = table;
    }

    @Override
    public String visitPrograma(eppParser.ProgramaContext ctx) {
        return visitChildren(ctx);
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
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, opText, leftType, rightType));
            return "";
        }

        EppType type = leftType;

        // Por ahora no se permite STRING en comparaciones
        if (type == EppType.STRING || type == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, opText, leftType, rightType));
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
                            ctx.getStart().getLine(), 0, opText, leftType, rightType));
                    return "";
                }
                code += emitBoolComparison(suffix, labelId);
            }
            default -> throw new AssertionError("Unexpected type in comparison: " + type);
        }
        System.out.println(code);
        return code;
    }

    // -------- EXPRESION ------------

    @Override
    public String visitMas(eppParser.MasContext ctx) {
        String leftCode = visit(ctx.expresion());
        String rightCode = visit(ctx.termino());

        EppType leftType = getType(ctx.expresion());
        EppType rightType = getType(ctx.termino());

        if (leftType == EppType.ERROR || rightType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // TODO: permitir operaciones entre enteros y flotantes
        if (leftType != rightType) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "+", leftType, rightType));
            return "";
        }

        EppType type = leftType; // cualquier sirve pues son el mismo
        setType(ctx, type);

        // TODO: HACER CONCATENACION POSIBLE
        // operacion no disponible para cadenas o booleanos
        if (type == EppType.STRING || type == EppType.BOOL) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "+", leftType, rightType));
        }

        char tchar = getCharType(type);

        return """
                %s
                %s
                %cadd
                """.formatted(leftCode, rightCode, tchar);
    }

    @Override
    public String visitMenos(eppParser.MenosContext ctx) {
        String leftCode = visit(ctx.expresion());
        String rightCode = visit(ctx.termino());

        EppType leftType = getType(ctx.expresion());
        EppType rightType = getType(ctx.termino());

        if (leftType == EppType.ERROR || rightType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // TODO: permitir operaciones entre enteros y flotantes
        if (leftType != rightType) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "-", leftType, rightType));
            return "";
        }

        EppType type = leftType; // cualquier sirve pues son el mismo
        setType(ctx, type);

        // operacion no disponible para cadenas o booleanos
        if (!(type == EppType.INT || type == EppType.FLOAT)) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "-", leftType, rightType));
        }

        char tchar = getCharType(type);

        return """
                %s
                %s
                %csub
                """.formatted(leftCode, rightCode, tchar);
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

        if (leftType == EppType.ERROR || rightType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // TODO: permitir operaciones entre enteros y flotantes
        if (leftType != rightType) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "*", leftType, rightType));
            return "";
        }

        EppType type = leftType; // cualquier sirve pues son el mismo
        setType(ctx, type);

        // operacion no disponible para cadenas o booleanos
        if (!(type == EppType.INT || type == EppType.FLOAT)) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "*", leftType, rightType));
        }

        char tchar = getCharType(type);

        return """
                %s
                %s
                %cmul
                """.formatted(leftCode, rightCode, tchar);

    }

    @Override
    public String visitDivision(eppParser.DivisionContext ctx) {
        String leftCode = visit(ctx.termino());
        String rightCode = visit(ctx.factor());

        EppType leftType = getType(ctx.termino());
        EppType rightType = getType(ctx.factor());

        if (leftType == EppType.ERROR || rightType == EppType.ERROR) {
            setType(ctx, EppType.ERROR);
            return "";
        }

        // TODO: permitir operaciones entre enteros y flotantes
        if (leftType != rightType) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "/", leftType, rightType));
            return "";
        }

        EppType type = leftType; // cualquier sirve pues son el mismo
        setType(ctx, type);

        // operacion no disponible para cadenas o booleanos
        if (!(type == EppType.INT || type == EppType.FLOAT)) {
            setType(ctx, EppType.ERROR);
            this._errors.add(new OperationTypeError(
                    ctx.getStart().getLine(), 0, "/", leftType, rightType));
        }

        char tchar = getCharType(type);

        return """
                %s
                %s
                %cdiv
                """.formatted(leftCode, rightCode, tchar);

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
                this._errors.add(new UndefinedSymbolError(
                        ctx.getStart().getLine(), 0, name));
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

        Symbol symbol = new Symbol(name, exprType, this._nextLocalSlot);
        this._nextLocalSlot++; // todo: quiero que ERROR este dentro de las

        boolean redeclared = !this._table.define(symbol);
        if (redeclared) {
            this._errors.add(new SymbolRedeclarationError(ctx.getStart().getLine(), 0, symbol));
            setType(ctx, EppType.ERROR);
            return "";
        }

        if (exprType == EppType.ERROR) {
            this._errors.add(new SymbolTypeError(ctx.getStart().getLine(), 0, symbol));
            return "";
        }

        char tchar = getCharType(exprType);
        System.out.println("""
                %s
                %cstore %d \t ; %s
                """.formatted(code, tchar, symbol.pos(), symbol.name()));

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
            this._errors.add(new UndefinedSymbolError(
                    ctx.getStart().getLine(),
                    0,
                    name));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // comprobamos si la expresion da error
        if (exprType == EppType.ERROR) {
            this._errors.add(new SymbolTypeError(ctx.getStart().getLine(), 0, symbol));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // comprobamos la compatibilidad de tipos
        if (symbol.type() != exprType) {
            this._errors.add(
                    new IncompatibleTypesError(
                            ctx.getStart().getLine(),
                            0,
                            symbol,
                            exprType));
            setType(ctx, EppType.ERROR);
            return "";
        }

        // la variable esta definida, no ha dado error y es del mismo tipo que el
        // simbolo
        setType(ctx, exprType);

        char tchar = getCharType(exprType);
        System.out.println("""
                %s
                %cstore %d \t ; %s
                """.formatted(code, tchar, symbol.pos(), symbol.name()));
        return """
                %s
                %cstore %d \t ; %s
                """.formatted(code, tchar, symbol.pos(), symbol.name());
    }

    @Override
    public String visitLiteral(eppParser.LiteralContext ctx) {
        EppType type;
        if (ctx.BOOLEANO() != null)
            type = EppType.BOOL;
        else if (ctx.CADENA() != null)
            type = EppType.STRING;
        else if (ctx.ENTERO() != null)
            type = EppType.INT;
        else if (ctx.FLOTANTE() != null)
            type = EppType.FLOAT;
        else {
            setType(ctx, EppType.ERROR);
            // todo: calculate column
            this._errors.add(new LiteralTypeError(ctx.getStart().getLine(), 0, ctx.getText()));
            return "";
        }
        setType(ctx, type);
        return "ldc " + ctx.getText();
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

    // FUNCIONES DE UTILIDAD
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
                // return "ge";
            case "<=":
                // return "le";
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

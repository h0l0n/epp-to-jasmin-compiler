import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.misc.Interval;

public class MyCsvVisitor extends csvBaseVisitor<String> {
    private final CharStream input;
    List<String> columns = new ArrayList<>();
    List<SemanticError> errores = new ArrayList<>();

    public MyCsvVisitor(CharStream input) {
        this.input = input;
    }

    @Override
    public String visitStructure(csvParser.StructureContext ctx) {
        String fileContent = ctx.getText();
        if (!fileContent.isEmpty()) // opcion a hacer input.size() == 0
            return visitChildren(ctx);

        errores.add(new EmptyFileError(0, 0));
        return "";
    }

    // -------------- BAR FILES ----------------
    @Override
    public String visitBar_file(csvParser.Bar_fileContext ctx) {
        visit(ctx.bar_header()); // visita el header y crea la lista
        return "[ " + visit(ctx.bar_content()) + " ]";
    }

    @Override
    public String visitBar_header(csvParser.Bar_headerContext ctx) {
        char separator = ctx.bar_line().BAR(0).getText().charAt(0);
        handlerHeader(ctx, ctx.bar_line().field(), separator);
        return "";
    }

    @Override
    public String visitBar_content(csvParser.Bar_contentContext ctx) {
        return joinLines(ctx.bar_line(), this::visitBar_line);

    }

    @Override
    public String visitBar_line(csvParser.Bar_lineContext ctx) {
        boolean isHeader = ctx.getParent() instanceof csvParser.Bar_headerContext;
        return formatLine(ctx.field(), ctx, isHeader);
    }

    // -------------- COMMA FILES ----------------
    @Override
    public String visitComma_file(csvParser.Comma_fileContext ctx) {
        visit(ctx.comma_header()); // visita el header y crea la lista
        return "[ " + visit(ctx.comma_content()) + " ]";
    }

    @Override
    public String visitComma_header(csvParser.Comma_headerContext ctx) {
        char separator = ctx.comma_line().COMMA(0).getText().charAt(0);
        handlerHeader(ctx, ctx.comma_line().field(), separator);
        return "";
    }

    @Override
    public String visitComma_content(csvParser.Comma_contentContext ctx) {
        return joinLines(ctx.comma_line(), this::visitComma_line);

    }

    @Override
    public String visitComma_line(csvParser.Comma_lineContext ctx) {
        boolean isHeader = ctx.getParent() instanceof csvParser.Comma_headerContext;
        return formatLine(ctx.field(), ctx, isHeader);
    }

    // -------------- SEMI FILES ----------------
    @Override
    public String visitSemi_file(csvParser.Semi_fileContext ctx) {
        visit(ctx.semi_header()); // visita el header y crea la lista
        return "[ " + visit(ctx.semi_content()) + " ]";
    }

    @Override
    public String visitSemi_header(csvParser.Semi_headerContext ctx) {
        char separator = ctx.semi_line().SEMICOLON(0).getText().charAt(0);
        handlerHeader(ctx, ctx.semi_line().field(), separator);
        return "";
    }

    @Override
    public String visitSemi_content(csvParser.Semi_contentContext ctx) {
        return joinLines(ctx.semi_line(), this::visitSemi_line);

    }

    @Override
    public String visitSemi_line(csvParser.Semi_lineContext ctx) {
        boolean isHeader = ctx.getParent() instanceof csvParser.Semi_headerContext;
        return formatLine(ctx.field(), ctx, isHeader);
    }

    // -------------- UTILITY FUNCTIONS ----------------

    private void handlerHeader(ParserRuleContext headerCtx, List<csvParser.FieldContext> fieldCtxs, char separator) {
        // texto original de la línea de header (sin salto de línea)
        String originalLine = getOriginalLine(headerCtx).stripTrailing(); // ya lo tienes

        // dividir por el separador y hacer trim de cada columna
        List<String> columns = new ArrayList<>();
        List<Integer> emptyColumns = new ArrayList<>();

        for (int i = 0; i < fieldCtxs.size(); i++) {
            csvParser.FieldContext fieldCtx = fieldCtxs.get(i);
            String colName = fieldCtx.getText().trim();
            // si existe, anadir error de duplicidad
            if (columns.contains(colName)) {
                errores.add(
                        new DuplicatedHeaderColumn(
                                headerCtx.getStart().getLine(),
                                indexOfNth(originalLine, separator, i),
                                originalLine));
            }

            columns.add(colName);
            if (colName.isEmpty()) {
                emptyColumns.add(i);
            }
        }

        // si hay vacías, registrar error
        if (!emptyColumns.isEmpty()) {

            // posición aproximada de esa columna en la línea
            int col = indexOfNth(originalLine, separator, emptyColumns.getFirst());

            errores.add(new EmptyHeaderColumnError(
                    headerCtx.getStart().getLine(),
                    col,
                    originalLine));
        }

        // guardar columnas para el resto del archivo
        this.columns = columns;
    }

    private <T> String joinLines(List<T> lineCtxs, Function<T, String> visitFn) {
        return lineCtxs.stream()
                .map(visitFn)
                .collect(Collectors.joining(",\n"));
    }

    private String formatLine(List<csvParser.FieldContext> fields, ParserRuleContext ctx, boolean isHeader) {
        if (isHeader)
            return "";

        if (fields.size() != columns.size()) {

            int line = ctx.getStart().getLine();
            String originalLine = getOriginalLine(ctx);

            int lastChar = originalLine.length() + 1;

            errores.add(
                    new WrongNumberOfFieldsError(
                            line,
                            lastChar,
                            columns.size(),
                            fields.size(),
                            originalLine));
            return "";
        }

        StringBuilder sb = new StringBuilder("{ ");

        for (int i = 0; i < columns.size(); i++) {
            if (i > 0) {
                sb.append(",\n  ");
            }
            sb.append(columns.get(i))
                    .append(": '")
                    .append(fields.get(i).getText().trim())
                    .append("'");
        }

        sb.append(" }");
        return sb.toString();
    }

    private String getOriginalLine(ParserRuleContext ctx) {
        return input.getText(
                new Interval(
                        ctx.getStart().getStartIndex(),
                        ctx.getStop().getStopIndex()));
    }

    private int indexOfNth(String text, char ch, int n) {
        if (n == 0)
            return 0;

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ch) {
                count++;
                if (count == n) {
                    return i;
                }
            }
        }

        return -1; // no existe la n-ésima aparición
    }

    public List<SemanticError> getErrores() {
        return errores;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.misc.Interval;

/**
 * Visitor que recorre el árbol sintáctico de un archivo CSV y genera su representación JSON.
 *
 * <p>Este visitor realiza simultáneamente dos tareas:
 * <ul>
 *   <li>Análisis semántico: valida la estructura del CSV y detecta errores</li>
 *   <li>Generación de código: construye la representación JSON del contenido</li>
 * </ul>
 *
 * <p>El visitor mantiene estado durante el recorrido:
 * <ul>
 *   <li>{@code columns}: nombres de las columnas extraídas del encabezado</li>
 *   <li>{@code errores}: lista acumulativa de errores semánticos detectados</li>
 *   <li>{@code input}: stream de caracteres para recuperar texto original (usado en reportes de error)</li>
 * </ul>
 */
public class MyCsvVisitor extends csvBaseVisitor<String> {
    /** Stream de caracteres del archivo fuente, usado para extraer líneas originales en reportes de error */
    private final CharStream input;

    /** Nombres de las columnas extraídas del encabezado, usadas como claves en los objetos JSON */
    List<String> columns = new ArrayList<>();

    /** Lista acumulativa de errores semánticos encontrados durante el análisis */
    List<CsvSemanticError> errores = new ArrayList<>();

    public MyCsvVisitor(CharStream input) {
        this.input = input;
    }

    /**
     * Visita la raíz del árbol sintáctico y valida que el archivo no esté vacío.
     *
     * <p>Esta es la primera validación semántica. Un archivo CSV válido debe contener
     * al menos un encabezado con columnas nombradas.</p>
     *
     * @param ctx Contexto del nodo structure (raíz del AST)
     * @return JSON del archivo completo, o cadena vacía si hay errores
     */
    @Override
    public String visitStructure(csvParser.StructureContext ctx) {
        String fileContent = ctx.getText();
        if (!fileContent.isEmpty())
            return visitChildren(ctx);

        errores.add(new EmptyFileError(0, 0));
        return "";
    }

    // -------------- BAR FILES (separador |) ----------------

    /**
     * Procesa un archivo CSV con separador de barra vertical (|).
     * Primero visita el encabezado para extraer nombres de columnas,
     * luego procesa el contenido y envuelve el resultado en un array JSON.
     */
    @Override
    public String visitBar_file(csvParser.Bar_fileContext ctx) {
        visit(ctx.bar_header()); // visita el header y pobla la lista de columnas
        return "[ " + visit(ctx.bar_content()) + " ]";
    }

    /**
     * Procesa el encabezado de un archivo con separador |.
     * Extrae el carácter separador y delega el procesamiento al manejador genérico.
     */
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

    /**
     * Valida y procesa el encabezado del CSV, extrayendo nombres de columnas.
     *
     * <p>Realiza dos validaciones semánticas:
     * <ul>
     *   <li>Detecta columnas con nombres vacíos</li>
     *   <li>Detecta nombres de columna duplicados</li>
     * </ul>
     *
     * <p>Nota: Se usa stripTrailing() en lugar de strip() para preservar espacios
     * al inicio de la línea, importantes para calcular correctamente la posición
     * de columnas en reportes de error.</p>
     *
     * @param headerCtx Contexto del nodo header
     * @param fieldCtxs Lista de contextos de campos del encabezado
     * @param separator Carácter separador utilizado en este archivo
     */
    private void handlerHeader(ParserRuleContext headerCtx, List<csvParser.FieldContext> fieldCtxs, char separator) {
        // stripTrailing() elimina espacios al final pero preserva los del inicio,
        // necesarios para calcular posiciones de columna correctamente
        String originalLine = getOriginalLine(headerCtx).stripTrailing();

        List<String> columns = new ArrayList<>();
        List<Integer> emptyColumns = new ArrayList<>();

        for (int i = 0; i < fieldCtxs.size(); i++) {
            csvParser.FieldContext fieldCtx = fieldCtxs.get(i);
            String colName = fieldCtx.getText().trim();

            // Verifica duplicidad ANTES de añadir a la lista
            // Esto permite detectar todas las columnas duplicadas, no solo la primera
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

        // Si hay columnas vacías, reporta solo la primera para evitar saturar con errores
        if (!emptyColumns.isEmpty()) {
            // Calcula la posición de la primera columna vacía
            int col = indexOfNth(originalLine, separator, emptyColumns.getFirst());

            errores.add(new EmptyHeaderColumnError(
                    headerCtx.getStart().getLine(),
                    col,
                    originalLine));
        }

        // Guarda las columnas como estado del visitor para validar filas posteriores
        this.columns = columns;
    }

    /**
     * Combina múltiples líneas de contenido en un array JSON.
     *
     * <p>Método genérico que aplica una función de visita a cada línea y
     * une los resultados con comas, generando un array JSON válido.</p>
     *
     * @param <T> Tipo del contexto de línea (bar_line, comma_line, etc.)
     * @param lineCtxs Lista de contextos de línea
     * @param visitFn Función para visitar cada línea
     * @return String con objetos JSON separados por comas
     */
    private <T> String joinLines(List<T> lineCtxs, Function<T, String> visitFn) {
        return lineCtxs.stream()
                .map(visitFn)
                .collect(Collectors.joining(",\n"));
    }

    /**
     * Formatea una línea del CSV como un objeto JSON o valida el encabezado.
     *
     * <p>Para líneas de datos, valida que el número de campos coincida con el
     * número de columnas definidas en el encabezado y genera un objeto JSON
     * asociando cada valor con su nombre de columna correspondiente.</p>
     *
     * <p>Para el encabezado, simplemente retorna cadena vacía ya que su procesamiento
     * se realiza en {@link #handlerHeader}.</p>
     *
     * @param fields Lista de campos de la línea
     * @param ctx Contexto del nodo de línea
     * @param isHeader true si esta línea es el encabezado
     * @return Objeto JSON si es línea válida, cadena vacía si es encabezado o hay error
     */
    private String formatLine(List<csvParser.FieldContext> fields, ParserRuleContext ctx, boolean isHeader) {
        if (isHeader)
            return "";

        // Validación: cada fila debe tener el mismo número de campos que columnas en el header
        if (fields.size() != columns.size()) {
            int line = ctx.getStart().getLine();
            String originalLine = getOriginalLine(ctx);

            // Señala el error al final de la línea, ya que no se puede determinar
            // exactamente qué campo falta o sobra sin más contexto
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

        // Genera objeto JSON: { columna1: 'valor1', columna2: 'valor2', ... }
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

    /**
     * Extrae el texto original de una línea desde el flujo de caracteres.
     *
     * <p>Este método es crucial para reportar errores con contexto, mostrando
     * al usuario exactamente qué línea contiene el problema.</p>
     *
     * @param ctx Contexto del nodo cuyo texto se quiere extraer
     * @return String con el contenido original de la línea
     */
    private String getOriginalLine(ParserRuleContext ctx) {
        return input.getText(
                new Interval(
                        ctx.getStart().getStartIndex(),
                        ctx.getStop().getStopIndex()));
    }

    /**
     * Encuentra la posición de la n-ésima aparición de un carácter en un string.
     *
     * <p>Este método se usa para calcular la posición exacta de una columna en
     * el texto original, contando los separadores para determinar en qué columna
     * ocurrió un error.</p>
     *
     * <p>Ejemplo: En "nombre;edad;ciudad", la 2ª aparición de ';' está en posición 10.</p>
     *
     * @param text Texto donde buscar
     * @param ch Carácter a buscar (típicamente el separador)
     * @param n Número de aparición a encontrar (0-indexed: 0 = antes del primer separador)
     * @return Posición de la n-ésima aparición, 0 si n=0, -1 si no existe
     */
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

    /**
     * Retorna la lista de errores semánticos detectados durante el análisis.
     *
     * @return Lista de errores acumulados (vacía si no hay errores)
     */
    public List<CsvSemanticError> getErrores() {
        return errores;
    }
}

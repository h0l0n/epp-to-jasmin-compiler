import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

/**
 * Punto de entrada principal del compilador CSV a JSON.
 *
 * <p>
 * Este programa lee un archivo CSV, lo analiza sintáctica y semánticamente,
 * y genera una representación JSON si no hay errores. Los errores semánticos
 * detectados se reportan con formato visual indicando la posición exacta.
 * </p>
 */
public class Main {
    /**
     * Procesa argumentos de línea de comandos y ejecuta la compilación.
     *
     * <p>
     * Uso: {@code java Main <archivo_entrada> [archivo_salida]}
     * </p>
     * <ul>
     * <li>Si solo se proporciona el archivo de entrada, la salida se guarda en
     * "defaultJson.txt"</li>
     * <li>Si se proporcionan ambos argumentos, la salida se guarda en el archivo
     * especificado</li>
     * </ul>
     *
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        String fileName = null;
        String destName = "defaultJson.txt";

        // Debería ser: if (args.length >= 1)
        if (args.length == 1) {
            fileName = args[0];
        } else if (args.length > 1) {
            fileName = args[0];
            destName = args[1];
        }

        if (fileName != null) {
            try {
                Result result = compile(fileName);
                if (result.errores().isEmpty()) {
                    createJsonFile(result.content(), Path.of(destName));
                } else {
                    result.errores()
                            .stream()
                            .forEach(error -> System.out.println(formatError(error)));
                }
            } catch (NoSuchFileException e) {
                System.out.println("\nFile not found\n");
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InvalidPathException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Compila un archivo CSV a su representación JSON.
     *
     * <p>
     * El proceso de compilación consta de las siguientes fases:
     * <ol>
     * <li>Análisis léxico: tokenización del archivo fuente</li>
     * <li>Análisis sintáctico: construcción del árbol sintáctico</li>
     * <li>Análisis semántico: validación de estructura y generación de JSON</li>
     * </ol>
     *
     * @param fileName Ruta del archivo CSV a compilar
     * @return Result conteniendo el JSON generado y lista de errores (si los hay)
     * @throws IOException Si hay problemas al leer el archivo
     */
    public static Result compile(String fileName) throws IOException {
        CharStream input = CharStreams.fromFileName(fileName);
        csvLexer lexer = new csvLexer(input);
        csvParser parser = new csvParser(new CommonTokenStream(lexer));

        ParseTree tree = parser.structure();
        MyCsvVisitor myVisitor = new MyCsvVisitor(input);

        return new Result(myVisitor.visit(tree), myVisitor.getErrores());
    }

    /**
     * Escribe el contenido JSON generado en un archivo.
     *
     * @param content     Contenido JSON a escribir
     * @param destination Ruta del archivo de destino
     */
    public static void createJsonFile(String content, Path destination) {
        try {
            Files.writeString(destination, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Formatea un error semántico para su presentación en consola.
     *
     * <p>
     * Utiliza pattern matching exhaustivo sobre la interfaz sellada
     * CsvSemanticError.
     * El compilador garantiza que todos los casos están cubiertos sin necesidad de
     * default.
     * </p>
     *
     * @param error Error semántico a formatear
     * @return String formateado con información del error y contexto visual
     */
    private static String formatError(CsvSemanticError error) {
        return switch (error) {

            case DuplicatedHeaderColumn err ->
                formatLineWithArrow(
                        "[Duplicated column] " + err.message(),
                        err.line(),
                        err.col(),
                        err.originalLine());

            case EmptyHeaderColumnError err ->
                formatLineWithArrow(
                        "[Empty header column] " + err.message(),
                        err.line(),
                        err.col(),
                        err.originalLine());

            case WrongNumberOfFieldsError err ->
                formatLineWithArrow(
                        "[Wrong number of fields] " + err.message(),
                        err.line(),
                        err.col(),
                        err.originalLine());

            case EmptyFileError err ->
                "[Empty file]" + err.message();

        };
    }

    /**
     * Genera una representación visual del error con una flecha apuntando a la
     * posición exacta.
     *
     * <p>
     * Ejemplo de salida:
     * 
     * <pre>
     * [Empty header column] Expected not empty columns in header
     * (Line 1, Col 7)
     * nombre;;edad
     *        ^
     * </pre>
     *
     * @param label        Etiqueta descriptiva del error
     * @param line         Número de línea (1-indexed)
     * @param col          Posición de columna (0-indexed)
     * @param originalLine Contenido original de la línea con el error
     * @return String formateado con indicador visual de posición
     */
    private static String formatLineWithArrow(String label, int line, int col, String originalLine) {
        // Genera espacios según la columna para alinear la flecha con el error
        String pointer = " ".repeat(Math.max(0, col)) + "^";

        return String.format(
                "%s\n(Line %d, Col %d)\n%s\n%s\n",
                label,
                line,
                col,
                originalLine,
                pointer);
    }

}

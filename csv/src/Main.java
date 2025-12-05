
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

public class Main {
    public static void main(String[] args) {
        String fileName = null;
        String destName = "defaultJson.txt";

        if (args.length == 0) {
            fileName = args[0];
        } else if (args.length >= 1) {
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

    public static Result compile(String fileName) throws IOException {
        CharStream input = CharStreams.fromFileName(fileName);
        csvLexer lexer = new csvLexer(input);
        csvParser parser = new csvParser(new CommonTokenStream(lexer));

        ParseTree tree = parser.structure();
        MyCsvVisitor myVisitor = new MyCsvVisitor(input);

        return new Result(myVisitor.visit(tree), myVisitor.getErrores());
    }

    public static void createJsonFile(String content, Path destination) {
        try {
            Files.writeString(destination, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String formatError(SemanticError error) {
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

    private static String formatLineWithArrow(String label, int line, int col, String originalLine) {
        // col es la posición EXACTA a marcar (0-based según tú)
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

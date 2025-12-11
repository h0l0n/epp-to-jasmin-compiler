import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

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
                EppSemanticResult result = compile(fileName);
                if (result.errores().isEmpty()) {
                    System.out.println(result.code());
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

    public static EppSemanticResult compile(String fileName) throws IOException {
        CharStream input = CharStreams.fromFileName(fileName);
        eppLexer lexer = new eppLexer(input);
        eppParser parser = new eppParser(new CommonTokenStream(lexer));

        ParseTree tree = parser.programa();
        SemanticVisitor myVisitor = new SemanticVisitor(input, new SymbolTable());
        String code = myVisitor.visit(tree);

        System.out.println(myVisitor.getSymbolTable().toString()); // !

        return new EppSemanticResult(code, myVisitor.getErrors());
    }

    public static void createJasminFile(String content, Path destination) {
        try {
            Files.writeString(destination, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String formatError(EppSemanticError error) {
        return switch (error) {
            case LiteralTypeError err -> formatLabeledError("Literal type error", err);
            case SymbolRedeclarationError err -> formatLabeledError("Symbol redeclaration", err);
            case UndefinedSymbolError err -> formatLabeledError("Undefined symbol", err);
            case SymbolTypeError err -> formatLabeledError("Symbol type mismatch", err);
            case IncompatibleTypesError err -> formatLabeledError("Incompatbile types error", err);
            case OperationTypeError err -> formatLabeledError("Operation Error types mismatch", err);
        };
    }

    /**
     * Formatea un error con una etiqueta y la información de posición.
     */
    private static String formatLabeledError(String label, EppSemanticError error) {
        return String.format(
                "line %d, col %d: [%s] %s",
                error.line(),
                error.col(),
                label,
                error.message());
    }

}

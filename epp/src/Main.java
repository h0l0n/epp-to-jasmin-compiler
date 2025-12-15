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
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";

    public static void main(String[] args) {

        String fileName = null;
        String destName = "defaultJson.txt";

        if (args.length == 0) {
            System.out.println("Usage: java Main <inputFile> [outputFile]");
            return;
        }

        fileName = args[0];

        if (args.length >= 2) {
            destName = args[1];
        }

        try {
            EppSemanticResult result = compile(fileName);
            if (result.errores().isEmpty()) {
                Path destPath = Path.of(destName);
                createJasminFile(result.code(), destPath, result.maxLocalSlots());
            } else {
                result.errores()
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

    public static EppSemanticResult compile(String fileName) throws IOException {
        CharStream input = CharStreams.fromFileName(fileName);
        eppLexer lexer = new eppLexer(input);
        eppParser parser = new eppParser(new CommonTokenStream(lexer));

        ParseTree tree = parser.programa();
        SemanticVisitor visitor = new SemanticVisitor(new SymbolTable());
        return new EppSemanticResult(visitor.visit(tree), visitor.getErrors(), visitor.getMaxLocalSlots());
    }

    public static void createJasminFile(String content, Path destination, int maxLocalSlots) {
        try {
            // Nombre de la clase = nombre del archivo sin extensión
            String fileName = destination.getFileName().toString();
            String className = fileName.endsWith(".j")
                    ? fileName.substring(0, fileName.length() - 2)
                    : fileName;

            String jasminCode = """
                    .class public %s
                    .super java/lang/Object

                    .method public <init>()V
                        aload_0
                        invokespecial java/lang/Object/<init>()V
                        return
                    .end method

                    .method public static main([Ljava/lang/String;)V
                        .limit stack 64
                        .limit locals %d

                    %s

                        return
                    .end method
                    """.formatted(className, maxLocalSlots, content);

            Files.writeString(destination, jasminCode, StandardCharsets.UTF_8);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String formatError(EppSemanticError error) {
        return switch (error) {
            case LiteralTypeError err ->
                formatSemanticError("Literal type error", err);

            case SymbolRedeclarationError err ->
                formatSemanticError("Symbol redeclaration", err);

            case UndefinedSymbolError err ->
                formatSemanticError("Undefined symbol", err);

            case IncompatibleTypesError err ->
                formatSemanticError("Incompatible types", err);

            case OperationTypeError err ->
                formatSemanticError("Invalid operation", err);
        };
    }

    private static String formatSemanticError(String label, EppSemanticError error) {
        String header = addStringColor("[Semantic Error]", RED);
        return String.format("""
                %s %s
                  ├─ Location : line %d, column %d
                  └─ Details  : %s
                """,
                header,
                label,
                error.line(),
                error.col(),
                error.message());
    }

    private static String addStringColor(String text, String color) {
        return "%s%s%s".formatted(color, text, RESET);
    }

}

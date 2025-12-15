// sealed da exahustividad en switches
public sealed interface EppSemanticError
        permits
        SymbolRedeclarationError,
        UndefinedSymbolError,
        LiteralTypeError,
        IncompatibleTypesError,
        OperationTypeError {

    int line();

    int col();

    String message();
}

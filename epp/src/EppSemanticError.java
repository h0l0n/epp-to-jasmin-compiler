// sealed da exahustividad en switches
public sealed interface EppSemanticError
        permits
        SymbolRedeclarationError,
        UndefinedSymbolError,
        SymbolTypeError,
        LiteralTypeError,
        IncompatibleTypesError,
        OperationTypeError {

    int line();

    int col();

    String message();
}

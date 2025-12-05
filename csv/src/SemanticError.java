// sealed da exahustividad en switches
public sealed interface SemanticError
        permits
        WrongNumberOfFieldsError,
        EmptyHeaderColumnError,
        EmptyFileError,
        DuplicatedHeaderColumn {

    int line();

    int col();

    String message();
}

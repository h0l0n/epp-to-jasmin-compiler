/**
 * Interfaz sellada que representa errores semánticos detectados durante el análisis de archivos CSV.
 *
 * <p>El uso de una interfaz sellada (sealed) permite al compilador garantizar exhaustividad
 * en expresiones switch/pattern matching, asegurando que todos los tipos de error sean manejados
 * explícitamente sin necesidad de un caso default.</p>
 *
 * <p>Todos los implementadores son records inmutables que encapsulan la información del error.</p>
 */
public sealed interface CsvSemanticError
        permits
        WrongNumberOfFieldsError,
        EmptyHeaderColumnError,
        EmptyFileError,
        DuplicatedHeaderColumn {

    /**
     * @return Número de línea donde ocurrió el error (1-indexed)
     */
    int line();

    /**
     * @return Posición de columna donde ocurrió el error (0-indexed)
     */
    int col();

    /**
     * @return Mensaje descriptivo del error
     */
    String message();
}

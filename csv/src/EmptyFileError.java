/**
 * Error semántico que indica que el archivo CSV está completamente vacío.
 *
 * <p>Un archivo CSV válido debe contener al menos un encabezado con columnas nombradas.
 * Este error se genera cuando el archivo no contiene ningún contenido procesable.</p>
 *
 * @param line Número de línea (siempre 0 para archivos vacíos)
 * @param col Posición de columna (siempre 0 para archivos vacíos)
 */
public record EmptyFileError(int line, int col) implements CsvSemanticError {

    @Override
    public String message() {
        return "Csv file is empty";
    }
}
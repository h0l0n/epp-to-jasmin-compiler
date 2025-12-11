/**
 * Error semántico que indica una inconsistencia en el número de campos de una fila.
 *
 * <p>Todas las filas de datos deben tener exactamente el mismo número de campos que
 * columnas definidas en el encabezado. Este error se genera cuando una fila tiene
 * más o menos campos de los esperados, indicando datos faltantes, campos extras
 * o un error en el uso de separadores.</p>
 *
 * @param line Número de línea donde ocurrió el error
 * @param col Posición al final de la línea (donde se detectó la inconsistencia)
 * @param expected Número de campos esperados (según el encabezado)
 * @param got Número de campos encontrados en la línea actual
 * @param originalLine Contenido completo de la línea problemática para contexto
 */
public record WrongNumberOfFieldsError(
        int line,
        int col,
        int expected,
        int got,
        String originalLine) implements CsvSemanticError {

    @Override
    public String message() {
        return "Expected " + expected + " fields but got " + got;
    }
}

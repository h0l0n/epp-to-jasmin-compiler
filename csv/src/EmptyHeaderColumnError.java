/**
 * Error semántico que indica que una o más columnas del encabezado están vacías.
 *
 * <p>Las columnas del encabezado deben tener nombres no vacíos, ya que estos nombres
 * se utilizan como claves en el JSON resultante. Una columna vacía haría imposible
 * referenciar los datos de esa columna.</p>
 *
 * @param line Número de línea donde se encuentra el encabezado
 * @param col Posición aproximada de la primera columna vacía encontrada
 * @param originalLine Contenido completo de la línea del encabezado para contexto
 */
public record EmptyHeaderColumnError(
        int line,
        int col,
        String originalLine) implements CsvSemanticError {

    @Override
    public String message() {
        return "Expected not empty columns in header";
    }
}

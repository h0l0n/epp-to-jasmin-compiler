/**
 * Error semántico que indica que el encabezado contiene nombres de columna duplicados.
 *
 * <p>Cada columna debe tener un nombre único, ya que el JSON resultante utiliza estos
 * nombres como claves de objeto. Las claves duplicadas en JSON son inválidas y causarían
 * ambigüedad al acceder a los datos.</p>
 *
 * @param line Número de línea donde se encuentra el encabezado
 * @param col Posición de la columna duplicada
 * @param originalLine Contenido completo de la línea del encabezado para contexto
 */
public record DuplicatedHeaderColumn(
        int line,
        int col,
        String originalLine) implements CsvSemanticError {

    @Override
    public String message() {
        return "Column names can't be duplicated";
    }
}

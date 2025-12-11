import java.util.List;

/**
 * Resultado de la compilación de un archivo CSV a JSON.
 *
 * <p>Este record encapsula tanto el contenido generado (JSON) como los errores
 * semánticos detectados durante el análisis. Si la lista de errores está vacía,
 * el contenido es válido y puede ser escrito a un archivo.</p>
 *
 * @param content JSON generado a partir del CSV, o cadena vacía si hay errores
 * @param errores Lista de errores semánticos encontrados durante el análisis
 */
public record Result(String content, List<CsvSemanticError> errores) {
}

import java.util.List;

public record Result(String content, List<SemanticError> errores) {
}

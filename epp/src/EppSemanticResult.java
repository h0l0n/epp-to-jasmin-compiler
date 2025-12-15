import java.util.List;

public record EppSemanticResult(String code, List<EppSemanticError> errores, int maxLocalSlots) {
}

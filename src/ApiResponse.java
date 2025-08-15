import java.util.Map;

public record ApiResponse(String base_code, Map<String, Double> conversion_rates) {
}

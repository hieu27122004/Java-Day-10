import java.util.Optional;

public class ConfigWithOptional {
    public static void main(String[] args) {
        Optional<String> endpoint = Optional.ofNullable(System.getenv("API_ENDPOINT")).or(() -> Optional.of("https://api.example.com"));
        Optional<Integer> timeout = Optional.ofNullable(System.getenv("API_TIMEOUT")).map(Integer::parseInt).or(() -> Optional.of(10));

        System.out.println("API endpoint: " + endpoint.get());
        System.out.println("API timeout: " + timeout.get() + "s");
    }
}

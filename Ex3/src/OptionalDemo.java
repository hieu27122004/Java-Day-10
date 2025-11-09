import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        String s = "xin chào";
        Optional<String> upper = Optional.ofNullable(s).map(String::toUpperCase);
        System.out.println("Uppercase: " + upper.orElse("NULL"));

        User user = new User(null, 17);
        ValidationResult result = Validator.validateUser(user);
        System.out.println("Validation errors: " + result.getErrorMessages());
    }

    static class User {
        String email;
        Integer age;
        User(String email, Integer age) {
            this.email = email;
            this.age = age;
        }
    }

    static class ValidationResult {
        private final String errorMessages;
        ValidationResult(String errorMessages) {
            this.errorMessages = errorMessages;
        }
        public String getErrorMessages() {
            return errorMessages;
        }
    }

    static class Validator {
        public static ValidationResult validateUser(User user) {
            StringBuilder errors = new StringBuilder();
            Optional.ofNullable(user.email).or(() -> {
                errors.append("Email is required. ");
                return Optional.empty();
            });
            Optional.ofNullable(user.age).filter(a -> a >= 18)
                    .or(() -> {
                        errors.append("User must be at least 18 years old. ");
                        return Optional.empty();
                    });
            return new ValidationResult(errors.toString());
        }
    }
}

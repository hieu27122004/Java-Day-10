package validation;

import model.UserInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserValidator {
    public static Optional<List<String>> validate(UserInfo user) {
        List<String> errors = new ArrayList<>();
        if (user.getUsername() == null || user.getUsername().isEmpty())
            errors.add("Username is required.");

        user.getEmail().ifPresentOrElse(
                email -> {
                    if (!email.matches(".+@.+\\..+"))
                        errors.add("Invalid email format.");
                },
                () -> errors.add("Email is required.")
        );

        user.getAge().ifPresentOrElse(
                age -> {
                    if (age < 18)
                        errors.add("User must be at least 18 years old.");
                },
                () -> errors.add("Age is required.")
        );

        return errors.isEmpty() ? Optional.empty() : Optional.of(errors);
    }
}

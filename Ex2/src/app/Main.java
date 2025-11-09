package app;

import config.AppConfig;
import model.UserInfo;
import util.OptionalUtils;
import validation.UserValidator;

import java.util.Optional;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        // Optional utilities demo
        Optional<String> maybeValue = OptionalUtils.ofNullable("Xin chào");
        System.out.println("Uppercase: " + OptionalUtils.mapIfPresent(maybeValue, String::toUpperCase).orElse("(empty)"));

        // Null-to-Optional refactor demo
        UserInfo user = new UserInfo("hieu", null, 17);

        // Validation framework
        Optional<java.util.List<String>> errors = UserValidator.validate(user);
        if (errors.isPresent()) {
            System.out.println("Validation errors: " + errors.get());
        } else {
            System.out.println("User is valid");
        }

        // Config system với Optional default
        Properties props = new Properties();
        props.setProperty("api.endpoint", "https://api.example.com");
        AppConfig config = new AppConfig(props);

        System.out.println("API endpoint: " + config.getWithDefault("api.endpoint", "http://localhost"));
        System.out.println("API timeout: " + config.getIntWithDefault("timeout", 10) + "s"); // Không có -> default 10
    }
}
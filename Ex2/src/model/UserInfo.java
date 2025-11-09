package model;

import java.util.Optional;

public class UserInfo {
    private final String username;
    private final Optional<String> email;   // Optional thay vì null
    private final Optional<Integer> age;

    public UserInfo(String username, String email, Integer age) {
        this.username = username;
        this.email = Optional.ofNullable(email);
        this.age = Optional.ofNullable(age);
    }

    public String getUsername() { return username; }
    public Optional<String> getEmail() { return email; }
    public Optional<Integer> getAge() { return age; }
}

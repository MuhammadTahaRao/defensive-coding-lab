package edu.lab.validation;

public class Registration {
    public String register(String name, String ageText, String email) {
        String validName = Validator.requireLength(name, 2, 50, "name");
        int age = Validator.parseIntInRange(ageText, 0, 120, "age");
        String validEmail = Validator.requireEmail(email, "email");
        return validName.toUpperCase() + " (" + age + ") <" + validEmail + ">";
    }
}
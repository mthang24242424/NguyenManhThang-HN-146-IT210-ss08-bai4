package com.example.bai4.validation;

import com.example.bai4.dto.RegisterRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, RegisterRequestDto> {

    @Override
    public boolean isValid(RegisterRequestDto dto, ConstraintValidatorContext context) {
        if (dto == null) {
            return false; // object null => không hợp lệ
        }
        String password = dto.getPassword();
        String confirmPassword = dto.getConfirmPassword();

        // tránh NullPointerException
        if (password == null || confirmPassword == null) {
            return false;
        }
        return password.equals(confirmPassword);
    }
}

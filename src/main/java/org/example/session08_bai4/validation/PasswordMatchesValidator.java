package org.example.session08_bai4.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.session08_bai4.model.RegistrationDTO;

public class PasswordMatchesValidator
        implements ConstraintValidator<PasswordMatches, RegistrationDTO> {

    @Override
    public boolean isValid(RegistrationDTO dto, ConstraintValidatorContext context) {
        if (dto == null) {
            return true;
        }

        if (dto.getPassword() == null || dto.getConfirmPassword() == null) {
            return false;
        }

        return dto.getPassword().equals(dto.getConfirmPassword());
    }
}

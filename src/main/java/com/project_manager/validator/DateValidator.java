package com.project_manager.validator;

import com.project_manager.model.entity.Project;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateValidator implements ConstraintValidator<ValidDate, Project> {

    @Override
    public boolean isValid(Project project, ConstraintValidatorContext context) {

        if (project.getStartDate() == null || project.getEndDate() == null) {
            return true;
        }

        boolean valid = !project.getEndDate().isBefore(project.getStartDate());

        if (!valid) {
            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải >= ngày bắt đầu")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
        }
        return valid;
    }
}

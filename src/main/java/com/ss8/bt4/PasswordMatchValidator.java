package com.ss8.bt4;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;
import java.util.Objects;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, Object> {
    private String passwordField;
    private String confirmPasswordField;

    @Override
    public void initialize(PasswordMatch constraintAnnotation) {
        this.passwordField = constraintAnnotation.passwordField();
        this.confirmPasswordField = constraintAnnotation.confirmPasswordField();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        try {
            // Lấy giá trị qua Reflection để đảm bảo tính tổng quát
            Object password = getFieldValue(value, passwordField);
            Object confirmPassword = getFieldValue(value, confirmPasswordField);

            // Chống bẫy NullPointerException bằng Objects.equals
            // Nếu cả 2 đều null, Objects.equals trả về true (hợp lệ về mặt so sánh)
            // Tuy nhiên, nên kết hợp @NotBlank ở từng field để bắt lỗi rỗng riêng biệt.
            return Objects.equals(password, confirmPassword);

        } catch (Exception e) {
            return false;
        }
    }

    private Object getFieldValue(Object object, String fieldName) throws Exception {
        Field field = object.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(object);
    }
}

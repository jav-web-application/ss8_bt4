package com.ss8.bt4;

@PasswordMatch(
        passwordField = "password",
        confirmPasswordField = "confirmPassword",
        message = "Mật khẩu và xác nhận mật khẩu phải giống nhau!"
)
public class RegisterDto {
    private String username;
    private String password;
    private String confirmPassword;


}
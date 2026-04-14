package org.example.session08_bai4.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.session08_bai4.validation.PasswordMatches;

@PasswordMatches
public class RegistrationDTO {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 8, message = "Mật khẩu phải có ít nhất 8 ký tự")
    private String password;

    @NotBlank(message = "Mật khẩu xác nhận không được để trống")
    private String confirmPassword;

    public String getPassword() { return password; }
    public String getConfirmPassword() { return confirmPassword; }
}

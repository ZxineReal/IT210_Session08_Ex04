## Phần 1 - Phân tích & Đề xuất đa giải pháp
### Input/Output:

### Input: 
- RegistrationDto chứa 3 trường: username, password, confirmPassword.
### Output:
- Hợp lệ → validation pass.
- Không hợp lệ → trả về lỗi rõ ràng: "Mật khẩu xác nhận không khớp".


### Hai giải pháp kỹ thuật:
### Giải pháp 1: Xử lý thủ công (If-else)
~~~
Java@PostMapping("/register")
public ResponseEntity<?> register(@RequestBody RegistrationDto dto) {
if (!dto.getPassword().equals(dto.getConfirmPassword())) {
return ResponseEntity.badRequest().body("Mật khẩu xác nhận không khớp");
}
// ... logic tiếp theo
}
~~~
### Giải pháp 2: Custom Validation ở cấp Class (Class-Level Annotation)

- Tạo annotation @PasswordMatches gắn trực tiếp lên class DTO.
- Logic validation được tách biệt hoàn toàn vào một ConstraintValidator.
## Phần 2 - So sánh & Lựa chọn
| Tiêu chí | Giải pháp 1: If-else trong Controller/Service | Giải pháp 2: Custom Class-Level Annotation | Người thắng cuộc |
|----------|----------------------------------------------|--------------------------------------------|------------------|
| Số lượng boilerplate code | Rất ít (chỉ 3-5 dòng if) | Nhiều hơn (cần tạo Annotation + Validator) | Giải pháp 1 |
| Khả năng tái sử dụng | Rất kém (phải copy-paste code ở mọi nơi) | Rất cao (chỉ cần gắn `@PasswordMatches` lên DTO khác) | Giải pháp 2 |
| Separation of Concerns | Kém (validation lẫn với logic business) | Xuất sắc (validation tách biệt hoàn toàn) | Giải pháp 2 |
| Clean Code & Maintainability | Thấp | Cao | Giải pháp 2 |
| Xử lý lỗi & Response chuẩn | Thủ công, dễ thiếu sót | Tự động, trả về 400 Bad Request với lỗi rõ ràng | Giải pháp 2 |
| Dễ test | Dễ | Dễ hơn (test riêng Validator) | Giải pháp 2 |
| Tuân thủ Best Practice JSR 380 | Không | Đúng chuẩn | Giải pháp 2 |
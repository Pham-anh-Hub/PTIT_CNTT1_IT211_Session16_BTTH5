package session16_btth5.ptit_cntt1_it211_session16_btth5.model.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "Không để trống tên đăng nhập")
    private String username;
    @NotBlank(message = "Không để trống mật khẩu")
    private String password;
    @NotBlank(message = "Không để trống họ tên")
    private String fullname;

}

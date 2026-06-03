package session16_btth5.ptit_cntt1_it211_session16_btth5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.dto.RegisterRequest;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.entity.User;
import session16_btth5.ptit_cntt1_it211_session16_btth5.repository.UserRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User getRegister(RegisterRequest request){
        Optional<User> targetUser = userRepository.findUserByUsername(request.getUsername());

        // Kiểm tra nếu username đã tồn tại trong DB -> Ném ra ngoại lệ (ví dụ: IllegalArgumentException("Username đã tồn tại!")).
        if (targetUser.isPresent()){
            throw new IllegalArgumentException("Tên người dùng đã tồn tại");
        }

        // Nếu hợp lệ, khởi tạo một đối tượng Entity User mới.
        User newUser = new User(null, request.getUsername(), passwordEncoder.encode(request.getPassword()), request.getFullname(), "USER", true);
       return  userRepository.save(newUser);
    }
}

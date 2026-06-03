package session16_btth5.ptit_cntt1_it211_session16_btth5;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.entity.User;
import session16_btth5.ptit_cntt1_it211_session16_btth5.repository.UserRepository;
import session16_btth5.ptit_cntt1_it211_session16_btth5.service.UserDetailServiceCustom;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class PtitCntt1It211Session16Btth5Application {

    private final PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session16Btth5Application.class, args);
    }

//    @Bean
//    public CommandLineRunner runner(UserRepository userRepository, UserDetailServiceCustom serviceCustom){
//        return args -> {
//            List<User> users = new ArrayList<>(
//                    Arrays.asList(
//                            new User(null, "nguyenvana", passwordEncoder.encode("admin123"), "Nguyen Van A", "ADMIN", true),
//                            new User(null, "nguyenvanb", passwordEncoder.encode("123456"), "Nguyen Van B", "USER", true)
//                    )
//            );
//
//            userRepository.saveAll(users);
//        };
//    }

}

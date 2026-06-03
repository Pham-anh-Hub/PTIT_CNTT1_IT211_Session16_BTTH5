package session16_btth5.ptit_cntt1_it211_session16_btth5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.entity.User;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.entity.UserPrinciple;
import session16_btth5.ptit_cntt1_it211_session16_btth5.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailServiceCustom implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> targetUser = userRepository.findUserByUsername(username);

        if (targetUser.isEmpty()){
            throw new UsernameNotFoundException("Không tìm thấy tài khoản người dùng " + username);
        }
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + targetUser.get().getRole());
        System.out.println("authority: "+ authority);

        UserPrinciple userPrinciple = new UserPrinciple(targetUser.get(), List.of(authority));

        return userPrinciple;
    }
}

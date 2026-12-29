package com.hbu.library.security;

import com.hbu.library.domain.LoginUser;
import com.hbu.library.mapper.ReaderMapper;
import com.hbu.library.mapper.StaffMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * 读者用借阅证号登录，馆员用工号登录。
 */
@Service
public class LibraryUserDetailsService implements UserDetailsService {

    private final ReaderMapper readerMapper;
    private final StaffMapper staffMapper;

    public LibraryUserDetailsService(ReaderMapper readerMapper, StaffMapper staffMapper) {
        this.readerMapper = readerMapper;
        this.staffMapper = staffMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String loginName = username == null ? "" : username.trim();

        LoginUser staff = staffMapper.findByStaffNo(loginName);
        if (staff != null) {
            return new LoginUserDetails(staff);
        }

        LoginUser reader = readerMapper.findLoginUser(loginName);
        if (reader != null) {
            return new LoginUserDetails(reader);
        }

        throw new UsernameNotFoundException("账号不存在：" + loginName);
    }
}

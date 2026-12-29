package com.hbu.library.security;

import com.hbu.library.domain.LoginUser;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Spring Security 登录主体，包装读者/馆员账号。
 */
public class LoginUserDetails implements UserDetails {

    private final LoginUser user;

    public LoginUserDetails(LoginUser user) {
        this.user = user;
    }

    public Long getId() {
        return user.getId();
    }

    public String getDisplayName() {
        return user.getDisplayName();
    }

    public String getRole() {
        return user.getRole();
    }

    public boolean isReader() {
        return "READER".equals(user.getRole());
    }

    public String getRoleText() {
        if (isReader()) return "读者";
        return "ADMIN".equals(user.getRole()) ? "管理员" : "馆员";
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()));
    }

    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getLoginName();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return "ACTIVE".equals(user.getStatus());
    }
}

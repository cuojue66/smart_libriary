package com.hbu.library.domain;

/**
 * 登录用户（读者或馆员）。
 */
public class LoginUser {

    private Long id;
    private String loginName;
    private String displayName;
    private String passwordHash;
    private String role;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLoginName() { return loginName; }
    public void setLoginName(String loginName) { this.loginName = loginName; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.mes.common.dto;

import java.io.Serializable;
import java.util.List;

public class LoginResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String token;
    
    private Long userId;
    
    private String username;
    
    private String realName;
    
    private String email;
    
    private String phone;
    
    private List<String> roles;
    
    private List<SysMenuVO> menus;
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getRealName() {
        return realName;
    }
    
    public void setRealName(String realName) {
        this.realName = realName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public List<String> getRoles() {
        return roles;
    }
    
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
    
    public List<SysMenuVO> getMenus() {
        return menus;
    }
    
    public void setMenus(List<SysMenuVO> menus) {
        this.menus = menus;
    }
}

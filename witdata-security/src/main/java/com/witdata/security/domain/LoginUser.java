package com.witdata.security.domain;

import com.witdata.common.domain.entity.TUser;
import com.witdata.framework.domain.dto.UserDto;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginUser implements UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户唯一标识
     */
    private String token;

    /**
     * 用户登录时间，单位毫秒
     */
    private Long loginTime;

    /**
     * 过期时间
     */
    private Long expiresAt;

    /**
     * 登录IP地址
     */
    private String ipAddr;

    /**
     * 登录地点
     */
    private String loginLocation;

    /**
     * 权限集合
     */
    private Set<String> permissions;

    /**
     * 认证列表
     */
    private List<SimpleGrantedAuthority> authorities;

    /**
     * 用户信息
     */
    private UserDto userDto;

    /**
     * 角色集合
     */
    private Set<String> roles;

    public LoginUser(Long userId, Set<String> permissions, Set<String> roles, UserDto userDto) {
        authorities = new ArrayList<>();
        roles.forEach(i -> authorities.add(new SimpleGrantedAuthority(i)));
        this.roles = roles;
        this.userId = userId;
        this.permissions = permissions;
        this.userDto = userDto;
    }

    public LoginUser(Long userId, String ipAddr, Set<String> permissions, Set<String> roles, UserDto userDto) {
        authorities = new ArrayList<>();
        roles.forEach(i -> authorities.add(new SimpleGrantedAuthority(i)));
        this.roles = roles;
        this.userId = userId;
        this.ipAddr = ipAddr;
        this.permissions = permissions;
        this.userDto = userDto;
    }

    public Set<String> getRole(){
        if(CollectionUtils.isEmpty(authorities)) return null;
        return authorities.stream().map(SimpleGrantedAuthority::getAuthority).collect(Collectors.toSet());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return this.userDto.getPassword();
    }

    @Override
    public String getUsername() {
        if(ObjectUtils.isEmpty(userDto)) return null;
        return userDto.getUsername();
    }

    /**
     * 账号是否未过期，过期无法验证
     * @return true
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 指定用户是否解锁，锁定的用户无法进行身份验证
     * @return true
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 指示是否过期的用户的凭据（密码），过期的凭证防止认证
     * @return true
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 是否可用，禁用的用户不能身份验证
     * @return true
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}

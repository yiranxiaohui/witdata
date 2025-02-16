package com.witdata.common.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.RoleBaseService;
import com.witdata.common.base.service.UserBaseService;
import com.witdata.common.base.service.UserFollowBaseService;
import com.witdata.common.base.service.UserRoleBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.entity.TRole;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.domain.dto.UserDto;
import com.witdata.common.domain.entity.TUserFollow;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.UserMapper;
import com.witdata.common.service.FileService;
import com.witdata.common.util.PasswordUtils;
import com.witdata.common.service.UserService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserBaseService userBaseService;
    private final UserFollowBaseService userFollowBaseService;
    private final UserRoleBaseService userRoleBaseService;
    private final RoleBaseService roleBaseService;
    private final IdUtils idUtils;
    private final FileService fileService;

    @Override
    public UserDto getUserDtoByUsername(String username) {
        TUser tUser = userBaseService.getOne(new QueryWrapper().eq("username", username));
        UserDto userDto = UserMapper.INSTANCE.toUserDto(tUser);
        userDto.setRoleCode("NULL");
        boolean exists = userRoleBaseService.exists(new QueryWrapper().eq("user_id", tUser.getId()));
        if (exists){
            Long roleId = userRoleBaseService.getOne(new QueryWrapper().eq("user_id",tUser.getId())).getRoleId();
            userDto.setRoleCode(roleBaseService.getById(roleId).getCode()); ;
        }
        return userDto;
    }

    @Override
    public UserDto getUserInfoById(Long userId) {
        if (ObjectUtils.isEmpty(userId)) throw new GlobalException(Status.USERIDNOTFOUND);
        TUser tUser = userBaseService.getById(userId);
        UserDto userDto = UserMapper.INSTANCE.toUserDto(tUser);
        userDto.setRoleCode("NULL");
        boolean exists = userRoleBaseService.exists(new QueryWrapper().eq("user_id", userId));
        if (exists){
            Long roleId = userRoleBaseService.getOne(new QueryWrapper().eq("user_id",userId)).getRoleId();
            userDto.setRoleCode(roleBaseService.getById(roleId).getCode()); ;
        }
        return userDto;
    }

    @Override
    public UserVo getUserVoById(Long userId) {
        if (ObjectUtils.isEmpty(userId)) throw new GlobalException(Status.USERIDNOTFOUND);
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserVo(tUser);
    }

    @Override
    public List<UserVo> getUserList() {
        List<TUser> tUserList = userBaseService.list();
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

    @Override
    public List<UserVo> getUserListBySleep() {
        List<TUser> tUserList = userBaseService.list();
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

    @Override
    public List<UserVo> searchUserList(String keyword) {
        Long userId = idUtils.getUserIdByRequest();
        QueryWrapper queryWrapper = new QueryWrapper().notIn("id", userId);
        if (StringUtils.hasText(keyword)) {
            queryWrapper.like("nickname", keyword);
        }
        List<TUser> tUserList = userBaseService.list(queryWrapper);
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

    @Override
    public void follow(Long followeeId) {
        if (ObjectUtils.isEmpty(followeeId)) throw new GlobalException(Status.PARAMERROR);
        Long userId = idUtils.getUserIdByRequest();
        if (followeeId.equals(userId)) throw new GlobalException(Status.USERFOLLOWEMYRROR);
        if (userFollowBaseService.exists(new QueryWrapper().eq("followee_id", followeeId))) throw new GlobalException(Status.USERFOLLOWISEXIST);
        TUserFollow tUserFollow = TUserFollow.builder()
                .id(IdUtils.createId())
                .userId(userId).followeeId(followeeId).build();
        boolean save = userFollowBaseService.save(tUserFollow);
        if (!save) throw new GlobalException(Status.USERFOLLOWERROR);
    }

    @Override
    public List<UserDto> getUserInfoList() {
        List<TUser> tUserList = userBaseService.list();
        return UserMapper.INSTANCE.toUserDtoList(tUserList);
    }

    @Override
    @Transactional
    public void deleteUserByUserId(Long userId) {
        userBaseService.removeById(userId);
    }

    @Override
    public void editUserPasswordByUserId(UserDto userDto) {
        TUser tUser = UserMapper.INSTANCE.toTUser(userDto);
        String encodePassword = PasswordUtils.encode(userDto.getPassword());
        tUser.setPassword(encodePassword);
        userBaseService.updateById(tUser);
    }

    @Override
    public void editUserInfoByUserId(UserDto userDto) {
        TUser tUser = UserMapper.INSTANCE.toTUser(userDto);
        userBaseService.updateById(tUser);
    }

    @Override
    public void uploadAvatar(MultipartFile avatar) {
        Long userId = idUtils.getUserIdByRequest();
        String url = fileService.uploadAvatar(avatar, userId);
        userBaseService.updateById(TUser.builder().id(userId).avatar(url).build());
    }
}

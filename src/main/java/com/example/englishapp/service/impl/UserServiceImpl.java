package com.example.englishapp.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.englishapp.common.BizException;
import com.example.englishapp.domain.po.User;
import com.example.englishapp.domain.vo.SatokenVO;
import com.example.englishapp.mapper.UserMapper;
import com.example.englishapp.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    @Override
    public SatokenVO login(String username, String password) {
        User one = this.lambdaQuery()
                .eq(User::getUsername, username)
                .eq(User::getPassword, SecureUtil.md5(password))
                .one();
        if (one == null) {
            throw BizException.of("用户名或密码错误");
        }
        StpUtil.login(one.getId());
        SatokenVO satokenVO = new SatokenVO();
        satokenVO.setSatoken(StpUtil.getTokenValue());
        return satokenVO;
    }

    @Override
    public SatokenVO register(String username, String password) {
        User existingUser = this.lambdaQuery()
                .eq(User::getUsername, username)
                .one();
        if (existingUser != null) {
            throw BizException.of("用户名已存在");
        }
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(SecureUtil.md5(password));
        this.save(newUser);
        StpUtil.login(newUser.getId());
        SatokenVO satokenVO = new SatokenVO();
        satokenVO.setSatoken(StpUtil.getTokenValue());
        return satokenVO;
    }
}

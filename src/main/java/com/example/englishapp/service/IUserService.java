package com.example.englishapp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.englishapp.domain.po.User;
import com.example.englishapp.domain.vo.SatokenVO;

public interface IUserService extends IService<User> {
    SatokenVO login(String username, String password);

    SatokenVO register(String username, String password);
}

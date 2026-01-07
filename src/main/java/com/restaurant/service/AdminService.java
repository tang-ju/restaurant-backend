package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.Admin;

public interface AdminService extends IService<Admin> {

    Admin login(String username, String password);

    Admin getAdminById(Long id);

}
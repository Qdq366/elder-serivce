package com.ruoyi.manage.domain;

import com.ruoyi.common.core.domain.entity.SysRole;
import lombok.Data;

import java.util.List;

@Data
public class ESysUser {
    private Long userId;
    private String nickName;
    private String phonenumber;
    private String sex;

    private List<ESysRole> roles;  // 1:N
}

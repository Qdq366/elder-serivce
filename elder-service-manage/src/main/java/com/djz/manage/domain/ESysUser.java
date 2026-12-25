package com.djz.manage.domain;

import com.djz.common.core.domain.entity.SysRole;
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

package com.djz.manage.domain.vo;


import com.djz.manage.domain.ElderInfo;
import com.djz.manage.domain.ESysRole;
import com.djz.manage.domain.ESysUser;
import lombok.Data;

import java.util.List;

@Data
public class ElderInfoVo extends ElderInfo {

    /** 对应 sys_user 表 */
    private ESysUser sysUser;

}

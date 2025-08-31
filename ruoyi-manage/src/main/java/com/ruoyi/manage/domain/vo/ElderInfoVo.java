package com.ruoyi.manage.domain.vo;


import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.domain.ESysRole;
import com.ruoyi.manage.domain.ESysUser;
import lombok.Data;

import java.util.List;

@Data
public class ElderInfoVo extends ElderInfo {

    /** 对应 sys_user 表 */
    private ESysUser sysUser;

}

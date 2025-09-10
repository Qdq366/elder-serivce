package com.ruoyi.manage.domain.vo;
import com.ruoyi.manage.domain.ElderContact;

import com.ruoyi.manage.domain.ElderUser;
import com.ruoyi.manage.domain.FamilyUser;
import lombok.Data;

@Data
public class ElderContactVo extends ElderContact {

    private ElderUser elderUser;

    private FamilyUser familyUser;

    //  平铺字段，用于搜索
    private String familyUserNickName;

}

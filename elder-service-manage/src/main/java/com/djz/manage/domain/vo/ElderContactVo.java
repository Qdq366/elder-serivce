package com.djz.manage.domain.vo;
import com.djz.manage.domain.ElderContact;

import com.djz.manage.domain.ElderUser;
import com.djz.manage.domain.FamilyUser;
import lombok.Data;

@Data
public class ElderContactVo extends ElderContact {

    private ElderUser elderUser;

    private FamilyUser familyUser;

    //  平铺字段，用于搜索
    private String familyUserNickName;

}

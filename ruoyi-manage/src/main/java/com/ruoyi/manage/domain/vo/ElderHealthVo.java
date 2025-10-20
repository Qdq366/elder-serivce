package com.ruoyi.manage.domain.vo;

import com.ruoyi.manage.domain.ElderHealth;
import com.ruoyi.manage.domain.ElderUser;
import lombok.Data;

@Data
public class ElderHealthVo extends ElderHealth {

    private ElderUser elderUser;

}

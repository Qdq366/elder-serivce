package com.djz.manage.domain.vo;

import com.djz.manage.domain.ElderHealth;
import com.djz.manage.domain.ElderUser;
import lombok.Data;

@Data
public class ElderHealthVo extends ElderHealth {

    private ElderUser elderUser;

}

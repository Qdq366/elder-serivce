package com.ruoyi.manage.domain.vo;

import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.domain.ElderUser;
import com.ruoyi.manage.domain.ServiceItem;
import com.ruoyi.manage.domain.ServiceReserve;
import lombok.Data;

import java.util.List;

@Data
public class ServiceReserveVo extends ServiceReserve {

    private ElderUser elderUser;

    private List<ServiceItem> serviceItem;

    private ElderInfo elderInfo;

    private String nickName;

    private String ItemName;

}

package com.djz.manage.domain.vo;

import com.djz.manage.domain.*;
import lombok.Data;

import java.util.List;

@Data
public class ServiceReserveVo extends ServiceReserve {

    private ElderUser elderUser;

    private DispUser dispUser;

    private List<ServiceItem> serviceItem;

    private ElderInfo elderInfo;

    private String nickName;

    private String ItemName;

}

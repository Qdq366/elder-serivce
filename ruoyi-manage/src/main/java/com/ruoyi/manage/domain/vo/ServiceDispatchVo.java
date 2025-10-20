package com.ruoyi.manage.domain.vo;

import com.ruoyi.manage.domain.ServiceDispatch;
import com.ruoyi.manage.domain.ServiceEvaluation;
import com.ruoyi.manage.domain.ServiceExecution;
import com.ruoyi.manage.domain.ServiceReserve;
import lombok.Data;

import java.util.List;

@Data
public class ServiceDispatchVo extends  ServiceDispatch{

    private List<ServiceDispatch> serviceDispatchList;

    private ServiceReserveVo serviceReserveVo;

    private ServiceExecution serviceExecution;

    private ServiceEvaluation serviceEvaluation;
}

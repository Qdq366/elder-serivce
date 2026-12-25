package com.djz.manage.domain.vo;

import com.djz.manage.domain.ServiceDispatch;
import com.djz.manage.domain.ServiceEvaluation;
import com.djz.manage.domain.ServiceExecution;
import com.djz.manage.domain.ServiceReserve;
import lombok.Data;

import java.util.List;

@Data
public class ServiceDispatchVo extends  ServiceDispatch{

    private List<ServiceDispatch> serviceDispatchList;

    private ServiceReserveVo serviceReserveVo;

    private ServiceExecution serviceExecution;

    private ServiceEvaluation serviceEvaluation;
}

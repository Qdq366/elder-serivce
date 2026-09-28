package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.ServiceReserve;
import com.ruoyi.manage.domain.vo.ServiceReserveVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 服务预约申请与记录Mapper接口
 * 
 * @author 丁家政
 * @date 2025-09-05
 *
 */
@Mapper
public interface ServiceReserveMapper 
{
    /**
     * 查询服务预约申请与记录
     * 
     * @param id 服务预约申请与记录主键
     * @return 服务预约申请与记录
     */
    public ServiceReserve selectServiceReserveById(Long id);

    /**
     * 查询服务预约申请与记录列表
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 服务预约申请与记录集合
     */
    public List<ServiceReserve> selectServiceReserveList(ServiceReserve serviceReserve);

    /**
     * 新增服务预约申请与记录
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 结果
     */
    public int insertServiceReserve(ServiceReserve serviceReserve);

    /**
     * 修改服务预约申请与记录
     * 
     * @param serviceReserve 服务预约申请与记录
     * @return 结果
     */
    public int updateServiceReserve(ServiceReserve serviceReserve);

    /**
     * 删除服务预约申请与记录
     * 
     * @param id 服务预约申请与记录主键
     * @return 结果
     */
    public int deleteServiceReserveById(Long id);

    /**
     * 批量删除服务预约申请与记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServiceReserveByIds(Long[] ids);


    public List<ServiceReserveVo> selectServiceReserveVoList(ServiceReserveVo serviceReserve);




}

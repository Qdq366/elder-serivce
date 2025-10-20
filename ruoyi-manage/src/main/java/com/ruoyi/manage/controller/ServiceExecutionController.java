package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.manage.domain.ServiceExecution;
import com.ruoyi.manage.service.IServiceExecutionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 服务人员填写的服务执行详情Controller
 * 
 * @author 丁家政
 * @date 2025-10-17
 */
@RestController
@RequestMapping("/manage/execution")
public class ServiceExecutionController extends BaseController
{
    @Autowired
    private IServiceExecutionService serviceExecutionService;

    /**
     * 查询服务人员填写的服务执行详情列表
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:list')")
    @GetMapping("/list")
    public TableDataInfo list(ServiceExecution serviceExecution)
    {
        startPage();
        List<ServiceExecution> list = serviceExecutionService.selectServiceExecutionList(serviceExecution);
        return getDataTable(list);
    }

    /**
     * 导出服务人员填写的服务执行详情列表
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:export')")
    @Log(title = "服务人员填写的服务执行详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceExecution serviceExecution)
    {
        List<ServiceExecution> list = serviceExecutionService.selectServiceExecutionList(serviceExecution);
        ExcelUtil<ServiceExecution> util = new ExcelUtil<ServiceExecution>(ServiceExecution.class);
        util.exportExcel(response, list, "服务人员填写的服务执行详情数据");
    }

    /**
     * 获取服务人员填写的服务执行详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceExecutionService.selectServiceExecutionById(id));
    }

    /**
     * 新增服务人员填写的服务执行详情
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:add')")
    @Log(title = "服务人员填写的服务执行详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceExecution serviceExecution)
    {
        return toAjax(serviceExecutionService.insertServiceExecution(serviceExecution));
    }

    /**
     * 修改服务人员填写的服务执行详情
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:edit')")
    @Log(title = "服务人员填写的服务执行详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceExecution serviceExecution)
    {
        return toAjax(serviceExecutionService.updateServiceExecution(serviceExecution));
    }

    /**
     * 删除服务人员填写的服务执行详情
     */
    @PreAuthorize("@ss.hasPermi('manage:execution:remove')")
    @Log(title = "服务人员填写的服务执行详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceExecutionService.deleteServiceExecutionByIds(ids));
    }
}

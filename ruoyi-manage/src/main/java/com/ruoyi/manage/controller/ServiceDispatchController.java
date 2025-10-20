package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.manage.domain.ServiceUser;
import com.ruoyi.manage.domain.vo.ServiceDispatchVo;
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
import com.ruoyi.manage.domain.ServiceDispatch;
import com.ruoyi.manage.service.IServiceDispatchService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 服务人员的派单与分发Controller
 * 
 * @author 丁家政
 * @date 2025-10-15
 */
@RestController
@RequestMapping("/manage/dispatch")
public class ServiceDispatchController extends BaseController
{
    @Autowired
    private IServiceDispatchService serviceDispatchService;

    /**
     * 查询服务人员的派单与分发列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:dispatch:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(ServiceDispatchVo serviceDispatchVo)
    {
        startPage();
        List<ServiceDispatchVo> volist = serviceDispatchService.selectServiceDispatchVoList(serviceDispatchVo);
        return getDataTable(volist);
    }

    /**
     * 导出服务人员的派单与分发列表
     */
    @PreAuthorize("@ss.hasPermi('manage:dispatch:export')")
    @Log(title = "服务人员的派单与分发", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceDispatch serviceDispatch)
    {
        List<ServiceDispatch> list = serviceDispatchService.selectServiceDispatchList(serviceDispatch);
        ExcelUtil<ServiceDispatch> util = new ExcelUtil<ServiceDispatch>(ServiceDispatch.class);
        util.exportExcel(response, list, "服务人员的派单与分发数据");
    }

    /**
     * 获取服务人员的派单与分发详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:dispatch:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceDispatchService.selectServiceDispatchById(id));
    }

    /**
     * 新增服务人员的派单与分发
     */
    @PreAuthorize("@ss.hasPermi('manage:dispatch:add')")
    @Log(title = "服务人员的派单与分发", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceDispatch serviceDispatch)
    {
        return toAjax(serviceDispatchService.insertServiceDispatch(serviceDispatch));
    }

    /**
     * 修改服务人员的派单与分发
     */
    @PreAuthorize("@ss.hasPermi('manage:dispatch:edit')")
    @Log(title = "服务人员的派单与分发", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceDispatch serviceDispatch)
    {
        return toAjax(serviceDispatchService.updateServiceDispatch(serviceDispatch));
    }

    /**
     * 删除服务人员的派单与分发
     */
    @PreAuthorize("@ss.hasPermi('manage:dispatch:remove')")
    @Log(title = "服务人员的派单与分发", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceDispatchService.deleteServiceDispatchByIds(ids));
    }

    @Anonymous
    @GetMapping("/Users101")
    public AjaxResult selectUsersWithRole101(){
    	List<ServiceUser> list = serviceDispatchService.selectUsersWithRole101();
        return success(list);
    }


}

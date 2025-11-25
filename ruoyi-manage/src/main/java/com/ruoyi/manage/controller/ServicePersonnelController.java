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
import com.ruoyi.manage.domain.ServicePersonnel;
import com.ruoyi.manage.service.IServicePersonnelService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 服务人员登记Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/manage/personnel")
public class ServicePersonnelController extends BaseController
{
    @Autowired
    private IServicePersonnelService servicePersonnelService;

    /**
     * 查询服务人员登记列表
     */

    @GetMapping("/list")
    public TableDataInfo list(ServicePersonnel servicePersonnel)
    {
        startPage();
        List<ServicePersonnel> list = servicePersonnelService.selectServicePersonnelList(servicePersonnel);
        return getDataTable(list);
    }

    /**
     * 导出服务人员登记列表
     */

    @Log(title = "服务人员登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServicePersonnel servicePersonnel)
    {
        List<ServicePersonnel> list = servicePersonnelService.selectServicePersonnelList(servicePersonnel);
        ExcelUtil<ServicePersonnel> util = new ExcelUtil<ServicePersonnel>(ServicePersonnel.class);
        util.exportExcel(response, list, "服务人员登记数据");
    }

    /**
     * 获取服务人员登记详细信息
     */

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(servicePersonnelService.selectServicePersonnelById(id));
    }

    /**
     * 新增服务人员登记
     */

    @Log(title = "服务人员登记", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServicePersonnel servicePersonnel)
    {
        return toAjax(servicePersonnelService.insertServicePersonnel(servicePersonnel));
    }

    /**
     * 修改服务人员登记
     */

    @Log(title = "服务人员登记", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServicePersonnel servicePersonnel)
    {
        return toAjax(servicePersonnelService.updateServicePersonnel(servicePersonnel));
    }

    /**
     * 删除服务人员登记
     */

    @Log(title = "服务人员登记", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(servicePersonnelService.deleteServicePersonnelByIds(ids));
    }
}

package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.R;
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
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.manage.domain.ServiceItem;
import com.ruoyi.manage.service.IServiceItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;

/**
 * 可预约的服务项目维护Controller
 * * @author 丁家政
 * @date 2025-09-05
 */
@Api(tags = "可预约的服务项目管理")
@RestController
@RequestMapping("/manage/serviceitem")
public class ServiceItemController extends BaseController
{
    @Autowired
    private IServiceItemService serviceItemService;

    /**
     * 查询可预约的服务项目维护列表
     */
    @ApiOperation("查询可预约的服务项目列表")
//    @PreAuthorize("@ss.hasPermi('manage:serviceitem:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(ServiceItem serviceItem)
    {
        startPage();
        List<ServiceItem> list = serviceItemService.selectServiceItemList(serviceItem);
        return getDataTable(list);
    }

    /**
     * 导出可预约的服务项目维护列表
     */
    @ApiOperation("导出服务项目Excel")
    @PreAuthorize("@ss.hasPermi('manage:serviceitem:export')")
    @Log(title = "可预约的服务项目维护", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceItem serviceItem)
    {
        List<ServiceItem> list = serviceItemService.selectServiceItemList(serviceItem);
        ExcelUtil<ServiceItem> util = new ExcelUtil<ServiceItem>(ServiceItem.class);
        util.exportExcel(response, list, "可预约的服务项目维护数据");
    }

    /**
     * 获取可预约的服务项目维护详细信息
     */
    @ApiOperation("获取服务项目详细信息")
    @ApiImplicitParam(name = "id", value = "服务项目ID", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('manage:serviceitem:query')")
    @GetMapping(value = "/{id}")
    public R<ServiceItem> getInfo(@PathVariable("id") Long id)
    {
        ServiceItem serviceItem = serviceItemService.selectServiceItemById(id);
        return R.ok(serviceItem);
    }

    /**
     * 新增可预约的服务项目维护
     */
    @ApiOperation("新增服务项目")
    @PreAuthorize("@ss.hasPermi('manage:serviceitem:add')")
    @Log(title = "可预约的服务项目维护", businessType = BusinessType.INSERT)
    @PostMapping
    public R<Void> add(@RequestBody ServiceItem serviceItem)
    {
        int rows = serviceItemService.insertServiceItem(serviceItem);
        return rows > 0 ? R.ok() : R.fail();
    }

    /**
     * 修改可预约的服务项目维护
     */
    @ApiOperation("修改服务项目")
    @PreAuthorize("@ss.hasPermi('manage:serviceitem:edit')")
    @Log(title = "可预约的服务项目维护", businessType = BusinessType.UPDATE)
    @PutMapping
    public R<Void> edit(@RequestBody ServiceItem serviceItem)
    {
        int rows = serviceItemService.updateServiceItem(serviceItem);
        return rows > 0 ? R.ok() : R.fail();
    }

    /**
     * 删除可预约的服务项目维护
     */
    @ApiOperation("删除服务项目")
    @ApiImplicitParam(name = "ids", value = "服务项目ID数组", required = true, dataType = "Long[]", paramType = "path")
    @PreAuthorize("@ss.hasPermi('manage:serviceitem:remove')")
    @Log(title = "可预约的服务项目维护", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@PathVariable Long[] ids)
    {
        int rows = serviceItemService.deleteServiceItemByIds(ids);
        return rows > 0 ? R.ok() : R.fail();
    }
}
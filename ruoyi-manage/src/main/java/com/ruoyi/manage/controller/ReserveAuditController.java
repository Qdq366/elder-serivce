package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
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
import com.ruoyi.manage.domain.ReserveAudit;
import com.ruoyi.manage.service.IReserveAuditService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 预约申请审核Controller
 * 
 * @author 丁家政
 * @date 2025-09-10
 */
@RestController
@RequestMapping("/manage/reserveaudit")
public class ReserveAuditController extends BaseController
{
    @Autowired
    private IReserveAuditService reserveAuditService;

    /**
     * 查询预约申请审核列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(ReserveAudit reserveAudit)
    {
        startPage();
        List<ReserveAudit> list = reserveAuditService.selectReserveAuditList(reserveAudit);
        return getDataTable(list);
    }

    /**
     * 导出预约申请审核列表
     */
    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:export')")
    @Log(title = "预约申请审核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReserveAudit reserveAudit)
    {
        List<ReserveAudit> list = reserveAuditService.selectReserveAuditList(reserveAudit);
        ExcelUtil<ReserveAudit> util = new ExcelUtil<ReserveAudit>(ReserveAudit.class);
        util.exportExcel(response, list, "预约申请审核数据");
    }

    /**
     * 获取预约申请审核详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(reserveAuditService.selectReserveAuditById(id));
    }

    /**
     * 新增预约申请审核
     */
    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:add')")
    @Log(title = "预约申请审核", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReserveAudit reserveAudit)
    {
        return toAjax(reserveAuditService.insertReserveAudit(reserveAudit));
    }

    /**
     * 修改预约申请审核
     */
    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:edit')")
    @Log(title = "预约申请审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReserveAudit reserveAudit)
    {
        return toAjax(reserveAuditService.updateReserveAudit(reserveAudit));
    }

    /**
     * 删除预约申请审核
     */
    @PreAuthorize("@ss.hasPermi('manage:reserveaudit:remove')")
    @Log(title = "预约申请审核", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(reserveAuditService.deleteReserveAuditByIds(ids));
    }
}

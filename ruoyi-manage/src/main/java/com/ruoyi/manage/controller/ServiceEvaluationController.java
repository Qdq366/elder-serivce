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
import com.ruoyi.manage.domain.ServiceEvaluation;
import com.ruoyi.manage.service.IServiceEvaluationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 服务满意度评价与记录Controller
 * 
 * @author ruoyi
 * @date 2025-10-17
 */
@RestController
@RequestMapping("/manage/evaluation")
public class ServiceEvaluationController extends BaseController
{
    @Autowired
    private IServiceEvaluationService serviceEvaluationService;

    /**
     * 查询服务满意度评价与记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:list')")
    @GetMapping("/list")
    public TableDataInfo list(ServiceEvaluation serviceEvaluation)
    {
        startPage();
        List<ServiceEvaluation> list = serviceEvaluationService.selectServiceEvaluationList(serviceEvaluation);
        return getDataTable(list);
    }

    /**
     * 导出服务满意度评价与记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:export')")
    @Log(title = "服务满意度评价与记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceEvaluation serviceEvaluation)
    {
        List<ServiceEvaluation> list = serviceEvaluationService.selectServiceEvaluationList(serviceEvaluation);
        ExcelUtil<ServiceEvaluation> util = new ExcelUtil<ServiceEvaluation>(ServiceEvaluation.class);
        util.exportExcel(response, list, "服务满意度评价与记录数据");
    }

    /**
     * 获取服务满意度评价与记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceEvaluationService.selectServiceEvaluationById(id));
    }

    /**
     * 新增服务满意度评价与记录
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:add')")
    @Log(title = "服务满意度评价与记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceEvaluation serviceEvaluation)
    {
        return toAjax(serviceEvaluationService.insertServiceEvaluation(serviceEvaluation));
    }

    /**
     * 修改服务满意度评价与记录
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:edit')")
    @Log(title = "服务满意度评价与记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceEvaluation serviceEvaluation)
    {
        return toAjax(serviceEvaluationService.updateServiceEvaluation(serviceEvaluation));
    }

    /**
     * 删除服务满意度评价与记录
     */
    @PreAuthorize("@ss.hasPermi('manage:evaluation:remove')")
    @Log(title = "服务满意度评价与记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceEvaluationService.deleteServiceEvaluationByIds(ids));
    }
}

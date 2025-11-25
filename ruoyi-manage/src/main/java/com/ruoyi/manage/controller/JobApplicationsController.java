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
import com.ruoyi.manage.domain.JobApplications;
import com.ruoyi.manage.service.IJobApplicationsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 应聘记录Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/manage/applications")
public class JobApplicationsController extends BaseController
{
    @Autowired
    private IJobApplicationsService jobApplicationsService;

    /**
     * 查询应聘记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:list')")
    @GetMapping("/list")
    public TableDataInfo list(JobApplications jobApplications)
    {
        startPage();
        List<JobApplications> list = jobApplicationsService.selectJobApplicationsList(jobApplications);
        return getDataTable(list);
    }

    /**
     * 导出应聘记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:export')")
    @Log(title = "应聘记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, JobApplications jobApplications)
    {
        List<JobApplications> list = jobApplicationsService.selectJobApplicationsList(jobApplications);
        ExcelUtil<JobApplications> util = new ExcelUtil<JobApplications>(JobApplications.class);
        util.exportExcel(response, list, "应聘记录数据");
    }

    /**
     * 获取应聘记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(jobApplicationsService.selectJobApplicationsById(id));
    }

    /**
     * 新增应聘记录
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:add')")
    @Log(title = "应聘记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody JobApplications jobApplications)
    {
        return toAjax(jobApplicationsService.insertJobApplications(jobApplications));
    }

    /**
     * 修改应聘记录
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:edit')")
    @Log(title = "应聘记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody JobApplications jobApplications)
    {
        return toAjax(jobApplicationsService.updateJobApplications(jobApplications));
    }

    /**
     * 删除应聘记录
     */
    @PreAuthorize("@ss.hasPermi('manage:applications:remove')")
    @Log(title = "应聘记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(jobApplicationsService.deleteJobApplicationsByIds(ids));
    }
}

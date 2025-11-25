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
import com.ruoyi.manage.domain.Recruitments;
import com.ruoyi.manage.service.IRecruitmentsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 招聘信息Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/manage/recruitments")
public class RecruitmentsController extends BaseController
{
    @Autowired
    private IRecruitmentsService recruitmentsService;

    /**
     * 查询招聘信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:list')")
    @GetMapping("/list")
    public TableDataInfo list(Recruitments recruitments)
    {
        startPage();
        List<Recruitments> list = recruitmentsService.selectRecruitmentsList(recruitments);
        return getDataTable(list);
    }

    /**
     * 导出招聘信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:export')")
    @Log(title = "招聘信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Recruitments recruitments)
    {
        List<Recruitments> list = recruitmentsService.selectRecruitmentsList(recruitments);
        ExcelUtil<Recruitments> util = new ExcelUtil<Recruitments>(Recruitments.class);
        util.exportExcel(response, list, "招聘信息数据");
    }

    /**
     * 获取招聘信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(recruitmentsService.selectRecruitmentsById(id));
    }

    /**
     * 新增招聘信息
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:add')")
    @Log(title = "招聘信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Recruitments recruitments)
    {
        return toAjax(recruitmentsService.insertRecruitments(recruitments));
    }

    /**
     * 修改招聘信息
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:edit')")
    @Log(title = "招聘信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Recruitments recruitments)
    {
        return toAjax(recruitmentsService.updateRecruitments(recruitments));
    }

    /**
     * 删除招聘信息
     */
    @PreAuthorize("@ss.hasPermi('manage:recruitments:remove')")
    @Log(title = "招聘信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(recruitmentsService.deleteRecruitmentsByIds(ids));
    }
}

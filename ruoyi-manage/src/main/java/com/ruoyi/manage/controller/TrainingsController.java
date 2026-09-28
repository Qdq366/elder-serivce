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
import com.ruoyi.manage.domain.Trainings;
import com.ruoyi.manage.service.ITrainingsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 培训记录Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/manage/trainings")
public class TrainingsController extends BaseController
{
    @Autowired
    private ITrainingsService trainingsService;

    /**
     * 查询培训记录列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:trainings:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(Trainings trainings)
    {
        startPage();
        List<Trainings> list = trainingsService.selectTrainingsList(trainings);
        return getDataTable(list);
    }

    /**
     * 导出培训记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:trainings:export')")
    @Log(title = "培训记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Trainings trainings)
    {
        List<Trainings> list = trainingsService.selectTrainingsList(trainings);
        ExcelUtil<Trainings> util = new ExcelUtil<Trainings>(Trainings.class);
        util.exportExcel(response, list, "培训记录数据");
    }

    /**
     * 获取培训记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:trainings:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(trainingsService.selectTrainingsById(id));
    }

    /**
     * 新增培训记录
     */
    @PreAuthorize("@ss.hasPermi('manage:trainings:add')")
    @Log(title = "培训记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Trainings trainings)
    {
        return toAjax(trainingsService.insertTrainings(trainings));
    }

    /**
     * 修改培训记录
     */
    @PreAuthorize("@ss.hasPermi('manage:trainings:edit')")
    @Log(title = "培训记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Trainings trainings)
    {
        return toAjax(trainingsService.updateTrainings(trainings));
    }

    /**
     * 删除培训记录
     */
    @PreAuthorize("@ss.hasPermi('manage:trainings:remove')")
    @Log(title = "培训记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(trainingsService.deleteTrainingsByIds(ids));
    }
}

package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.manage.domain.vo.ElderHealthVo;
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
import com.ruoyi.manage.domain.ElderHealth;
import com.ruoyi.manage.service.IElderHealthService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 老人健康状况登记Controller
 * 
 * @author 丁家政
 * @date 2025-10-18
 */
@RestController
@RequestMapping("/manage/elderhealth")
public class ElderHealthController extends BaseController
{
    @Autowired
    private IElderHealthService elderHealthService;

    /**
     * 查询老人健康状况登记列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:elderhealth:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(ElderHealthVo elderHealthVo)
    {
        startPage();
        List<ElderHealthVo> list = elderHealthService.selectElderHealthVo(elderHealthVo);
        return getDataTable(list);
    }

    /**
     * 导出老人健康状况登记列表
     */
    @PreAuthorize("@ss.hasPermi('manage:elderhealth:export')")
    @Log(title = "老人健康状况登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ElderHealth elderHealth)
    {
        List<ElderHealth> list = elderHealthService.selectElderHealthList(elderHealth);
        ExcelUtil<ElderHealth> util = new ExcelUtil<ElderHealth>(ElderHealth.class);
        util.exportExcel(response, list, "老人健康状况登记数据");
    }

    /**
     * 获取老人健康状况登记详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:elderhealth:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(elderHealthService.selectElderHealthById(id));
    }

    /**
     * 新增老人健康状况登记
     */
    @PreAuthorize("@ss.hasPermi('manage:elderhealth:add')")
    @Log(title = "老人健康状况登记", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ElderHealth elderHealth)
    {
        return toAjax(elderHealthService.insertElderHealth(elderHealth));
    }

    /**
     * 修改老人健康状况登记
     */
    @PreAuthorize("@ss.hasPermi('manage:elderhealth:edit')")
    @Log(title = "老人健康状况登记", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ElderHealth elderHealth)
    {
        return toAjax(elderHealthService.updateElderHealth(elderHealth));
    }

    /**
     * 删除老人健康状况登记
     */
    @PreAuthorize("@ss.hasPermi('manage:elderhealth:remove')")
    @Log(title = "老人健康状况登记", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(elderHealthService.deleteElderHealthByIds(ids));
    }


}

package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.manage.domain.vo.MaterialBorrowReturnVo;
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
import com.ruoyi.manage.domain.MaterialBorrowReturn;
import com.ruoyi.manage.service.IMaterialBorrowReturnService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 物资借还明细记录Controller
 * 
 * @author 丁家政
 * @date 2025-10-20
 */
@RestController
@RequestMapping("/manage/return")
public class MaterialBorrowReturnController extends BaseController
{
    @Autowired
    private IMaterialBorrowReturnService materialBorrowReturnService;

    /**
     * 查询物资借还明细记录列表
     */
//
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(MaterialBorrowReturnVo materialBorrowReturn)
    {
        startPage();
        List<MaterialBorrowReturnVo> volist = materialBorrowReturnService.selectMaterialBorrowReturnVoList(materialBorrowReturn);
        return getDataTable(volist);
    }

    /**
     * 导出物资借还明细记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:return:export')")
    @Log(title = "物资借还明细记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MaterialBorrowReturn materialBorrowReturn)
    {
        List<MaterialBorrowReturn> list = materialBorrowReturnService.selectMaterialBorrowReturnList(materialBorrowReturn);
        ExcelUtil<MaterialBorrowReturn> util = new ExcelUtil<MaterialBorrowReturn>(MaterialBorrowReturn.class);
        util.exportExcel(response, list, "物资借还明细记录数据");
    }

    /**
     * 获取物资借还明细记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:return:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(materialBorrowReturnService.selectMaterialBorrowReturnById(id));
    }

    /**
     * 新增物资借还明细记录
     */
    @PreAuthorize("@ss.hasPermi('manage:return:add')")
    @Log(title = "物资借还明细记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MaterialBorrowReturn materialBorrowReturn)
    {
        return toAjax(materialBorrowReturnService.insertMaterialBorrowReturn(materialBorrowReturn));
    }

    /**
     * 修改物资借还明细记录
     */
    @PreAuthorize("@ss.hasPermi('manage:return:edit')")
    @Log(title = "物资借还明细记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MaterialBorrowReturn materialBorrowReturn)
    {
        return toAjax(materialBorrowReturnService.updateMaterialBorrowReturn(materialBorrowReturn));
    }

    /**
     * 删除物资借还明细记录
     */
    @PreAuthorize("@ss.hasPermi('manage:return:remove')")
    @Log(title = "物资借还明细记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(materialBorrowReturnService.deleteMaterialBorrowReturnByIds(ids));
    }

}

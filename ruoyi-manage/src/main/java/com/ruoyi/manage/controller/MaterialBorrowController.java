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
import com.ruoyi.manage.domain.MaterialBorrow;
import com.ruoyi.manage.service.IMaterialBorrowService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 物资借还Controller
 *
 * @author 丁家政
 * @date 2025-10-20
 */
@RestController
@RequestMapping("/manage/borrow")
public class MaterialBorrowController extends BaseController
{
    @Autowired
    private IMaterialBorrowService materialBorrowService;

    /**
     * 查询物资借还列表
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:list')")
    @GetMapping("/list")
    public TableDataInfo list(MaterialBorrow materialBorrow)
    {
        startPage();
        List<MaterialBorrow> list = materialBorrowService.selectMaterialBorrowList(materialBorrow);
        return getDataTable(list);
    }

    /**
     * 导出物资借还列表
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:export')")
    @Log(title = "物资借还", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MaterialBorrow materialBorrow)
    {
        List<MaterialBorrow> list = materialBorrowService.selectMaterialBorrowList(materialBorrow);
        ExcelUtil<MaterialBorrow> util = new ExcelUtil<MaterialBorrow>(MaterialBorrow.class);
        util.exportExcel(response, list, "物资借还数据");
    }

    /**
     * 获取物资借还详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(materialBorrowService.selectMaterialBorrowById(id));
    }

    /**
     * 新增物资借还
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:add')")
    @Log(title = "物资借还", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MaterialBorrow materialBorrow)
    {
        return toAjax(materialBorrowService.insertMaterialBorrow(materialBorrow));
    }

    /**
     * 修改物资借还
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:edit')")
    @Log(title = "物资借还", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MaterialBorrow materialBorrow)
    {
        return toAjax(materialBorrowService.updateMaterialBorrow(materialBorrow));
    }

    /**
     * 删除物资借还
     */
    @PreAuthorize("@ss.hasPermi('manage:borrow:remove')")
    @Log(title = "物资借还", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(materialBorrowService.deleteMaterialBorrowByIds(ids));
    }
}

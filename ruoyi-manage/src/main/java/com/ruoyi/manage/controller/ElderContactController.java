package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.manage.domain.vo.ElderContactVo;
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
import com.ruoyi.manage.domain.ElderContact;
import com.ruoyi.manage.service.IElderContactService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 老人家属联系人信息Controller
 * 
 * @author 丁家政
 * @date 2025-09-01
 */
@RestController
@RequestMapping("/manage/contact")
public class ElderContactController extends BaseController
{
    @Autowired
    private IElderContactService elderContactService;

    /**
     * 查询老人家属联系人信息列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:contact:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(ElderContactVo elderContact)
    {
        startPage();
        List<ElderContactVo> volist = elderContactService.selectElderContactListVo(elderContact);
        return getDataTable(volist);
    }

    /**
     * 导出老人家属联系人信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:contact:export')")
    @Log(title = "老人家属联系人信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ElderContact elderContact)
    {
        List<ElderContact> list = elderContactService.selectElderContactList(elderContact);
        ExcelUtil<ElderContact> util = new ExcelUtil<ElderContact>(ElderContact.class);
        util.exportExcel(response, list, "老人家属联系人信息数据");
    }

    /**
     * 获取老人家属联系人信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:contact:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(elderContactService.selectElderContactById(id));
    }

    /**
     * 新增老人家属联系人信息
     */
    @PreAuthorize("@ss.hasPermi('manage:contact:add')")
    @Log(title = "老人家属联系人信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ElderContact elderContact)
    {
        return toAjax(elderContactService.insertElderContact(elderContact));
    }

    /**
     * 修改老人家属联系人信息
     */
    @PreAuthorize("@ss.hasPermi('manage:contact:edit')")
    @Log(title = "老人家属联系人信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ElderContact elderContact)
    {
        return toAjax(elderContactService.updateElderContact(elderContact));
    }

    /**
     * 删除老人家属联系人信息
     */
    @PreAuthorize("@ss.hasPermi('manage:contact:remove')")
    @Log(title = "老人家属联系人信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(elderContactService.deleteElderContactByIds(ids));
    }
}

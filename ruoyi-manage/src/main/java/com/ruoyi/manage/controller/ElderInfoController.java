package com.ruoyi.manage.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.manage.domain.vo.ElderInfoVo;
import com.ruoyi.manage.domain.vo.ElderUserVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.manage.domain.ElderInfo;
import com.ruoyi.manage.service.IElderInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 老人基本信息档案Controller
 * 
 * @author 丁家政
 * @date 2025-08-27
 */

@RestController
@RequestMapping("/manage/elderInfo")
public class ElderInfoController extends BaseController
{
    @Autowired
    private IElderInfoService elderInfoService;

    /**
     * 查询老人基本信息档案列表
     */
//    @PreAuthorize("@ss.hasPermi('manage:elderInfo:list')")
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(required = false) String nickName,
                              @RequestParam(required = false) String address,
                              @RequestParam(required = false) Integer elderId)

    {
        startPage();
        List<ElderInfoVo> list = elderInfoService.selectElderInfoWithUserAndRole(nickName, address ,elderId);
        return getDataTable(list);
    }

    /**
     * 获取老人用户信息
     */
    @Anonymous
    @GetMapping("/elderList")
    public AjaxResult getElderUser(){
        List<ElderUserVo> elderlist = elderInfoService.selectUsersWithRole102();
        return success(elderlist);
    }

    /**
     * 获取家属用户信息
     */
    @Anonymous
    @GetMapping("/relationList")
    public AjaxResult getRelationUser(){
        List<ElderUserVo> relationlist = elderInfoService.selectUsersWithRole103();
        return success(relationlist);
    }

    /**
     * 导出老人基本信息档案列表
     */
    @PreAuthorize("@ss.hasPermi('manage:elderInfo:export')")
    @Log(title = "老人基本信息档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ElderInfo elderInfo)
    {
        List<ElderInfo> list = elderInfoService.selectElderInfoList(elderInfo);
        ExcelUtil<ElderInfo> util = new ExcelUtil<ElderInfo>(ElderInfo.class);
        util.exportExcel(response, list, "老人基本信息档案数据");
    }

    /**
     * 获取老人基本信息档案详细信息
     */
//    @PreAuthorize("@ss.hasPermi('manage:elderInfo:query')")
    @Anonymous
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(elderInfoService.selectElderInfoById(id));
    }

    /**
     * 新增老人基本信息档案
     */
    @PreAuthorize("@ss.hasPermi('manage:elderInfo:add')")
    @Log(title = "老人基本信息档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ElderInfo elderInfo)
    {
        return toAjax(elderInfoService.insertElderInfo(elderInfo));
    }

    /**
     * 修改老人基本信息档案
     */
    @PreAuthorize("@ss.hasPermi('manage:elderInfo:edit')")
    @Log(title = "老人基本信息档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ElderInfo elderInfo)
    {
        return toAjax(elderInfoService.updateElderInfo(elderInfo));
    }

    /**
     * 删除老人基本信息档案
     */
    @PreAuthorize("@ss.hasPermi('manage:elderInfo:remove')")
    @Log(title = "老人基本信息档案", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(elderInfoService.deleteElderInfoByIds(ids));
    }
}

package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.manage.domain.vo.MaterialBorrowReturnVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.MaterialBorrowReturnMapper;
import com.ruoyi.manage.domain.MaterialBorrowReturn;
import com.ruoyi.manage.service.IMaterialBorrowReturnService;

/**
 * 物资借还明细记录Service业务层处理
 * 
 * @author 丁家政
 * @date 2025-10-20
 */
@Service
public class MaterialBorrowReturnServiceImpl implements IMaterialBorrowReturnService 
{
    @Autowired
    private MaterialBorrowReturnMapper materialBorrowReturnMapper;

    /**
     * 查询物资借还明细记录
     * 
     * @param id 物资借还明细记录主键
     * @return 物资借还明细记录
     */
    @Override
    public MaterialBorrowReturn selectMaterialBorrowReturnById(Long id)
    {
        return materialBorrowReturnMapper.selectMaterialBorrowReturnById(id);
    }

    /**
     * 查询物资借还明细记录列表
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 物资借还明细记录
     */
    @Override
    public List<MaterialBorrowReturn> selectMaterialBorrowReturnList(MaterialBorrowReturn materialBorrowReturn)
    {
        return materialBorrowReturnMapper.selectMaterialBorrowReturnList(materialBorrowReturn);
    }

    /**
     * 新增物资借还明细记录
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 结果
     */
    @Override
    public int insertMaterialBorrowReturn(MaterialBorrowReturn materialBorrowReturn)
    {
        materialBorrowReturn.setCreateTime(DateUtils.getNowDate());
        materialBorrowReturn.setBorrowTime(DateUtils.getNowDate());
        return materialBorrowReturnMapper.insertMaterialBorrowReturn(materialBorrowReturn);

    }

    /**
     * 修改物资借还明细记录
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 结果
     */
    @Override
    public int updateMaterialBorrowReturn(MaterialBorrowReturn materialBorrowReturn)
    {
        materialBorrowReturn.setUpdateTime(DateUtils.getNowDate());
        materialBorrowReturn.setReturnTime(DateUtils.getNowDate());
        return materialBorrowReturnMapper.updateMaterialBorrowReturn(materialBorrowReturn);
    }

    /**
     * 批量删除物资借还明细记录
     * 
     * @param ids 需要删除的物资借还明细记录主键
     * @return 结果
     */
    @Override
    public int deleteMaterialBorrowReturnByIds(Long[] ids)
    {
        return materialBorrowReturnMapper.deleteMaterialBorrowReturnByIds(ids);
    }

    /**
     * 删除物资借还明细记录信息
     * 
     * @param id 物资借还明细记录主键
     * @return 结果
     */
    @Override
    public int deleteMaterialBorrowReturnById(Long id)
    {
        return materialBorrowReturnMapper.deleteMaterialBorrowReturnById(id);
    }

    public List<MaterialBorrowReturnVo> selectMaterialBorrowReturnVoList(MaterialBorrowReturnVo materialBorrowReturn){
        return materialBorrowReturnMapper.selectMaterialBorrowReturnVoList(materialBorrowReturn);
    }
}

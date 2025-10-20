package com.ruoyi.manage.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.manage.mapper.MaterialBorrowMapper;
import com.ruoyi.manage.domain.MaterialBorrow;
import com.ruoyi.manage.service.IMaterialBorrowService;

/**
 * 物资借还Service业务层处理
 *
 * @author 丁家政
 * @date 2025-10-20
 */
@Service
public class MaterialBorrowServiceImpl implements IMaterialBorrowService
{
    @Autowired
    private MaterialBorrowMapper materialBorrowMapper;

    /**
     * 查询物资借还
     *
     * @param id 物资借还主键
     * @return 物资借还
     */
    @Override
    public MaterialBorrow selectMaterialBorrowById(Long id)
    {
        return materialBorrowMapper.selectMaterialBorrowById(id);
    }

    /**
     * 查询物资借还列表
     *
     * @param materialBorrow 物资借还
     * @return 物资借还
     */
    @Override
    public List<MaterialBorrow> selectMaterialBorrowList(MaterialBorrow materialBorrow)
    {
        return materialBorrowMapper.selectMaterialBorrowList(materialBorrow);
    }

    /**
     * 新增物资借还
     *
     * @param materialBorrow 物资借还
     * @return 结果
     */
    @Override
    public int insertMaterialBorrow(MaterialBorrow materialBorrow)
    {
        materialBorrow.setCreateTime(DateUtils.getNowDate());
        return materialBorrowMapper.insertMaterialBorrow(materialBorrow);
    }

    /**
     * 修改物资借还
     *
     * @param materialBorrow 物资借还
     * @return 结果
     */
    @Override
    public int updateMaterialBorrow(MaterialBorrow materialBorrow)
    {
        materialBorrow.setUpdateTime(DateUtils.getNowDate());
        return materialBorrowMapper.updateMaterialBorrow(materialBorrow);
    }

    /**
     * 批量删除物资借还
     *
     * @param ids 需要删除的物资借还主键
     * @return 结果
     */
    @Override
    public int deleteMaterialBorrowByIds(Long[] ids)
    {
        return materialBorrowMapper.deleteMaterialBorrowByIds(ids);
    }

    /**
     * 删除物资借还信息
     *
     * @param id 物资借还主键
     * @return 结果
     */
    @Override
    public int deleteMaterialBorrowById(Long id)
    {
        return materialBorrowMapper.deleteMaterialBorrowById(id);
    }
}

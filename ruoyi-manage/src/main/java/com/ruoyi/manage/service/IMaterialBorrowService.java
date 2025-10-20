package com.ruoyi.manage.service;

import java.util.List;
import com.ruoyi.manage.domain.MaterialBorrow;

/**
 * 物资借还Service接口
 *
 * @author 丁家政
 * @date 2025-10-20
 */
public interface IMaterialBorrowService
{
    /**
     * 查询物资借还
     *
     * @param id 物资借还主键
     * @return 物资借还
     */
    public MaterialBorrow selectMaterialBorrowById(Long id);

    /**
     * 查询物资借还列表
     *
     * @param materialBorrow 物资借还
     * @return 物资借还集合
     */
    public List<MaterialBorrow> selectMaterialBorrowList(MaterialBorrow materialBorrow);

    /**
     * 新增物资借还
     *
     * @param materialBorrow 物资借还
     * @return 结果
     */
    public int insertMaterialBorrow(MaterialBorrow materialBorrow);

    /**
     * 修改物资借还
     *
     * @param materialBorrow 物资借还
     * @return 结果
     */
    public int updateMaterialBorrow(MaterialBorrow materialBorrow);

    /**
     * 批量删除物资借还
     *
     * @param ids 需要删除的物资借还主键集合
     * @return 结果
     */
    public int deleteMaterialBorrowByIds(Long[] ids);

    /**
     * 删除物资借还信息
     *
     * @param id 物资借还主键
     * @return 结果
     */
    public int deleteMaterialBorrowById(Long id);
}

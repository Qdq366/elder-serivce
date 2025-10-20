package com.ruoyi.manage.mapper;

import java.util.List;
import com.ruoyi.manage.domain.MaterialBorrowReturn;
import com.ruoyi.manage.domain.vo.MaterialBorrowReturnVo;

/**
 * 物资借还明细记录Mapper接口
 * 
 * @author 丁家政
 * @date 2025-10-20
 */
public interface MaterialBorrowReturnMapper 
{
    /**
     * 查询物资借还明细记录
     * 
     * @param id 物资借还明细记录主键
     * @return 物资借还明细记录
     */
    public MaterialBorrowReturn selectMaterialBorrowReturnById(Long id);

    /**
     * 查询物资借还明细记录列表
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 物资借还明细记录集合
     */
    public List<MaterialBorrowReturn> selectMaterialBorrowReturnList(MaterialBorrowReturn materialBorrowReturn);

    /**
     * 新增物资借还明细记录
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 结果
     */
    public int insertMaterialBorrowReturn(MaterialBorrowReturn materialBorrowReturn);

    /**
     * 修改物资借还明细记录
     * 
     * @param materialBorrowReturn 物资借还明细记录
     * @return 结果
     */
    public int updateMaterialBorrowReturn(MaterialBorrowReturn materialBorrowReturn);

    /**
     * 删除物资借还明细记录
     * 
     * @param id 物资借还明细记录主键
     * @return 结果
     */
    public int deleteMaterialBorrowReturnById(Long id);

    /**
     * 批量删除物资借还明细记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMaterialBorrowReturnByIds(Long[] ids);


    public List<MaterialBorrowReturnVo> selectMaterialBorrowReturnVoList(MaterialBorrowReturnVo materialBorrowReturn);
}

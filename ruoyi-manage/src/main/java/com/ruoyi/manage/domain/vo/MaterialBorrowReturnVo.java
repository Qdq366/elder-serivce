package com.ruoyi.manage.domain.vo;

import com.ruoyi.manage.domain.MaterialBorrow;
import com.ruoyi.manage.domain.MaterialBorrowReturn;
import com.ruoyi.manage.domain.ServiceUser;
import lombok.Data;

@Data
public class MaterialBorrowReturnVo extends MaterialBorrowReturn {

    private MaterialBorrow materialBorrow;

    private ServiceUser  serviceUser;

}

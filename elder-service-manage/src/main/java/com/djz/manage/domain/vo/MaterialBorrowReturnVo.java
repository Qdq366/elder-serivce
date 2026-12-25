package com.djz.manage.domain.vo;

import com.djz.manage.domain.MaterialBorrow;
import com.djz.manage.domain.MaterialBorrowReturn;
import com.djz.manage.domain.ServiceUser;
import lombok.Data;

@Data
public class MaterialBorrowReturnVo extends MaterialBorrowReturn {

    private MaterialBorrow materialBorrow;

    private ServiceUser  serviceUser;

}

package com.hdc.entity.dto.request.estate;

import com.hdc.entity.po.estate.ImportEstatePo;
import lombok.Data;

import java.util.List;

/**
 * 批量导入验证
 * */
@Data
public class CheckImportEstateReguest {
   public List<ImportEstatePo> estatePos;
}

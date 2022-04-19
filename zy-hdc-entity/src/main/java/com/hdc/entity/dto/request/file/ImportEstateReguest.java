package com.hdc.entity.dto.request.file;

import com.hdc.entity.po.estate.ImportEstatePo;
import lombok.Data;

import java.util.List;

/**
*导入excel 请求
**/
@Data
public class ImportEstateReguest {
    public List<ImportEstatePo> estatePos;
}

package com.hdc.entity.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PagingResult<T> implements Serializable {
    private Integer TotalCount ;

    private List<T> Data ;
}

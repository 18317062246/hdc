package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.enumItem.SearchEnumRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 枚举Service
 * */
@Service
public class EnumService {

    /**
     * 枚举搜索
     */
    public List<Enum> searchEnum(SearchEnumRequest request) {
        return new ArrayList<>();
    }
}
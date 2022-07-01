package com.hdc.entity.dto.request.anjk;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

@Data
public class SearchCommunityRequest extends BaseSearch {
    private String name;
}

package com.centaline.hdc.entity.dto.request.anjk;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

@Data
public class SearchCommunityRequest extends BaseSearch {
    private String name;
}

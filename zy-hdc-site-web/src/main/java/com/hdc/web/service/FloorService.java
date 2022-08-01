package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.dubbo.impl.estate.IHouseDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.CheckImportEstateReguest;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estate.GetHouseTypeImgReguest;
import com.hdc.entity.dto.request.estate.TransferEstateRequest;
import com.hdc.entity.dto.request.estateFrame.BindHouseTypeImageRequest;
import com.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.hdc.entity.dto.request.file.ImportEstateReguest;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.*;
import com.hdc.entity.vo.*;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
public class FloorService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingDubboService buildingDubboService;

    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingFloorDubboService buildingFloorDubboService;

    @DubboReference(interfaceClass = IHouseDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IHouseDubboService houseDubboService;


    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(GetBuildingFloorByBuildingIdRequest request){

        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYBUILDINGID, request, result.getClass());
        result= buildingFloorDubboService.getBuildingFloorByBuildingId(request);
        return ConvertUtils.BuildingFloorPosToBuildingFloorInfoViews(result) ;
    }

    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        if(request.getModel().getFloorID()!=null&& request.getModel().getFloorID()>0){
            //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_UPDATEBUILDINGFLOOR, request, result.getClass());
            UpdateBuildingFloorRequest updateBuildingFloorRequest=new UpdateBuildingFloorRequest();
            updateBuildingFloorRequest.setModel(request.getModel());
            result= buildingFloorDubboService.updateBuildingFloor(updateBuildingFloorRequest);
        }
        else{
            //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_ADDBUILDINGFLOOR, request, result.getClass());
            result= buildingFloorDubboService.addBuildingFloor(request);
        }

        return result;
    }

    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(GetBuildingFloorByFloorIdRequest request){

        DataResult<BuildingFloorPo> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYFLOORID, request, result.getClass());
        result= buildingFloorDubboService.getBuildingFloorByFloorId(request);
        return ConvertUtils.BuildingFloorPoToBuildingFloorDetailView(result);
    }

    public DataResult<Boolean> batchEditBuildingFloorDetail(BatchAddOrUpdateBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_BATCHADDORUPDATEBUILDINGFLOOR, request, result.getClass());
        result= buildingFloorDubboService.batchAddOrUpdateBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_DELETEBUILDINGFLOOR, request, result.getClass());
        result= buildingFloorDubboService.deleteBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.batchGenerateBuildingFloor(request);
        return result;
    }



}

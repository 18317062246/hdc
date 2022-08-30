package com.hdc.test.filter;


import com.alibaba.dubbo.common.Constants;
import com.hdc.utils.ConstantUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Activate(group = {Constants.CONSUMER}, order = -30000)
public class DubboArgsFilter implements Filter {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjrsOgkAQRf9laibZgWF2hk4XbPwIgrAmWBkeicb472KEjt5TnOI2575gnC9QgF_BHW3UtoI72qiJ2DxJhQfzAVk4Q6WgGFgCn8oqC8cSEoiPOxQkQkY5OZdA30y_QVP132Ee43COz3-cu039ku1UHLfksWNjZOtS1OiumDe0BFsR0xTeHwAAAP__.JeXQRPfjCUrkNBrS80WwoPws_HKftDP1yKZE76UZOzE");
        return invoker.invoke(invocation);
    }
}
package com.hdc.test.filter;


import com.alibaba.dubbo.common.Constants;
import com.hdc.utils.ConstantUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Activate(group = {Constants.CONSUMER, Constants.PROVIDER}, order = -30000)
public class DubboArgsFilter implements Filter {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjrEOgjAURf_lzbyh7evrK5sWXPwI0taS4GQEEozx39UIG7tnOMNZ7n3COCeowa3gjjY6v4I72uiUIu8Ut3jwLiAxGRQVBANxoFPTmnBsoIKy3KBWbJ0nr8RUMMTpF4S1-4Z5LPdzefzj3HUaPrOarU-x7zHLJSEly5iYMpoo2lrOHE2E1xsAAP__.AC3vqmThkm43FoIXec6b0Ba6hQliFbNgMz-xmTT8cTo");
        return invoker.invoke(invocation);
    }
}
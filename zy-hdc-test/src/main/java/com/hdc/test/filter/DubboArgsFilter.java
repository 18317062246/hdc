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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjrEOgjAURf_lzbyk7Xu0fWxScPEjCCVtgpMRSDTGfxcjbOye4Qx3uecF0xKhAreBB9rpZAMPtNNpzeK0bfEkLiBbJvQ6eAxsA5-blkLdQAHpcYNK29KREe-pgLGff4Nh4u-wTOl-Sc9_xF3ncb0lpWJOKePQJ4vsxKKYktBEvybmQUnM8P4AAAD__w.Rsb0DHzPTWpIuN8z16tXXPrbjEyKYVGsWOXSwSvIoeA");
        return invoker.invoke(invocation);
    }
}
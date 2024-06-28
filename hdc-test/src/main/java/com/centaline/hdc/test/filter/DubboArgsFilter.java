package com.centaline.hdc.test.filter;


import com.alibaba.dubbo.common.Constants;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Activate(group = {Constants.CONSUMER}, order = -30000)
public class DubboArgsFilter implements Filter {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN,  "eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjjsOwjAQRO_iOit57V3Hm87EpuEQUT6OFCpEEgmEuDuJgI6eV0zxNNLMQ81rpyqFH-BHfGkCSm3dbkULEEsCCVRCDCzG-DJJ9I13tT0GNpDIeiCbDhAC1pBi4liL5qOgKlS-XVSFJYqzqI0u1NQub8FEbhfrnK-nfP_HufMybbPEzpkeaesNBoiyQDe2BHm0vfOjZh5QPV8AAAD__w.BlLVmJoB2HOrGEb4cYO9uEBgLe7N4ew1nPe8ZyywA-U");
        return invoker.invoke(invocation);
    }
}
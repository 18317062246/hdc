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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjrEOgkAQRP9lazZh74bjlk4PbPwIAuYuwcoIJBrjv4sROnpf8YrJJDMvGueeKipXeEcbra7wjjZaEWgpruGDloHhYNlL8BzgAk51Y8Oxpozi40aVOGdF_NLPaOimX5BbU3yDeYz3c3z-49x1GpbZPBmFaMeSpGAggftoLhwVHsg19cbT-wMAAP__.zsskL1HKuu9SaOWmht48vIp29ihQFIGUKvVPIa44ems");
        return invoker.invoke(invocation);
    }
}
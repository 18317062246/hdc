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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjjsOwjAQBe-ydVZi7WW9TgdOaDhEhBNbChXKRwIh7g6IpEvPFFNM894TxjlCCW4BN7TS-AXc0EpDxN6R1HjwLiALW1QKioEl8KmqbThWUEC636AkEfJmv1NbQH-ZfkGtyjfMYxrO6fGPc9ep_8xq17VqO4OOvUFOllBjbrHN0RClLJkcvN4AAAD__w.3WaBMhf6XdOeyh5c5NgKUr3jUgnRC94-c0etnZTFnSc");
        return invoker.invoke(invocation);
    }
}
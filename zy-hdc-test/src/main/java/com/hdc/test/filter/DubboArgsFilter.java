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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjjsOwjAQBe-ydVbK2huvnQ6c0HCIyA62FCqUjwRC3B0QSZeeKaaY5r0nTEuEGmQFd7TRuRXc0UZHxE7ItHhw4pENa7TkLXo2nk9Nq_2xgQLS_QY1GUNalVTaAoYw_4LSWr5hmdJ4To9_nLvOw2c29zH3xApdVoycg8UQL4RVtpWI7bORBK83AAAA__8.lu-ckrcm2UHz3QycJh8yez1oSSyCKnD3jCfkbi4D-OI");
        return invoker.invoke(invocation);
    }
}
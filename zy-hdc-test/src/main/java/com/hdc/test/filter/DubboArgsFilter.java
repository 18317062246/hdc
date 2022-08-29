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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjjEOgkAQRe8yNZM4u8vsDJ0u2HgIsrhLgpURSDTGu6sROnpf8YrX_P-Ece6gAr-AG1ppdQE3tNISOfXEDe7VB3TsLAoFweA4uGPd2HCooYB8v0JFzCRWDZkChjj9gi-NfMM85tspP_5x7jINn1m7U-pLUbQSCV3HhJHljD2blKJNMSaF1xsAAP__.0rCaZC_WyJtRXXSAgqk41sapoCLMW6M3yRWuD9BclWE");
        return invoker.invoke(invocation);
    }
}
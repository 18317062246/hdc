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
        RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  "aplus%20eyJhbGciOiJIUzI1NiIsInppcCI6IkRFRiJ9.eNrEjjsOwjAQBe-ydVbyYns3TgdOaDhEtAYjhQrlI4EQd0eRnC49U0wxzXsfmJYEDUgBd7TRhwLuaKMnckGIOzwGiejYWawp1hgdR3duOxtPLVSQX09oiL1wCJ64gkHnEsjSGpYpj5f8_se5xzyss5nsNaUDkpKiM0Ko7BUTm5tKVr4bge8PAAD__w._RpuDh02oWjQXj7ALIRif4cZLGOM16YMHOJG6kTcn7c");
        return invoker.invoke(invocation);
    }
}
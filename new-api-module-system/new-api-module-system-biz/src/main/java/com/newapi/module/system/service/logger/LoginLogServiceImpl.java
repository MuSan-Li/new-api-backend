package com.newapi.module.system.service.logger;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.system.api.logger.dto.LoginLogCreateReqDTO;
import com.newapi.module.system.controller.admin.logger.vo.loginlog.LoginLogPageReqVO;
import com.newapi.module.system.dal.dataobject.logger.LoginLogDO;
import com.newapi.module.system.dal.mysql.logger.LoginLogMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 登录日志 Service 实现
 */
@Service
@Validated
public class LoginLogServiceImpl implements LoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    @Override
    public PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO pageReqVO) {
        return loginLogMapper.selectPage(pageReqVO);
    }

    @Override
    public void createLoginLog(LoginLogCreateReqDTO reqDTO) {
        LoginLogDO loginLog = BeanUtils.toBean(reqDTO, LoginLogDO.class);
        loginLogMapper.insert(loginLog);
    }

}

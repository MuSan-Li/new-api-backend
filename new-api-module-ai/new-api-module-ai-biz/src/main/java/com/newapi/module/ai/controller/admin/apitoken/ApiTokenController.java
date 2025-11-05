package com.newapi.module.ai.controller.admin.apitoken;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenPageReqVO;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenRespVO;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenSaveReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.service.apitoken.ApiTokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.newapi.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.newapi.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - API令牌")
@RestController
@RequestMapping("/ai/api-token")
@Validated
public class ApiTokenController {

    @Resource
    private ApiTokenService apiTokenService;

    @PostMapping("/create")
    @Operation(summary = "创建API令牌")
    @PreAuthorize("@ss.hasPermission('ai:api-token:create')")
    public CommonResult<Long> createApiToken(@Valid @RequestBody ApiTokenSaveReqVO createReqVO) {
        return success(apiTokenService.createApiToken(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新API令牌")
    @PreAuthorize("@ss.hasPermission('ai:api-token:update')")
    public CommonResult<Boolean> updateApiToken(@Valid @RequestBody ApiTokenSaveReqVO updateReqVO) {
        apiTokenService.updateApiToken(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除API令牌")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:api-token:delete')")
    public CommonResult<Boolean> deleteApiToken(@RequestParam("id") Long id) {
        apiTokenService.deleteApiToken(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得API令牌")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:api-token:query')")
    public CommonResult<ApiTokenRespVO> getApiToken(@RequestParam("id") Long id) {
        ApiTokenDO apiToken = apiTokenService.getApiToken(id);
        return success(BeanUtils.toBean(apiToken, ApiTokenRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得API令牌分页")
    @PreAuthorize("@ss.hasPermission('ai:api-token:query')")
    public CommonResult<PageResult<ApiTokenRespVO>> getApiTokenPage(@Valid ApiTokenPageReqVO pageReqVO) {
        PageResult<ApiTokenDO> pageResult = apiTokenService.getApiTokenPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ApiTokenRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出API令牌 Excel")
    @PreAuthorize("@ss.hasPermission('ai:api-token:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportApiTokenExcel(@Valid ApiTokenPageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ApiTokenDO> list = apiTokenService.getApiTokenPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "API令牌.xls", "数据", ApiTokenRespVO.class,
                BeanUtils.toBean(list, ApiTokenRespVO.class));
    }

}
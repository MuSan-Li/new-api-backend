package com.newapi.module.ai.controller.admin.commonconfig;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigPageReqVO;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigRespVO;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigSaveReqVO;
import com.newapi.module.ai.dal.dataobject.commonconfig.CommonConfigDO;
import com.newapi.module.ai.service.commonconfig.CommonConfigService;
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

@Tag(name = "管理后台 - 参数配置")
@RestController
@RequestMapping("/ai/common-config")
@Validated
public class CommonConfigController {

    @Resource
    private CommonConfigService commonConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建参数配置")
    @PreAuthorize("@ss.hasPermission('ai:common-config:create')")
    public CommonResult<Integer> createCommonConfig(@Valid @RequestBody CommonConfigSaveReqVO createReqVO) {
        return success(commonConfigService.createCommonConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新参数配置")
    @PreAuthorize("@ss.hasPermission('ai:common-config:update')")
    public CommonResult<Boolean> updateCommonConfig(@Valid @RequestBody CommonConfigSaveReqVO updateReqVO) {
        commonConfigService.updateCommonConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除参数配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:common-config:delete')")
    public CommonResult<Boolean> deleteCommonConfig(@RequestParam("id") Integer id) {
        commonConfigService.deleteCommonConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得参数配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:common-config:query')")
    public CommonResult<CommonConfigRespVO> getCommonConfig(@RequestParam("id") Integer id) {
        CommonConfigDO commonConfig = commonConfigService.getCommonConfig(id);
        return success(BeanUtils.toBean(commonConfig, CommonConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得参数配置分页")
    @PreAuthorize("@ss.hasPermission('ai:common-config:query')")
    public CommonResult<PageResult<CommonConfigRespVO>> getCommonConfigPage(@Valid CommonConfigPageReqVO pageReqVO) {
        PageResult<CommonConfigDO> pageResult = commonConfigService.getCommonConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CommonConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出参数配置 Excel")
    @PreAuthorize("@ss.hasPermission('ai:common-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCommonConfigExcel(@Valid CommonConfigPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CommonConfigDO> list = commonConfigService.getCommonConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "参数配置.xls", "数据", CommonConfigRespVO.class,
                BeanUtils.toBean(list, CommonConfigRespVO.class));
    }

}
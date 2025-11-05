package com.newapi.module.ai.controller.admin.modelgroupaccess;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessPageReqVO;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessRespVO;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessSaveReqVO;
import com.newapi.module.ai.dal.dataobject.modelgroupaccess.ModelGroupAccessDO;
import com.newapi.module.ai.service.modelgroupaccess.ModelGroupAccessService;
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

@Tag(name = "管理后台 - 模型分组访问权限")
@RestController
@RequestMapping("/ai/model-group-access")
@Validated
public class ModelGroupAccessController {

    @Resource
    private ModelGroupAccessService modelGroupAccessService;

    @PostMapping("/create")
    @Operation(summary = "创建模型分组访问权限")
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:create')")
    public CommonResult<Long> createModelGroupAccess(@Valid @RequestBody ModelGroupAccessSaveReqVO createReqVO) {
        return success(modelGroupAccessService.createModelGroupAccess(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新模型分组访问权限")
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:update')")
    public CommonResult<Boolean> updateModelGroupAccess(@Valid @RequestBody ModelGroupAccessSaveReqVO updateReqVO) {
        modelGroupAccessService.updateModelGroupAccess(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除模型分组访问权限")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:delete')")
    public CommonResult<Boolean> deleteModelGroupAccess(@RequestParam("id") Long id) {
        modelGroupAccessService.deleteModelGroupAccess(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得模型分组访问权限")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:query')")
    public CommonResult<ModelGroupAccessRespVO> getModelGroupAccess(@RequestParam("id") Long id) {
        ModelGroupAccessDO modelGroupAccess = modelGroupAccessService.getModelGroupAccess(id);
        return success(BeanUtils.toBean(modelGroupAccess, ModelGroupAccessRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得模型分组访问权限分页")
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:query')")
    public CommonResult<PageResult<ModelGroupAccessRespVO>> getModelGroupAccessPage(@Valid ModelGroupAccessPageReqVO pageReqVO) {
        PageResult<ModelGroupAccessDO> pageResult = modelGroupAccessService.getModelGroupAccessPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ModelGroupAccessRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出模型分组访问权限 Excel")
    @PreAuthorize("@ss.hasPermission('ai:model-group-access:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportModelGroupAccessExcel(@Valid ModelGroupAccessPageReqVO pageReqVO,
                                            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelGroupAccessDO> list = modelGroupAccessService.getModelGroupAccessPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "模型分组访问权限.xls", "数据", ModelGroupAccessRespVO.class,
                BeanUtils.toBean(list, ModelGroupAccessRespVO.class));
    }

}
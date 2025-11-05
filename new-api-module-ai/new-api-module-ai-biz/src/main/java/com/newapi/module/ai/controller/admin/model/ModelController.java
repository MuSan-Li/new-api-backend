package com.newapi.module.ai.controller.admin.model;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.model.vo.ModelPageReqVO;
import com.newapi.module.ai.controller.admin.model.vo.ModelRespVO;
import com.newapi.module.ai.controller.admin.model.vo.ModelSaveReqVO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.service.model.ModelService;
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

@Tag(name = "管理后台 - 模型")
@RestController
@RequestMapping("/ai/model")
@Validated
public class ModelController {

    @Resource
    private ModelService modelService;

    @PostMapping("/create")
    @Operation(summary = "创建模型")
    @PreAuthorize("@ss.hasPermission('ai:model:create')")
    public CommonResult<Long> createModel(@Valid @RequestBody ModelSaveReqVO createReqVO) {
        return success(modelService.createModel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新模型")
    @PreAuthorize("@ss.hasPermission('ai:model:update')")
    public CommonResult<Boolean> updateModel(@Valid @RequestBody ModelSaveReqVO updateReqVO) {
        modelService.updateModel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除模型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:model:delete')")
    public CommonResult<Boolean> deleteModel(@RequestParam("id") Long id) {
        modelService.deleteModel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得模型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:model:query')")
    public CommonResult<ModelRespVO> getModel(@RequestParam("id") Long id) {
        ModelDO model = modelService.getModel(id);
        return success(BeanUtils.toBean(model, ModelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得模型分页")
    @PreAuthorize("@ss.hasPermission('ai:model:query')")
    public CommonResult<PageResult<ModelRespVO>> getModelPage(@Valid ModelPageReqVO pageReqVO) {
        PageResult<ModelDO> pageResult = modelService.getModelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ModelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出模型 Excel")
    @PreAuthorize("@ss.hasPermission('ai:model:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportModelExcel(@Valid ModelPageReqVO pageReqVO,
                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelDO> list = modelService.getModelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "模型.xls", "数据", ModelRespVO.class,
                BeanUtils.toBean(list, ModelRespVO.class));
    }

}
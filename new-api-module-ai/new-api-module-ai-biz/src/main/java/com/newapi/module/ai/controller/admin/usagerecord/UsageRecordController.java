package com.newapi.module.ai.controller.admin.usagerecord;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordPageReqVO;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordRespVO;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usagerecord.UsageRecordDO;
import com.newapi.module.ai.service.usagerecord.UsageRecordService;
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

@Tag(name = "管理后台 - 使用日志")
@RestController
@RequestMapping("/ai/usage-record")
@Validated
public class UsageRecordController {

    @Resource
    private UsageRecordService usageRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建使用日志")
    @PreAuthorize("@ss.hasPermission('ai:usage-record:create')")
    public CommonResult<Long> createUsageRecord(@Valid @RequestBody UsageRecordSaveReqVO createReqVO) {
        return success(usageRecordService.createUsageRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新使用日志")
    @PreAuthorize("@ss.hasPermission('ai:usage-record:update')")
    public CommonResult<Boolean> updateUsageRecord(@Valid @RequestBody UsageRecordSaveReqVO updateReqVO) {
        usageRecordService.updateUsageRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除使用日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:usage-record:delete')")
    public CommonResult<Boolean> deleteUsageRecord(@RequestParam("id") Long id) {
        usageRecordService.deleteUsageRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得使用日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:usage-record:query')")
    public CommonResult<UsageRecordRespVO> getUsageRecord(@RequestParam("id") Long id) {
        UsageRecordDO usageRecord = usageRecordService.getUsageRecord(id);
        return success(BeanUtils.toBean(usageRecord, UsageRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得使用日志分页")
    @PreAuthorize("@ss.hasPermission('ai:usage-record:query')")
    public CommonResult<PageResult<UsageRecordRespVO>> getUsageRecordPage(@Valid UsageRecordPageReqVO pageReqVO) {
        PageResult<UsageRecordDO> pageResult = usageRecordService.getUsageRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, UsageRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出使用日志 Excel")
    @PreAuthorize("@ss.hasPermission('ai:usage-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportUsageRecordExcel(@Valid UsageRecordPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<UsageRecordDO> list = usageRecordService.getUsageRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "使用日志.xls", "数据", UsageRecordRespVO.class,
                BeanUtils.toBean(list, UsageRecordRespVO.class));
    }

}
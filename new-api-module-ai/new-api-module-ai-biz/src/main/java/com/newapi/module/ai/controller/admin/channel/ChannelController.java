package com.newapi.module.ai.controller.admin.channel;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelPageReqVO;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelRespVO;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelSaveReqVO;
import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import com.newapi.module.ai.service.channel.ChannelService;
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

@Tag(name = "管理后台 - 渠道")
@RestController
@RequestMapping("/ai/channel")
@Validated
public class ChannelController {

    @Resource
    private ChannelService channelService;

    @PostMapping("/create")
    @Operation(summary = "创建渠道")
    @PreAuthorize("@ss.hasPermission('ai:channel:create')")
    public CommonResult<Long> createChannel(@Valid @RequestBody ChannelSaveReqVO createReqVO) {
        return success(channelService.createChannel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新渠道")
    @PreAuthorize("@ss.hasPermission('ai:channel:update')")
    public CommonResult<Boolean> updateChannel(@Valid @RequestBody ChannelSaveReqVO updateReqVO) {
        channelService.updateChannel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除渠道")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:channel:delete')")
    public CommonResult<Boolean> deleteChannel(@RequestParam("id") Long id) {
        channelService.deleteChannel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得渠道")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:channel:query')")
    public CommonResult<ChannelRespVO> getChannel(@RequestParam("id") Long id) {
        ChannelDO channel = channelService.getChannel(id);
        return success(BeanUtils.toBean(channel, ChannelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得渠道分页")
    @PreAuthorize("@ss.hasPermission('ai:channel:query')")
    public CommonResult<PageResult<ChannelRespVO>> getChannelPage(@Valid ChannelPageReqVO pageReqVO) {
        PageResult<ChannelDO> pageResult = channelService.getChannelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ChannelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出渠道 Excel")
    @PreAuthorize("@ss.hasPermission('ai:channel:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportChannelExcel(@Valid ChannelPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ChannelDO> list = channelService.getChannelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "渠道.xls", "数据", ChannelRespVO.class,
                BeanUtils.toBean(list, ChannelRespVO.class));
    }

}
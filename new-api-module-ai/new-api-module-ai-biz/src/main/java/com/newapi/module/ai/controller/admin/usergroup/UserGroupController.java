package com.newapi.module.ai.controller.admin.usergroup;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupPageReqVO;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupRespVO;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.service.usergroup.UserGroupService;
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

@Tag(name = "管理后台 - 用户分组")
@RestController
@RequestMapping("/ai/user-group")
@Validated
public class UserGroupController {

    @Resource
    private UserGroupService userGroupService;

    @PostMapping("/create")
    @Operation(summary = "创建用户分组")
    @PreAuthorize("@ss.hasPermission('ai:user-group:create')")
    public CommonResult<Long> createUserGroup(@Valid @RequestBody UserGroupSaveReqVO createReqVO) {
        return success(userGroupService.createUserGroup(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新用户分组")
    @PreAuthorize("@ss.hasPermission('ai:user-group:update')")
    public CommonResult<Boolean> updateUserGroup(@Valid @RequestBody UserGroupSaveReqVO updateReqVO) {
        userGroupService.updateUserGroup(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除用户分组")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:user-group:delete')")
    public CommonResult<Boolean> deleteUserGroup(@RequestParam("id") Long id) {
        userGroupService.deleteUserGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得用户分组")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:user-group:query')")
    public CommonResult<UserGroupRespVO> getUserGroup(@RequestParam("id") Long id) {
        UserGroupDO userGroup = userGroupService.getUserGroup(id);
        return success(BeanUtils.toBean(userGroup, UserGroupRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得用户分组分页")
    @PreAuthorize("@ss.hasPermission('ai:user-group:query')")
    public CommonResult<PageResult<UserGroupRespVO>> getUserGroupPage(@Valid UserGroupPageReqVO pageReqVO) {
        PageResult<UserGroupDO> pageResult = userGroupService.getUserGroupPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, UserGroupRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出用户分组 Excel")
    @PreAuthorize("@ss.hasPermission('ai:user-group:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportUserGroupExcel(@Valid UserGroupPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<UserGroupDO> list = userGroupService.getUserGroupPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "用户分组.xls", "数据", UserGroupRespVO.class,
                BeanUtils.toBean(list, UserGroupRespVO.class));
    }

}
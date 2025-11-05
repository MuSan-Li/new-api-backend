package com.newapi.module.ai.controller.admin.usergrouprelation;

import com.newapi.framework.apilog.core.annotation.ApiAccessLog;
import com.newapi.framework.common.pojo.CommonResult;
import com.newapi.framework.common.pojo.PageParam;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.excel.core.util.ExcelUtils;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationPageReqVO;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationRespVO;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergrouprelation.UserGroupRelationDO;
import com.newapi.module.ai.service.usergrouprelation.UserGroupRelationService;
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

@Tag(name = "管理后台 - 用户分组关联")
@RestController
@RequestMapping("/ai/user-group-relation")
@Validated
public class UserGroupRelationController {

    @Resource
    private UserGroupRelationService userGroupRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建用户分组关联")
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:create')")
    public CommonResult<Long> createUserGroupRelation(@Valid @RequestBody UserGroupRelationSaveReqVO createReqVO) {
        return success(userGroupRelationService.createUserGroupRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新用户分组关联")
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:update')")
    public CommonResult<Boolean> updateUserGroupRelation(@Valid @RequestBody UserGroupRelationSaveReqVO updateReqVO) {
        userGroupRelationService.updateUserGroupRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除用户分组关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:delete')")
    public CommonResult<Boolean> deleteUserGroupRelation(@RequestParam("id") Long id) {
        userGroupRelationService.deleteUserGroupRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得用户分组关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:query')")
    public CommonResult<UserGroupRelationRespVO> getUserGroupRelation(@RequestParam("id") Long id) {
        UserGroupRelationDO userGroupRelation = userGroupRelationService.getUserGroupRelation(id);
        return success(BeanUtils.toBean(userGroupRelation, UserGroupRelationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得用户分组关联分页")
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:query')")
    public CommonResult<PageResult<UserGroupRelationRespVO>> getUserGroupRelationPage(@Valid UserGroupRelationPageReqVO pageReqVO) {
        PageResult<UserGroupRelationDO> pageResult = userGroupRelationService.getUserGroupRelationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, UserGroupRelationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出用户分组关联 Excel")
    @PreAuthorize("@ss.hasPermission('ai:user-group-relation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportUserGroupRelationExcel(@Valid UserGroupRelationPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<UserGroupRelationDO> list = userGroupRelationService.getUserGroupRelationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "用户分组关联.xls", "数据", UserGroupRelationRespVO.class,
                BeanUtils.toBean(list, UserGroupRelationRespVO.class));
    }

}
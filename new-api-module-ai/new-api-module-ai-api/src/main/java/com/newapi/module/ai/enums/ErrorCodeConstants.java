package com.newapi.module.ai.enums;

import com.newapi.framework.common.exception.ErrorCode;

/**
 * AI 错误码枚举类
 * <p>
 * ai 系统，使用 1-040-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== API 密钥 1-040-000-000 ==========
    ErrorCode API_KEY_NOT_EXISTS = new ErrorCode(1_040_000_000, "API 密钥不存在");
    ErrorCode API_KEY_DISABLE = new ErrorCode(1_040_000_001, "API 密钥已禁用！");

    // ========== API 模型 1-040-001-000 ==========
    ErrorCode MODEL_NOT_EXISTS = new ErrorCode(1_040_001_000, "模型不存在!");
    ErrorCode MODEL_DISABLE = new ErrorCode(1_040_001_001, "模型({})已禁用!");
    ErrorCode MODEL_DEFAULT_NOT_EXISTS = new ErrorCode(1_040_001_002, "操作失败，找不到默认模型");
    ErrorCode MODEL_USE_TYPE_ERROR = new ErrorCode(1_040_001_003, "操作失败，该模型的模型类型不正确");
    ErrorCode MODEL_PRICE_NOT_EXISTS = new ErrorCode(1_040_001_004, "操作失败，该模型({})的价格未配置！");

    // ========== API 聊天角色 1-040-002-000 ==========
    ErrorCode CHAT_ROLE_NOT_EXISTS = new ErrorCode(1_040_002_000, "聊天角色不存在");
    ErrorCode CHAT_ROLE_DISABLE = new ErrorCode(1_040_001_001, "聊天角色({})已禁用!");

    // ========== API 聊天会话 1-040-003-000 ==========
    ErrorCode CHAT_CONVERSATION_NOT_EXISTS = new ErrorCode(1_040_003_000, "对话不存在!");
    ErrorCode CHAT_CONVERSATION_MODEL_ERROR = new ErrorCode(1_040_003_001, "操作失败，该聊天模型的配置不完整");

    // ========== API 聊天消息 1-040-004-000 ==========
    ErrorCode CHAT_MESSAGE_NOT_EXIST = new ErrorCode(1_040_004_000, "消息不存在!");
    ErrorCode CHAT_STREAM_ERROR = new ErrorCode(1_040_004_001, "对话生成异常!");

    // ========== API 绘画 1-040-005-000 ==========
    ErrorCode IMAGE_NOT_EXISTS = new ErrorCode(1_040_005_000, "图片不存在!");
    ErrorCode IMAGE_MIDJOURNEY_SUBMIT_FAIL = new ErrorCode(1_040_005_001, "Midjourney 提交失败!原因：{}");
    ErrorCode IMAGE_CUSTOM_ID_NOT_EXISTS = new ErrorCode(1_040_005_002, "Midjourney 按钮 customId 不存在! {}");

    // ========== API 音乐 1-040-006-000 ==========
    ErrorCode MUSIC_NOT_EXISTS = new ErrorCode(1_040_006_000, "音乐不存在!");

    // ========== API 写作 1-040-007-000 ==========
    ErrorCode WRITE_NOT_EXISTS = new ErrorCode(1_040_007_000, "作文不存在!");
    ErrorCode WRITE_STREAM_ERROR = new ErrorCode(1_040_07_001, "写作生成异常!");

    // ========== API 思维导图 1-040-008-000 ==========
    ErrorCode MIND_MAP_NOT_EXISTS = new ErrorCode(1_040_008_000, "思维导图不存在!");

    // ========== API 知识库 1-040-009-000 ==========
    ErrorCode KNOWLEDGE_NOT_EXISTS = new ErrorCode(1_040_009_000, "知识库不存在!");

    ErrorCode KNOWLEDGE_DOCUMENT_NOT_EXISTS = new ErrorCode(1_040_009_101, "文档不存在!");
    ErrorCode KNOWLEDGE_DOCUMENT_FILE_EMPTY = new ErrorCode(1_040_009_102, "文档内容为空!");
    ErrorCode KNOWLEDGE_DOCUMENT_FILE_DOWNLOAD_FAIL = new ErrorCode(1_040_009_102, "文件下载失败!");
    ErrorCode KNOWLEDGE_DOCUMENT_FILE_READ_FAIL = new ErrorCode(1_040_009_102, "文档加载失败!");

    ErrorCode KNOWLEDGE_SEGMENT_NOT_EXISTS = new ErrorCode(1_040_009_202, "段落不存在!");
    ErrorCode KNOWLEDGE_SEGMENT_CONTENT_TOO_LONG = new ErrorCode(1_040_009_203, "内容 Token 数为 {}，超过最大限制 {}");

    // ========== AI 工具 1-040-010-000 ==========
    ErrorCode TOOL_NOT_EXISTS = new ErrorCode(1_040_010_000, "工具不存在");
    ErrorCode TOOL_NAME_NOT_EXISTS = new ErrorCode(1_040_010_001, "工具({})找不到 Bean");

    // ========== AI 工作流 1-040-011-000 ==========
    ErrorCode WORKFLOW_NOT_EXISTS = new ErrorCode(1_040_011_000, "工作流不存在");
    ErrorCode WORKFLOW_CODE_EXISTS = new ErrorCode(1_040_011_001, "工作流标识已存在");


    ErrorCode USER_GROUP_NOT_EXISTS = new ErrorCode(1_040_014_001, "用户分组不存在");
    ErrorCode USER_GROUP_RELATION_NOT_EXISTS = new ErrorCode(1_040_015_001, "用户分组关联不存在");
    ErrorCode CHANNEL_NOT_EXISTS = new ErrorCode(1_040_016_001, "渠道不存在");
    ErrorCode API_TOKEN_NOT_EXISTS = new ErrorCode(1_040_017_001, "API令牌不存在");
    ErrorCode API_TOKEN_DISABLED = new ErrorCode(1_040_017_002, "API令牌已禁用");
    ErrorCode API_TOKEN_EXPIRED = new ErrorCode(1_040_017_003, "API令牌已过期");
    ErrorCode API_TOKEN_MODEL_NOT_ALLOWED = new ErrorCode(1_040_017_004, "API令牌无权访问该模型");
    ErrorCode API_TOKEN_INSUFFICIENT_QUOTA = new ErrorCode(1_040_017_005, "API令牌额度不足");
    ErrorCode API_TOKEN_INVALID = new ErrorCode(1_040_017_006, "API令牌非法");
    ErrorCode USER_QUOTA_INSUFFICIENT = new ErrorCode(1_040_017_006, "用户配额不足");
    ErrorCode USAGE_RECORD_NOT_EXISTS = new ErrorCode(1_040_018_001, "使用日志不存在");
    ErrorCode MODEL_GROUP_ACCESS_NOT_EXISTS = new ErrorCode(1_040_019_001, "模型分组访问权限不存在");

    ErrorCode COMMON_CONFIG_NOT_EXISTS = new ErrorCode(1_040_020_001, "参数配置不存在");

    // ========== 用户分组相关 1002016000 ==========
    ErrorCode USER_GROUP_DISABLED = new ErrorCode(1002016001, "用户分组已禁用");
    ErrorCode USER_GROUP_NOT_ALLOWED = new ErrorCode(1002016002, "无权使用该用户分组");

}

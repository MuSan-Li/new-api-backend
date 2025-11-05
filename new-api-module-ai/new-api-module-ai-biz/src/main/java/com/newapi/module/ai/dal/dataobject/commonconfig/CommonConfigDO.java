package com.newapi.module.ai.dal.dataobject.commonconfig;

import com.newapi.framework.common.util.json.JsonUtils;
import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.newapi.module.ai.dal.dataobject.commonconfig.config.CommonConfigBase;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 参数配置 DO
 *
 * @author 芋道源码
 */
@TableName("ai_common_config")
@KeySequence("ai_common_config_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommonConfigDO extends BaseDO {

    /**
     * 参数主键
     */
    @TableId
    private Integer id;
    /**
     * 参数分组
     */
    private String category;
    /**
     * 分组名称
     */
    private String categoryName;
    /**
     * 参数类型
     * <p>
     * 枚举 {@link CommonConfigTypeEnum}
     */
    private Integer type;
    /**
     * 参数名称
     */
    private String name;
    /**
     * 参数键名
     */
    private String configKey;
    /**
     * 参数键值，JSON 格式
     */
    private String value;
    /**
     * 是否可见
     */
    private Boolean visible;
    /**
     * 备注
     */
    private String remark;

    public <T extends CommonConfigBase> T getConfig(Class<T> valueClass) {
        return JsonUtils.parseObject(value, valueClass);
    }

    public void setConfig(CommonConfigBase config) {
        this.value = JsonUtils.toJsonString(config);
    }

}
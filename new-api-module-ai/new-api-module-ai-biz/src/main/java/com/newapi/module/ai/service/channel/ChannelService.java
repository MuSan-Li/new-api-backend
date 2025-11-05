package com.newapi.module.ai.service.channel;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelPageReqVO;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelSaveReqVO;
import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 渠道 Service 接口
 *
 * @author 芋道源码
 */
public interface ChannelService {

    /**
     * 创建渠道
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createChannel(@Valid ChannelSaveReqVO createReqVO);

    /**
     * 更新渠道
     *
     * @param updateReqVO 更新信息
     */
    void updateChannel(@Valid ChannelSaveReqVO updateReqVO);

    /**
     * 删除渠道
     *
     * @param id 编号
     */
    void deleteChannel(Long id);

    /**
     * 获得渠道
     *
     * @param id 编号
     * @return 渠道
     */
    ChannelDO getChannel(Long id);

    /**
     * 获得渠道分页
     *
     * @param pageReqVO 分页查询
     * @return 渠道分页
     */
    PageResult<ChannelDO> getChannelPage(ChannelPageReqVO pageReqVO);

    /**
     * 获取所有启用的渠道
     *
     * @return 启用的渠道列表
     */
    Flux<ChannelDO> getAllEnabledChannels();

    /**
     * 根据ID获取渠道
     *
     * @param id 渠道ID
     * @return 渠道信息
     */
    Mono<ChannelDO> getChannelById(Long id);

    /**
     * 获取指定类型的所有启用渠道
     *
     * @param type 渠道类型
     * @return 启用的渠道列表
     */
    Flux<ChannelDO> getEnabledChannelsByType(Long type);

    /**
     * 获取支持指定模型的所有启用渠道
     *
     * @param modelName 模型名称
     * @return 支持该模型的启用渠道列表
     */
    Flux<ChannelDO> getEnabledChannelsByModel(String modelName);

    /**
     * 添加新渠道
     *
     * @param channel 渠道信息
     * @return 添加后的渠道信息
     */
    Mono<ChannelDO> addChannel(ChannelDO channel);

    /**
     * 更新渠道信息
     *
     * @param id      渠道ID
     * @param channel 更新的渠道信息
     * @return 更新后的渠道信息
     */
    Mono<ChannelDO> updateChannel(Long id, ChannelDO channel);

    /**
     * 切换渠道状态
     *
     * @param id      渠道ID
     * @param enabled 是否启用
     * @return 更新后的渠道信息
     */
    Mono<ChannelDO> toggleChannelStatus(Long id, Boolean enabled);

    /**
     * 更新渠道权重
     *
     * @param id     渠道ID
     * @param weight 新的权重值
     * @return 更新后的渠道信息
     */
    Mono<ChannelDO> updateChannelWeight(Long id, Long weight);

    /**
     * 根据模型名称随机选择一个启用的渠道（基于权重）
     *
     * @param modelName 模型名称
     * @return 选中的渠道信息
     */
    Mono<ChannelDO> selectChannelByModelWithWeightedRandom(String modelName);
}
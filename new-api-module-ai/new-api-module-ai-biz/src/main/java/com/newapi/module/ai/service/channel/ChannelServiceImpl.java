package com.newapi.module.ai.service.channel;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.json.JsonUtils;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelPageReqVO;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelSaveReqVO;
import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import com.newapi.module.ai.dal.mysql.channel.ChannelMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Random;
import java.util.Set;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 渠道 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ChannelServiceImpl implements ChannelService {

    @Resource
    private ChannelMapper channelMapper;

    @Override
    public Long createChannel(ChannelSaveReqVO createReqVO) {
        // 插入
        ChannelDO channel = BeanUtils.toBean(createReqVO, ChannelDO.class);
        channelMapper.insert(channel);
        // 返回
        return channel.getId();
    }

    @Override
    public void updateChannel(ChannelSaveReqVO updateReqVO) {
        // 校验存在
        validateChannelExists(updateReqVO.getId());
        // 更新
        ChannelDO updateObj = BeanUtils.toBean(updateReqVO, ChannelDO.class);
        channelMapper.updateById(updateObj);
    }

    @Override
    public void deleteChannel(Long id) {
        // 校验存在
        validateChannelExists(id);
        // 删除
        channelMapper.deleteById(id);
    }

    @Override
    public ChannelDO getChannel(Long id) {
        return channelMapper.selectById(id);
    }

    @Override
    public PageResult<ChannelDO> getChannelPage(ChannelPageReqVO pageReqVO) {
        return channelMapper.selectPage(pageReqVO);
    }

    @Override
    public Flux<ChannelDO> getAllEnabledChannels() {
        // 查询所有启用的渠道
        List<ChannelDO> channels = channelMapper.selectList(
                new LambdaQueryWrapper<ChannelDO>()
                        .eq(ChannelDO::getStatus, 1));
        return Flux.fromIterable(channels);
    }

    @Override
    public Mono<ChannelDO> getChannelById(Long id) {
        return Mono.justOrEmpty(channelMapper.selectById(id));
    }

    @Override
    public Flux<ChannelDO> getEnabledChannelsByType(Long type) {
        List<ChannelDO> channels = channelMapper.selectList(
                new LambdaQueryWrapper<ChannelDO>()
                        .eq(ChannelDO::getType, type)
                        .eq(ChannelDO::getStatus, 1));
        return Flux.fromIterable(channels);
    }

    @Override
    public Flux<ChannelDO> getEnabledChannelsByModel(String modelName) {
        List<ChannelDO> channels = channelMapper.selectList(
                new LambdaQueryWrapper<ChannelDO>()
                        .eq(ChannelDO::getStatus, 1));
        // 过滤支持指定模型的渠道
        List<ChannelDO> supportedChannels = channels.stream()
                .filter(channel -> {
                    Set<String> models = JsonUtils.parseObject(channel.getModels(), Set.class);
                    return models != null && models.contains(modelName);
                })
                .toList();
        return Flux.fromIterable(supportedChannels);
    }

    @Override
    public Mono<ChannelDO> addChannel(ChannelDO channel) {
        channelMapper.insert(channel);
        return Mono.just(channel);
    }

    @Override
    public Mono<ChannelDO> updateChannel(Long id, ChannelDO channel) {
        // 校验存在
        validateChannelExists(id);
        // 更新
        channel.setId(id);
        channelMapper.updateById(channel);
        return Mono.just(channel);
    }

    @Override
    public Mono<ChannelDO> toggleChannelStatus(Long id, Boolean enabled) {
        // 校验存在
        ChannelDO channelDO = validateChannelExists(id);
        // 更新状态
        channelDO.setStatus(enabled ? 1 : 0);
        channelMapper.updateById(channelDO);
        return Mono.just(channelDO);
    }

    @Override
    public Mono<ChannelDO> updateChannelWeight(Long id, Long weight) {
        // 校验存在
        ChannelDO channelDO = validateChannelExists(id);
        // 更新权重
        channelDO.setWeight(weight);
        channelMapper.updateById(channelDO);
        return Mono.just(channelDO);
    }

    @Override
    public Mono<ChannelDO> selectChannelByModelWithWeightedRandom(String modelName) {
        // 1. 获取所有支持该模型的启用渠道
        return getEnabledChannelsByModel(modelName)
                .collectList()
                .flatMap(channels -> {
                    if (channels.isEmpty()) {
                        return Mono.empty();
                    }

                    // 2. 找出最高优先级
                    int highestPriority = channels.stream()
                            .mapToInt(channel -> channel.getPriority() != null ? channel.getPriority() : 0)
                            .max()
                            .orElse(0);

                    // 3. 筛选出最高优先级的渠道
                    List<ChannelDO> highestPriorityChannels = channels.stream()
                            .filter(channel -> (channel.getPriority() != null ? channel.getPriority() : 0) == highestPriority)
                            .toList();

                    // 4. 如果只有一个最高优先级渠道，直接返回
                    if (highestPriorityChannels.size() == 1) {
                        return Mono.just(highestPriorityChannels.get(0));
                    }

                    // 5. 多个相同优先级的渠道，按权重随机选择
                    long totalWeight = highestPriorityChannels.stream()
                            .mapToLong(channel -> channel.getWeight() != null ? channel.getWeight() : 0L)
                            .sum();

                    long randomWeight = new Random().nextLong(totalWeight);
                    long currentWeight = 0;
                    for (ChannelDO channel : highestPriorityChannels) {
                        currentWeight += channel.getWeight() != null ? channel.getWeight() : 0L;
                        if (randomWeight < currentWeight) {
                            return Mono.just(channel);
                        }
                    }
                    // 如果没有选中（理论上不会发生），返回最后一个
                    return Mono.just(highestPriorityChannels.get(highestPriorityChannels.size() - 1));
                });
    }

    private ChannelDO validateChannelExists(Long id) {
        ChannelDO channelDO = channelMapper.selectById(id);
        if (channelDO == null) {
            throw exception(CHANNEL_NOT_EXISTS);
        }
        return channelDO;
    }
}
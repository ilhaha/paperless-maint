package com.ilhaha.paperlessmaint.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilhaha.paperlessmaint.model.entity.Elevator;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author ilhaha
 * @Create 2025/10/25 16:47
 */
@Mapper
public interface ElevatorMapper extends BaseMapper<Elevator> {

    String getMaxEMCode();

}

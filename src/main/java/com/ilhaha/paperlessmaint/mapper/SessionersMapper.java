package com.ilhaha.paperlessmaint.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilhaha.paperlessmaint.model.entity.Organization;
import com.ilhaha.paperlessmaint.model.entity.Sessioners;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author ilhaha
 * @Create 2025/10/24 19:43
 */
@Mapper
public interface SessionersMapper extends BaseMapper<Sessioners> {
}

package com.ilhaha.paperlessmaint.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilhaha.paperlessmaint.model.entity.Person;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author ilhaha
 * @Create 2025/10/24 20:18
 */
@Mapper
public interface PersonMapper extends BaseMapper<Person> {
}

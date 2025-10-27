package com.ilhaha.paperlessmaint.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilhaha.paperlessmaint.model.entity.Organization;
import com.ilhaha.paperlessmaint.model.dto.ChinaAddressDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface OrganizationMapper extends BaseMapper<Organization> {

    ChinaAddressDTO getAddress(@Param("addressCode") String addressCode);

    Organization selectCountByName(@Param("organizationName") String organizationName,@Param("orgType") Integer orgType);

    void insertEleMTOrg(@Param("id") Long id);

    void insertEleUseOrg(@Param("id") Long id);

}

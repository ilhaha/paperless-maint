package com.ilhaha.paperlessmaint.model.dto;

import lombok.Data;

/**
 * @author ilhaha
 * @Create 2025/10/24 18:41
 */

public class ChinaAddressDTO {

    private Integer id;

    private String privateName;

    private String cityName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPrivateName() {
        return privateName;
    }

    public void setPrivateName(String privateName) {
        this.privateName = privateName;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
}

package com.truper.crudorders.converter;

import com.truper.crudorders.dto.OfficeDTO;
import com.truper.crudorders.entity.OfficeEntity;

public class OfficeConverter {

    public static OfficeDTO toDTO(OfficeEntity office){
        OfficeDTO dto = new OfficeDTO();
        dto.setId(office.getId());
        dto.setName(office.getName());
        return dto;
    }
}

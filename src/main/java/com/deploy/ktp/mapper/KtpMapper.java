package com.deploy.ktp.mapper;

import com.deploy.ktp.dto.KtpDTO;
import com.deploy.ktp.entity.Ktp;
import org.springframework.stereotype.Component;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
@Component
public class KtpMapper {
    public KtpDTO toDTO(Ktp entity) {
        if (entity == null) return null;

        KtpDTO dto = new KtpDTO();
        dto.setId(entity.getId());
        dto.setNomorKtp(entity.getNomorKtp());
        dto.setNamaLengkap(entity.getNamaLengkap());
        dto.setAlamat(entity.getAlamat());
        dto.setTanggalLahir(entity.getTanggalLahir());
        dto.setJenisKelamin(entity.getJenisKelamin());
        return dto;
    }


    public Ktp toEntity(KtpDTO dto) {
        if (dto == null) return null;

        Ktp entity = new Ktp();
        entity.setId(dto.getId());
        entity.setNomorKtp(dto.getNomorKtp());
        entity.setNamaLengkap(dto.getNamaLengkap());
        entity.setAlamat(dto.getAlamat());
        entity.setTanggalLahir(dto.getTanggalLahir());
        entity.setJenisKelamin(dto.getJenisKelamin());
        return entity;
    }
}

package com.bookelle.model.dto;

import com.bookelle.model.Clinic;

public record ClinicDto(
        Long id,
        String name,
        String address,
        String phoneNumber,
        String email,
        String websiteUrl,
        String description,
        String nip,
        String city,
        Double latitude,
        Double longitude,
        boolean acceptsOnlineReservations
) {
    public static ClinicDto toDTO(Clinic clinic) {
        return new ClinicDto(
                clinic.getId(),
                clinic.getName(),
                clinic.getAddress(),
                clinic.getPhoneNumber(),
                clinic.getEmail(),
                clinic.getWebsiteUrl(),
                clinic.getDescription(),
                clinic.getNip(),
                clinic.getCity(),
                clinic.getLatitude(),
                clinic.getLongitude(),
                clinic.isAcceptsOnlineReservations()

        );
    }
}

package com.carla.vendasapi.dto.response;

import java.time.LocalDateTime;

public record OtpResponse(
        String codigo,
        LocalDateTime expiraEm
) {
}

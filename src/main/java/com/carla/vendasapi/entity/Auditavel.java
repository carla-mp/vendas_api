package com.carla.vendasapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Getter
@Setter
@MappedSuperclass
public abstract class Auditavel {

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime atualizadoEm;

    @Column(nullable = false, updatable = false, length = 100)
    private String criadoPor;

    @Column(nullable = false, length = 100)
    private String atualizadoPor;

    @PrePersist
    protected void antesDeCriar() {
        String usuarioAtual = obterUsuarioAtual();
        criadoPor = usuarioAtual;
        atualizadoPor = usuarioAtual;
    }

    @PreUpdate
    protected void antesDeAtualizar() {
        atualizadoPor = obterUsuarioAtual();
    }

    private String obterUsuarioAtual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            return "sistema";
        }

        return authentication.getName();
    }
}

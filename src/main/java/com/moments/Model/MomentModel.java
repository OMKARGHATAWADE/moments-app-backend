package com.moments.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MomentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Please Provide the Title")
    @Column(nullable = false)
    private String title;


    @NotBlank(message = "Please Provide description")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    private String location;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserModel user;


    @PrePersist
    private void prePersist(){
        this.createdAt = LocalDateTime.now();
    }
}

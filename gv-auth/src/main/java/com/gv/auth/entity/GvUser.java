package com.gv.auth.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gv_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GvUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;
}
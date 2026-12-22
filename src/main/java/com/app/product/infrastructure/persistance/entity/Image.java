package com.app.product.infrastructure.persistance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private String originalFileName;
    private String fileExtension;
    @OneToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
}

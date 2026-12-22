package com.app.product.domain.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class Image {

    private Long id;
    private String fileName;
    private String originalFileName;
    private String fileExtension;
    private Long productId;

}

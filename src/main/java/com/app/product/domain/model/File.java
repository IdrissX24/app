package com.app.product.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class File {

    private Long id;
    private String fileName;
    private String originalFileName;
    private String filePath;
    private Integer fileSize;
    private String fileExtension;
    private Long productId;

}

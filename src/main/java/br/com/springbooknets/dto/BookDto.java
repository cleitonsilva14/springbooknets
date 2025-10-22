package br.com.springbooknets.dto;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class BookDto {

    private UUID uuid;

    @NotEmpty
    private String title;

    @NotEmpty
    private String description;

    @PositiveOrZero
    private BigDecimal price;

    private LocalDate dateOfRelease;

    private List<String> imageURL;

}

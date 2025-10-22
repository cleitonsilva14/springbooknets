package br.com.springbooknets.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "title", nullable = false, unique = true)
    private String title;

    @Column(name = "description", nullable = true, columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "date_of_release")
    private LocalDate dateOfRelease;

    @ElementCollection(
            fetch = FetchType.LAZY
    )
    @CollectionTable(
            name = "tb_book_image",
            joinColumns = @JoinColumn(name = "book_id")
    )
    @Column(
            name = "image_url",
            length = 700
    )
    private List<String> imageURL = new ArrayList<>();


    @PrePersist
    private void prePersist(){
        if(Objects.isNull(dateOfRelease)){
            dateOfRelease = LocalDate.now();
        }
        if(Objects.isNull(price)){
            price = BigDecimal.ZERO;
        }
    }

}

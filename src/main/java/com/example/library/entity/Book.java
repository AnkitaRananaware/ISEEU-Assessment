package com.example.library.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String bookName;

    @Column(nullable=false)
    private String bookAuthorName;

    @Column(nullable=false)
    private Integer totalCopies;

    @Column(nullable=false)
    private Integer availableCopies;

    @Version
    private Long version; // optimistic locking


}


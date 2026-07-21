package com.fidan.library_api.dto;

public class BookResponseDTO {

    private Long id;
    private String title;
    private Double price;
    private Integer publicationYear;
    private String authorName;

    public BookResponseDTO() {
    }

    public BookResponseDTO(Long id, String title, Double price, Integer publicationYear, String authorName) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.publicationYear = publicationYear;
        this.authorName = authorName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
}
package com.bickynani.bookstall.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="books")
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 private String description;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal price;
 private String imageUrl;
 public Book(){} public Book(String t,String d,BigDecimal p,String i){title=t;description=d;price=p;imageUrl=i;}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
}

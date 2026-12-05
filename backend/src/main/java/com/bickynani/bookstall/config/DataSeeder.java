package com.bickynani.bookstall.config;
import com.bickynani.bookstall.entity.Book;
import com.bickynani.bookstall.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seedBooks(BookRepository repo){return args->{
  if(repo.count()==0){
   repo.save(new Book("అమరావతి కథలు","Amaravati Kathalu · Telugu short stories",new BigDecimal("220.00"),"images/cover1.svg"));
   repo.save(new Book("మహాప్రస్థానం","Mahaprasthanam · Sri Sri",new BigDecimal("280.00"),"images/cover2.svg"));
   repo.save(new Book("వేయి పడగలు","Veyi Padagalu · Vishwanatha Satyanarayana",new BigDecimal("450.00"),"images/cover3.svg"));
   repo.save(new Book("బారిస్టర్ పార్వతీశం","Barrister Parvateesam · Humour novel",new BigDecimal("190.00"),"images/cover4.svg"));
   repo.save(new Book("చివరకు మిగిలేది","Chivaraku Migiledi · Bucchibabu",new BigDecimal("240.00"),"images/cover5.svg"));
   repo.save(new Book("తెలుగు కథలు","Telugu Kathalu · Selected stories",new BigDecimal("160.00"),"images/cover6.svg"));
  }
 };}
}

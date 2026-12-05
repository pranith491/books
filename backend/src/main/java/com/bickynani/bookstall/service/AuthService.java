package com.bickynani.bookstall.service;
import com.bickynani.bookstall.dto.*;
import com.bickynani.bookstall.entity.User;
import com.bickynani.bookstall.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public Map<String,Object> register(AuthRequest r){
  if(users.findByEmail(r.getEmail()).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");
  User u=new User();u.setName(r.getName());u.setEmail(r.getEmail());u.setPassword(encoder.encode(r.getPassword()));users.save(u);
  return publicUser(u);
 }
 public Map<String,Object> login(LoginRequest r){
  User u=users.findByEmail(r.getEmail()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
  if(!encoder.matches(r.getPassword(),u.getPassword())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password");
  return publicUser(u);
 }
 private Map<String,Object> publicUser(User u){return Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail());}
}

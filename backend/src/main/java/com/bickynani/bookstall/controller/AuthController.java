package com.bickynani.bookstall.controller;
import com.bickynani.bookstall.dto.*;
import com.bickynani.bookstall.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service; public AuthController(AuthService s){service=s;}
 @PostMapping("/register") public Map<String,Object> register(@Valid @RequestBody AuthRequest r){return service.register(r);}
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody LoginRequest r){return service.login(r);}
}

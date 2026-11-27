package com.daas.seatgrabbackend.service.userService;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CsrfController {

  @GetMapping("/api/csrfT")
  public CsrfToken csrfToken(CsrfToken token) {
    return token;
  }

  @GetMapping("/api/http/csrf")
  public CsrfToken csrfTokenHttp(HttpServletRequest request) {
    return (CsrfToken) request.getAttribute("_csrf");
  }
}

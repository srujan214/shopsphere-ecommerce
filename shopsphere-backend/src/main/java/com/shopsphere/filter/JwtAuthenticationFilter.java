package com.shopsphere.filter;//this class act as security check point


import com.shopsphere.service.JwtService;//our existing class that verify JWTs and extract email address

import jakarta.servlet.FilterChain;//allow request to continue through the remaining filters (order profile)
import jakarta.servlet.ServletException;//represesnt errors
import jakarta.servlet.http.HttpServletRequest;//give us access to incoming HTTP request
import jakarta.servlet.http.HttpServletResponse;//represent the http response
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;//represset i/o errors during request processing
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import io.jsonwebtoken.JwtException;


public class JwtAuthenticationFilter extends OncePerRequestFilter {//inherit the class from existing spring framework
    //class
  private final JwtService jwtService;

  //constructor
  public JwtAuthenticationFilter(JwtService jwtService) {
      this.jwtService = jwtService;
  }

  @Override/*we are providing our own implimantation of the method inherited from the parent class*/
  /*protected is access modifier :-  it allow the method to be accessed by any class in a same package*/
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
  String authHeader = request.getHeader("Authorization");
  if (authHeader != null && authHeader.startsWith("Bearer ")) {

      String token = authHeader.substring(7);//substring is a string method in java ,it extract part of string
           //with index number .character at position 0-6 are removed remaining are jwt
      try {

          String email = jwtService.extractEmail(token);

          UsernamePasswordAuthenticationToken authentication =
                  new UsernamePasswordAuthenticationToken(
                          email,
                          null,
                          List.of()
                  );

          SecurityContextHolder.getContext().setAuthentication(authentication);

      } catch (JwtException | IllegalArgumentException e) {

          SecurityContextHolder.clearContext();

      }}
filterChain.doFilter(request, response);
  }
}

package com.herny.fitness.Security;


import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class AuthenticationCustomFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtils jwtUtils;
//    @Autowired
//    private UserDetailsService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String jwt=parseJwt(request);
            if (jwt!=null && jwtUtils.validateJwtToken(jwt)){
                System.out.println("TOKEN THERE: "+ jwt);
                String userName = jwtUtils.getUserNameFromToken(jwt);
//                UserDetails userDetails = userDetailsService.loadUserByUsername(userName);
                Claims claims = jwtUtils.getAllClaims(jwt);
                List<String> roles= claims.get("roles", List.class);

                List<GrantedAuthority> authorities = List.of();
                if (roles!=null) {

                            authorities=roles
                            .stream()
                            .map(role -> (GrantedAuthority) new SimpleGrantedAuthority(role))
                            .toList();
                }

                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userName,
                        null,
List.of());
//                        userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        filterChain.doFilter(request,
                response);
    }
    private String parseJwt(HttpServletRequest request){
        String jwt= jwtUtils.getJwtFormHeader(request);
        return jwt;
    }
}

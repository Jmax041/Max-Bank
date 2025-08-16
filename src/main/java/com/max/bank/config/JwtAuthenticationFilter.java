package com.max.bank.config;

import com.max.bank.dto.apiresponse.APIResponse;
import com.max.bank.service.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    private final JwtService jwtService;
    private final HandlerExceptionResolver handlerExceptionResolver;

    public JwtAuthenticationFilter(JwtService jwtService, HandlerExceptionResolver handlerExceptionResolver) {
        this.jwtService = jwtService;
        this.handlerExceptionResolver = handlerExceptionResolver;
    }

    private UsernamePasswordAuthenticationToken getAuthentication(String token) {
        String username = jwtService.extractUsername(token);
        Claims claims = jwtService.extractAllClaims(token);

        List<String> roles = claims.get("role", List.class); // Extract list of roles from token
        List<SimpleGrantedAuthority> authorities = roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList()); // Convert role strings to authorities

        return new UsernamePasswordAuthenticationToken(username, null, authorities);
    }


    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
            ) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request,response);
            logger.warn("The auth header might be null, this message came from JwTAuthenticationFilter");
            return;
        }
            final String jwt = authHeader.substring(7); //"Bearer "
            UsernamePasswordAuthenticationToken authentication = getAuthentication(jwt);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            try{
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.info(" {} '{}' authenticated successfully.", authentication.getAuthorities(), authentication.getName());
                filterChain.doFilter(request,response);
            } catch (Exception exception) {
                logger.warn("Authentication failed for {} '{}': {}", authentication.getAuthorities(), authentication.getName(), exception.getMessage());
                handlerExceptionResolver.resolveException(request,response,null,exception);
            }
    }
}

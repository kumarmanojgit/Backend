package com.manoj.Backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.util.List;
//Its purpose is to check if an incoming request has a valid JWT token and set the authentication in the Spring Security context if the token is valid.
public class JwtTokenValidator extends OncePerRequestFilter
{

    //doFilterInternal
    //This method is automatically called for each HTTP request.
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {
        //Gets the URL path of the request (e.g., /api/auth/login).
        String path = request.getServletPath();

        // JWT validation for public endpoints like signup and login.
        //Calls the next filter in the chain next request (filterChain.doFilter) and exits the method.
        if (path.equals("/api/auth/signup") || path.equals("/api/auth/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        //Reads the JWT token from the request header (usually Authorization).
        String jwt=request.getHeader(JwtConstant.JWT_HEADER);

        // header are in the form (BEARER JWT) (jwt token are after 7 char)
        if(jwt != null && jwt.startsWith("Bearer "))
        {
            jwt=jwt.substring(7);
            try {
                //Uses the secret key (SECRET_KEY) to verify the token signature.
                //If the token is valid, it extracts the claims (data inside the token, like email, roles, etc.).
                SecretKey key= Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());
                Claims claims= Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody();

                //Reads email and authorities (roles) from the token.
                //Converts the roles string into a list of GrantedAuthority objects for Spring Security.
                String email=String.valueOf(claims.get("email"));
                String authorities=String.valueOf(claims.get("authorities"));
                List<GrantedAuthority> auths= AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);

                //Creates a Spring Security Authentication object with:email,null,auths
                //Stores this authentication object in SecurityContextHolder, which tells Spring Security that the user is authenticated for this request.
                Authentication authentication= new UsernamePasswordAuthenticationToken(email, null, auths);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } catch (Exception e) {
                throw new BadCredentialsException("invalid token...");
            }
        }
        //Passes the request to the next filter or controller in the chain.
        filterChain.doFilter(request,response);
    }
}

//        Skips authentication for public endpoints like login/signup.
//        Reads the JWT from the request header.
//        Verifies the token signature using the secret key.
//        Extracts user email and roles from the token.
//        Sets the authentication in Spring Security context.
//        Throws BadCredentialsException if the token is invalid.
//        Allows the request to proceed if the token is valid.

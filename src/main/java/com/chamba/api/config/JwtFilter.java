package com.chamba.api.config;

import com.chamba.api.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        // 1. Revisamos si el cliente trae su gafete en el encabezado "Authorization"
        final String authorizationHeader = request.getHeader("Authorization");

        // 2. Los gafetes JWT siempre empiezan con la palabra "Bearer "
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String jwt = authorizationHeader.substring(7); // Cortamos la palabra "Bearer " para quedarnos solo con el código

            try {
                // 3. Desciframos el gafete para ver de quién es
                String email = jwtUtil.extraerEmail(jwt);

                // 4. Si el gafete es válido y no hay nadie más registrado en esta petición, lo dejamos pasar
                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email, null, new ArrayList<>());
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            } catch (Exception e) {
                // Si el gafete es falso o ya caducó, simplemente no hacemos nada y Spring lo bloqueará
                System.out.println("Gafete inválido o expirado");
            }
        }

        // 5. Continúa con la revisión
        chain.doFilter(request, response);
    }
}
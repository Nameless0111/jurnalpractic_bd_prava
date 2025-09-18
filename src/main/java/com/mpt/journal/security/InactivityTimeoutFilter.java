package com.mpt.journal.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class InactivityTimeoutFilter extends OncePerRequestFilter {

    private static final long MAX_INACTIVITY_MS = 3 * 60 * 1000L;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        long now = System.currentTimeMillis();

        if (session != null) {
            Object lastAccess = session.getAttribute("lastActivityTs");
            if (lastAccess instanceof Long lastTs) {
                if ((now - lastTs) > MAX_INACTIVITY_MS) {
                    session.invalidate();
                    response.sendRedirect("/login?timeout");
                    return;
                }
            }
            session.setAttribute("lastActivityTs", now);
        }

        filterChain.doFilter(request, response);
    }
}



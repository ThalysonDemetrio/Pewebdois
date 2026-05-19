package br.edu.ifpb.sistema_perguntas.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class SessionInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        
        // Rotas públicas (sem necessidade de sessão)
        if (isPublicRoute(requestURI)) {
            return true;
        }
        
        // Verifica se usuário tem sessão ativa
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        
        return true;
    }
    
    private boolean isPublicRoute(String uri) {
        return uri.startsWith("/login") 
                || uri.startsWith("/css/")
                || uri.startsWith("/js/")
                || uri.startsWith("/images/")
                || uri.equals("/")
                || uri.startsWith("/error");
    }
}

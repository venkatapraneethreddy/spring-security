package com.example.oAuth2.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomOAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private static final Logger log = LoggerFactory.getLogger(CustomOAuth2SuccessHandler.class);

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                         HttpServletResponse response,
                                         Authentication authentication) throws IOException, ServletException {

        if (authentication.getPrincipal() instanceof OAuth2User oAuth2User) {
            String name = oAuth2User.getName();
            Object email = oAuth2User.getAttribute("email");
            log.info("OAuth2 login succeeded for name='{}' email='{}'", name, email);
        } else {
            log.info("OAuth2 login succeeded for principal='{}'", authentication.getName());
        }

        // Redirect to a page that shows the logged-in user's details.
        response.sendRedirect("/me");
    }
}

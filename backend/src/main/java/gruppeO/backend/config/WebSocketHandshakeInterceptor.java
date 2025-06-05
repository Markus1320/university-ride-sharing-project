package gruppeO.backend.config;

import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

@Component
public class WebSocketHandshakeInterceptor implements HandshakeInterceptor {

                private final AuthenticationManager authMan;

                public WebSocketHandshakeInterceptor(AuthenticationManager authMan) {
                                this.authMan = authMan;
                }

                @Override
                public boolean beforeHandshake(
                                                ServerHttpRequest request,
                                                ServerHttpResponse response,
                                                WebSocketHandler wsHandler,
                                                Map<String, Object> attributes) throws Exception {

                                try {
                                                System.out.println("Inside Handshake:");
                                                String query = request.getURI().getRawQuery();
                                                String cred = java.net.URLDecoder.decode(query, StandardCharsets.UTF_8);
                                                String username = cred.split(":", 2)[0];
                                                String password = cred.split(":", 2)[1];

                                                System.out.println("Handshake:" + username + " " + password);
                                                UsernamePasswordAuthenticationToken authReq = new UsernamePasswordAuthenticationToken(
                                                                                username, password);
                                                Authentication auth = authMan.authenticate(authReq);
                                                SecurityContext sc = SecurityContextHolder.getContext();
                                                sc.setAuthentication(auth);
                                                return true;
                                } catch (Exception e) {
                                                response.setStatusCode(org.springframework.http.HttpStatus.FORBIDDEN);
                                                return false;
                                }
                }
                
                @Override
                public void afterHandshake(
                                                ServerHttpRequest request,
                                                ServerHttpResponse response,
                                                WebSocketHandler wsHandler,
                                                Exception exception) {
                }
}

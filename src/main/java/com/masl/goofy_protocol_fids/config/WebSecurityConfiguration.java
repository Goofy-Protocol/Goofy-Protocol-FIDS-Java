package com.masl.goofy_protocol_fids.config;

import com.masl.goofy_protocol_commons.config.BaseWebSecurityConfiguration;
import com.masl.goofy_protocol_fids.auth.GoofyAuthFilter;
import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;

@Configuration
public class WebSecurityConfiguration extends BaseWebSecurityConfiguration {
    public WebSecurityConfiguration(GoofyAuthFilter goofyAuthFilter, Environment env) {
        super(goofyAuthFilter, env);
    }

    @Override
    public HttpSecurity doFilter(HttpSecurity http, boolean testProfile, boolean devProfile) {
        return http
            .authorizeHttpRequests(auth -> {
                // Only for integration tests
                if (testProfile) {
                    auth
                        .requestMatchers("/fids-api/test/**").permitAll();
                }

                // Only for dev or integration tests
                if (testProfile || devProfile) {
                    auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/swagger-ui.html").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll();

                    // H2-Console
                    http.headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
                }

                // Streaming Responses
                auth.dispatcherTypeMatchers(DispatcherType.ASYNC).permitAll();

                // Default values
                auth
                    .requestMatchers("/").permitAll() // Redirect to Frontend
                    .requestMatchers("/short/**").permitAll() // Short Frontend Redirects
                    .requestMatchers("/fids-api/general/**").permitAll() // General Info of FIDS Server
                    .requestMatchers("/fids-api/register/**").permitAll() // Registration of Users
                    .requestMatchers("/fids-api/user/**").permitAll() // User Info, Lookup, Export, etc.
                    .requestMatchers("/fids-api/redirect/**").permitAll() // Redirect Links for Service Login/Config/Access

                    .requestMatchers("/fids-api/login-storage/**").permitAll() // Password/Keypair Storage
                    .requestMatchers("/fids-api/identity-storage/**").hasRole(ROLES.OUTSIDE_ENTITY) // Identity Keypair Storage for Services.

                    .requestMatchers("/fids-api/service-entry/**").hasRole(ROLES.REGISTERED_IDENTITY) // Service Entry Configuration

                    // TODO: Potentially change if I decide that access requests for public content do not need to be signed
                    .requestMatchers("/fids-api/service-bucket/**").hasRole(ROLES.OUTSIDE_ENTITY) // Service Bucket Access
                    .requestMatchers("/fids-api/service-table/**").hasRole(ROLES.OUTSIDE_ENTITY) // Service Table Access

                    .requestMatchers("/fids-api/admin/**").hasRole(ROLES.ADMIN)
                    .anyRequest().hasRole(ROLES.ADMIN);
            }
        );
    }
}


package com.example.jetty_jersey_spring_hh_hw.filter;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
@Provider
public class LoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        log.info("REQUEST {} {}",requestContext.getMethod(),requestContext.getUriInfo().getRequestUri());
        log.debug("HEADERS {}",requestContext.getHeaders());
        if(requestContext.hasEntity()){
            byte[] body = requestContext.getEntityStream().readAllBytes();
            log.info("BODY {}",new String(body));
            requestContext.setEntityStream(new ByteArrayInputStream(body));
        }
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
        log.info("RESPONSE {} {} -> {}",requestContext.getMethod(),
                requestContext.getUriInfo().getRequestUri(),
                responseContext.getStatus()
        );
    }
}


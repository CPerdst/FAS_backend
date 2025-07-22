package com.l1akr.fas_user.configuration.filter;

import jakarta.servlet.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
public class TestFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.debug("Filter init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.debug("Filter doFilter start");
        filterChain.doFilter(servletRequest, servletResponse);
        log.debug("Filter doFilter done");
    }

    @Override
    public void destroy() {
        log.debug("Filter destroy");
    }

}

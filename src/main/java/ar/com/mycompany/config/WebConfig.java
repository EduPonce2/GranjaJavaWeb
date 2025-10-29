package ar.com.mycompany.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templatemode.TemplateMode;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // SOLO estáticos. NO incluir templates acá.
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**").addResourceLocations(
                "classpath:/static/",
                "classpath:/public/",
                "classpath:/META-INF/resources/"
        );
    }

    // Paginado por defecto (lo que ya usabas)
    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        PageableHandlerMethodArgumentResolver r = new PageableHandlerMethodArgumentResolver();
        r.setFallbackPageable(PageRequest.of(0, 7));
        resolvers.add(r);
    }

    // Resolver EXTRA: habilita buscar vistas en cualquier carpeta de resources/
    // (por ejemplo "compradores/index", "lotes/edit", "cultivo/index", etc.)
    // El resolver DEFAULT de Spring Boot ya cubre templates/ primero.
    @Bean
    public SpringResourceTemplateResolver extraTemplateResolver(ApplicationContext ctx) {
        SpringResourceTemplateResolver r = new SpringResourceTemplateResolver();
        r.setApplicationContext(ctx);
        r.setPrefix("classpath:/");       // mira todo src/main/resources/**
        r.setSuffix(".html");
        r.setTemplateMode(TemplateMode.HTML);
        r.setCharacterEncoding("UTF-8");
        r.setCheckExistence(true);
        r.setCacheable(false);            // útil en desarrollo
        r.setOrder(20);                   // después del default (templates/ suele tener orden menor)
        return r;
    }
}



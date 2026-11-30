package io.github.cesarpcgoroban.springmultidbsync.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "io.github.cesarpcgoroban.springmultidbsync.origen.repository",
        entityManagerFactoryRef = "origenEntityManagerFactory",
        transactionManagerRef = "origenTransactionManager"
)
public class OrigenDbConfig {

    @Primary
    @Bean(name = "origenDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.origen")
    public DataSource origenDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Primary
    @Bean(name = "origenEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean origenEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("origenDataSource") DataSource dataSource) {

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "none");

        return builder
                .dataSource(dataSource)
                .packages("io.github.cesarpcgoroban.springmultidbsync.origen.model")
                .persistenceUnit("origenPU")
                .properties(properties)
                .build();
    }

    @Primary
    @Bean(name = "origenTransactionManager")
    public PlatformTransactionManager origenTransactionManager(
            @Qualifier("origenEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
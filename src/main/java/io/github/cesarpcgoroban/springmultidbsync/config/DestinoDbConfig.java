package io.github.cesarpcgoroban.springmultidbsync.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
        basePackages = "io.github.cesarpcgoroban.springmultidbsync.destino.repository",
        entityManagerFactoryRef = "destinoEntityManagerFactory",
        transactionManagerRef = "destinoTransactionManager"
)
public class DestinoDbConfig {

    @Bean(name = "destinoDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.destino")
    public DataSource destinoDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "destinoEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean destinoEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("destinoDataSource") DataSource dataSource) {

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "none");

        return builder
                .dataSource(dataSource)
                .packages("io.github.cesarpcgoroban.springmultidbsync.destino.model")
                .persistenceUnit("destinoPU")
                .properties(properties)
                .build();
    }

    @Bean(name = "destinoTransactionManager")
    public PlatformTransactionManager destinoTransactionManager(
            @Qualifier("destinoEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
package com.example.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.Repo.identity",
        entityManagerFactoryRef = "identityEntityManager",
        transactionManagerRef = "identityTransactionManager"
)
public class IdentityConfig {

    // ✅ PRIMARY DataSource (Identity Schema)
    @Primary
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.identity")
    public DataSource identityDataSource() {
        return DataSourceBuilder.create().build();
    }

    // ✅ EntityManager for Identity Schema
    @Primary
    @Bean
    public LocalContainerEntityManagerFactoryBean identityEntityManager() {

        LocalContainerEntityManagerFactoryBean emf =
                new LocalContainerEntityManagerFactoryBean();

        emf.setDataSource(identityDataSource());
        emf.setPackagesToScan("com.example.Model.identity");
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        emf.setPersistenceUnitName("identityUnit");

        Map<String, Object> jpaProps = new HashMap<>();
        jpaProps.put("hibernate.hbm2ddl.auto", "update");

        jpaProps.put("hibernate.hbm2ddl.auto", "update");
        jpaProps.put("hibernate.show_sql", "true");

        emf.setJpaPropertyMap(jpaProps);

        return emf;
    }

    // ✅ Transaction Manager for Identity Schema
    @Primary
    @Bean
    public JpaTransactionManager identityTransactionManager(
            @Qualifier("identityEntityManager")
            LocalContainerEntityManagerFactoryBean emf) {

        return new JpaTransactionManager(emf.getObject());
    }
}


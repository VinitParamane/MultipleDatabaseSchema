package com.example.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.Repo.academic",
        entityManagerFactoryRef = "academicEntityManager",
        transactionManagerRef = "academicTransactionManager"
)
public class AcademicConfig {

    // 📚 Academic DataSource (NON-PRIMARY)
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.academic")
    public DataSource academicDataSource() {
        return DataSourceBuilder.create().build();
    }

    // 📚 Academic EntityManager
    @Bean
    public LocalContainerEntityManagerFactoryBean academicEntityManager(
            @Qualifier("academicDataSource") DataSource dataSource) {

        LocalContainerEntityManagerFactoryBean emf =
                new LocalContainerEntityManagerFactoryBean();

        emf.setDataSource(dataSource);
        emf.setPackagesToScan("com.example.Model.academic");
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        emf.setPersistenceUnitName("academicUnit");

        Map<String, Object> jpaProps = new HashMap<>();
        jpaProps.put("hibernate.hbm2ddl.auto", "update");

        jpaProps.put("hibernate.hbm2ddl.auto", "update");
        jpaProps.put("hibernate.show_sql", "true");

        emf.setJpaPropertyMap(jpaProps);

        return emf;
    }

    // 📚 Academic Transaction Manager
    @Bean
    public JpaTransactionManager academicTransactionManager(
            @Qualifier("academicEntityManager")
            LocalContainerEntityManagerFactoryBean emf) {

        return new JpaTransactionManager(emf.getObject());
    }
}

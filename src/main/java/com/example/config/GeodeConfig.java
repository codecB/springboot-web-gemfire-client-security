package com.example.config;

import com.example.bean.Student;
import org.apache.geode.cache.client.ClientRegionShortcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.gemfire.client.ClientCacheFactoryBean;
import org.springframework.data.gemfire.client.ClientRegionFactoryBean;
import org.springframework.data.gemfire.client.PoolFactoryBean;
import org.springframework.data.gemfire.config.annotation.ClientCacheApplication;
import org.springframework.data.gemfire.config.annotation.EnableEntityDefinedRegions;
import org.springframework.data.gemfire.config.annotation.EnableLogging;
import org.springframework.data.gemfire.support.ConnectionEndpoint;
import org.springframework.geode.core.env.support.CloudCacheService;

//@Configuration
//@ClientCacheApplication(
//        name = "GeodeRestApiClient",
//        logLevel = "info",
//        locators = @ClientCacheApplication.Locator(host = "localhost", port = 10334)
//)
//@ClientCacheApplication
//@ClientCacheApplication(name = "geodeRestClientCache", subscriptionEnabled = true)
//@EnableEntityDefinedRegions(basePackageClasses = Student.class)
//@EnableClusterConfiguration
//@EnableLogging(logLevel = "DEBUG")
//@ClientCacheApplication(locators = @ClientCacheApplication.Locator(host = "localhost", port = 10334))
public class GeodeConfig {

//    @Bean("DEFAULT")
//    PoolFactoryBean pool() {
//        PoolFactoryBean pool = new PoolFactoryBean();
//        pool.setName("DEFAULT");
//        pool.addLocators();
//        pool.addLocator("localhost", 10334);
//        pool.setSubscriptionEnabled(true);
//        return pool;
//    }


    //@Bean
    ClientCacheFactoryBean clientCache() {
        ClientCacheFactoryBean c = new ClientCacheFactoryBean();
        c.setPoolName("DEFAULT");
        return c;
    }

    @Bean("DEFAULT")
    PoolFactoryBean pool() {
        PoolFactoryBean pool = new PoolFactoryBean();
        pool.setName("DEFAULT");
        pool.addLocators(ConnectionEndpoint.from("172.29.72.43", 42642));
        //pool.addLocator("localhost", 10334);
        pool.setSubscriptionEnabled(true);
        return pool;
    }


    @Bean(name = "testRegion")
    ClientRegionFactoryBean<String, String> testRegion(ClientCacheFactoryBean clientCache) throws Exception {
        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
        region.setCache(clientCache.getObject());
        region.setName("testRegion");
        region.setShortcut(ClientRegionShortcut.CACHING_PROXY);
        return region;
    }

//    @Bean
//    ClientRegionFactoryBean<String, Object> testRegion(GemFireCache gemfireCache) {
//        ClientRegionFactoryBean<String, Object> region = new ClientRegionFactoryBean<>();
//        region.setCache(gemfireCache);
//        region.setName("testRegion");
//        region.setShortcut(ClientRegionShortcut.PROXY);
//        return region;
//    }

//    @Bean("testRegion")
//    public ClientRegionFactoryBean<String, String> testRegion() {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setCache(null); // auto-wired client cache
//        region.setClose(false);
//        region.setShortcut(org.apache.geode.cache.client.ClientRegionShortcut.PROXY);
//        return region;
//    }

//    @Bean("testRegion") // this must match the server region name
//    public ClientRegionFactoryBean<String, String> testRegion() {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setCache(null); // auto-wired client cache
//        region.setClose(false);
//        region.setShortcut(org.apache.geode.cache.client.ClientRegionShortcut.PROXY);
//        return region;
//    }

//    @Bean("testRegion")
//    public ClientRegionFactoryBean<String, String> testRegion(ClientCache clientCache) {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setCache(clientCache);              // <- inject the Spring-created ClientCache
//        region.setShortcut(ClientRegionShortcut.PROXY);
//        return region;
//    }

//    @Bean("testRegion")
//    public ClientRegionFactoryBean<String, String> testRegion() {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setShortcut(ClientRegionShortcut.PROXY);
//        return region;
//    }

//    @Bean("testRegion")
//    public ClientRegionFactoryBean<String, String> testRegion(ClientCache clientCache) {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setCache(clientCache);                       // inject Spring-managed ClientCache
//        region.setShortcut(ClientRegionShortcut.PROXY);     // proxy to server region
//        return region;
//    }

//    @Bean
//    public ClientCacheConfigurer clientCacheConfigurer() {
//        return (beanName, clientCacheFactoryBean) -> {
//            clientCacheFactoryBean.setSubscriptionEnabled(true);
//            clientCacheFactoryBean.setDurableClientId("spring-boot-durable-client");
//            clientCacheFactoryBean.setDurableClientTimeout(300);
//        };
//    }

//    @Bean
//    public Pool clientPool() {
//        return PoolManager.createFactory()
//                .addLocator("localhost", 10334)
//                .setMinConnections(5)
//                .setMaxConnections(20)
//                .setRetryAttempts(3)
//                .create("client-pool");
//    }
}
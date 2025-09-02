package com.example.config;

import org.apache.geode.cache.Region;
import org.apache.geode.cache.client.ClientCache;
import org.apache.geode.cache.client.ClientCacheFactory;
import org.apache.geode.cache.client.ClientRegionShortcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.gemfire.client.ClientCacheFactoryBean;
import org.springframework.data.gemfire.client.ClientRegionFactoryBean;
import org.springframework.data.gemfire.client.PoolFactoryBean;
import org.springframework.data.gemfire.support.ConnectionEndpoint;

import java.util.Properties;

@Configuration
public class GeodeClientConfig {

    @Bean("DEFAULT")
    PoolFactoryBean pool() {
        PoolFactoryBean pool = new PoolFactoryBean();
        pool.setName("DEFAULT");
        //pool.addLocators(ConnectionEndpoint.from("localhost", 10334));

        // working
        // host is the ip from gfsh command 'list members'
        // started locator: as gfsh > start locator --name=locator1 --port=10334
        pool.addLocators(ConnectionEndpoint.from("172.29.72.43", 10334));
        pool.setSubscriptionEnabled(true);
        return pool;
    }

    @Bean
    ClientCacheFactoryBean clientCache() {
        ClientCacheFactoryBean c = new ClientCacheFactoryBean();
        c.setPoolName("DEFAULT");
        return c;
    }

//    @Bean(name = "testRegion")
//    ClientRegionFactoryBean<String, String> kvRegion(ClientCacheFactoryBean clientCache) throws Exception {
//        ClientRegionFactoryBean<String, String> region = new ClientRegionFactoryBean<>();
//        region.setCache(clientCache.getObject());
//        region.setName("testRegion");
//        region.setShortcut(ClientRegionShortcut.CACHING_PROXY);
//        return region;
//    }

    @Bean(name = "testRegion")
    Region<String, String> testRegion(ClientCacheFactoryBean clientCache) throws Exception {
        String username = "appDeveloper";
        String password = "NotSoSecret";

        Properties props = new Properties();
        props.setProperty("security-username", username);
        props.setProperty("security-client-auth-init", ExampleAuthInit.class.getName());

        ClientCache cache = new ClientCacheFactory(props).setPoolSubscriptionEnabled(true)
                .addPoolLocator("172.29.72.43", 10334).create();
        Region<String, String> testRegion = cache.<String, String>createClientRegionFactory(ClientRegionShortcut.PROXY)
                .create("testRegion");

        return testRegion;
    }
}

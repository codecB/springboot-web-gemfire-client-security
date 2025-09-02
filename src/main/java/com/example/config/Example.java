package com.example.config;

import java.util.Properties;

import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.apache.geode.cache.Region;
import org.apache.geode.cache.client.ClientCache;
import org.apache.geode.cache.client.ClientCacheFactory;
import org.apache.geode.cache.client.ClientRegionShortcut;

public class Example implements AutoCloseable {
    private static final Logger logger = LogManager.getLogger();

    private static final String REGION1 = "testRegion";

    // Some example data
    private static final String AUTHOR_GROSSMAN = "Grossman";
    private static final String BOOK_BY_GROSSMAN = "Soon I Will Be Invincible";

    private static final String AUTHOR_ROTHFUSS = "Rothfuss";
    private static final String BOOK_BY_ROTHFUSS = "The Name of the Wind";

    private static final String AUTHOR_LYNCH = "Lynch";
    private static final String BOOK_BY_LYNCH = "The Lies of Locke Lamora";

    private static final String AUTHOR_SCALZI = "Scalzi";
    private static final String BOOK_BY_SCALZI = "Old Man's War";

    private static final String AUTHOR_SANDERSON = "Sanderson";
    private static final String BOOK_BY_SANDERSON = "The Way of Kings";

    private static final String AUTHOR_ABERCROMBIE = "Abercrombie";
    private static final String BOOK_BY_ABERCROMBIE = "The Blade Itself";

    // Each example will have its own proxy for the cache and both regions.
    private final ClientCache cache;
    private final Region<String, String> region1;
    //private final Region<String, String> region2;

    private Example(String username) {
        Properties props = new Properties();
        props.setProperty("security-username", username);
        props.setProperty("security-client-auth-init", ExampleAuthInit.class.getName());
//        props.setProperty("ssl-enabled-components", "all");
//        props.setProperty("ssl-keystore", "keystore.jks");
//        props.setProperty("ssl-keystore-password", "password");
//        props.setProperty("ssl-truststore", "truststore.jks");
//        props.setProperty("ssl-truststore-password", "password");

        // connect to the locator using default port 10334
        cache = new ClientCacheFactory(props).setPoolSubscriptionEnabled(true)
                .addPoolLocator("172.29.72.43", 10334).create();
        region1 = cache.<String, String>createClientRegionFactory(ClientRegionShortcut.PROXY)
                .create(REGION1);

    }

    public static void main(String[] args) throws Exception {
        adminUserCanPutAndGetEverywhere();
//        writeOnlyUserCannotGet();
//        readOnlyUserCannotPut();
//        regionUserIsRestrictedByRegion();
    }

    private static void adminUserCanPutAndGetEverywhere() throws Exception {
        String valueFromRegion;
        try (Example example = new Example("appDeveloper")) {
            // All puts and gets should pass
            example.region1.put(AUTHOR_ABERCROMBIE, BOOK_BY_ABERCROMBIE);
            valueFromRegion = example.region1.get(AUTHOR_ABERCROMBIE);
            Validate.isTrue(BOOK_BY_ABERCROMBIE.equals(valueFromRegion));
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    private static void writeOnlyUserCannotGet() {
        try (Example example = new Example("dataWriter")) {
            // Writes to any region should pass
            example.region1.put(AUTHOR_LYNCH, BOOK_BY_LYNCH);

            // This will fail since dataWriter does not have DATA:READ
            example.region1.get(AUTHOR_LYNCH);
        } catch (Exception e) {
            logger.error("This exception should be caused by NotAuthorizedException", e);
        }
    }

    private static void readOnlyUserCannotPut() {
        try (Example example = new Example("dataReader")) {
            // This will pass
            example.region1.get(AUTHOR_LYNCH);

            // This will fail since dataReader does not have DATA:WRITE
            example.region1.put(AUTHOR_SANDERSON, BOOK_BY_SANDERSON);
        } catch (Exception e) {
            logger.error("This exception should be caused by NotAuthorizedException", e);
        }
    }

    private static void regionUserIsRestrictedByRegion() {
        try (Example example = new Example("region1dataAdmin")) {
            // This user can read and write only in region1
            example.region1.put(AUTHOR_SANDERSON, BOOK_BY_SANDERSON);
            String valueFromRegion = example.region1.get(AUTHOR_SANDERSON);
            Validate.isTrue(BOOK_BY_SANDERSON.equals(valueFromRegion));

        } catch (Exception e) {
            logger.error("This exception should be caused by NotAuthorizedException", e);
        }
    }

    /**
     * We use AutoCloseable examples to guarantee the cache closes. Failure to close the cache would
     * cause failures when attempting to run with a new user.
     */
    @Override
    public void close() throws Exception {
        cache.close();
    }
}

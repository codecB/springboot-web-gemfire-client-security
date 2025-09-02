package com.example.config;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.apache.geode.LogWriter;
import org.apache.geode.distributed.DistributedMember;
import org.apache.geode.security.AuthInitialize;
import org.apache.geode.security.AuthenticationFailedException;

public class ExampleAuthInit implements AuthInitialize {

    private static final Logger logger = LogManager.getLogger();

    private static final String USER_NAME = "security-username";
    private static final String PASSWORD = "security-password";

    private static final String INSECURE_PASSWORD_FOR_EVERY_USER = "NotSoSecret";

    /**
     * The implementer would use their existing infrastructure (e.g., ldap) here to populate these
     * properties with the user credentials. These properties will in turn be handled by the
     * implementer's design of SecurityManager to authenticate users and authorize operations.
     */
    @Override
    public Properties getCredentials(Properties securityProps) throws AuthenticationFailedException {
        Properties credentials = new Properties();
        String userName = securityProps.getProperty(USER_NAME);
        if (userName == null) {
            throw new AuthenticationFailedException(
                    "ExampleAuthInit: user name property [" + USER_NAME + "] not set.");
        }
        credentials.setProperty(USER_NAME, userName);
        credentials.setProperty(PASSWORD, INSECURE_PASSWORD_FOR_EVERY_USER);
        logger.info("SampleAuthInit: successfully obtained credentials for user " + userName);
        return credentials;
    }

    @Override
    public void close() {}

    @Override
    @Deprecated
    public void init(LogWriter systemLogger, LogWriter securityLogger)
            throws AuthenticationFailedException {}

    @Override
    @Deprecated
    public Properties getCredentials(Properties securityProps, DistributedMember server,
                                     boolean isPeer) throws AuthenticationFailedException {
        return getCredentials(securityProps);
    }
}

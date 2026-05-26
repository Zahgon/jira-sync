package de.cronn.jira.sync.dummy;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class BasicAuthCredentials {

    private final String username;

    private final String password;

    public BasicAuthCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String encodeBase64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

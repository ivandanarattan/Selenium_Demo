package com.GreenCart.framework.utils;

import com.GreenCart.framework.data.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class DataReader {
    private static final String USERS_RESOURCE = "testdata/Users.json";

    public static List<User> readUsers() {
        try (InputStream in = DataReader.class.getClassLoader()
                .getResourceAsStream(USERS_RESOURCE)) {
            if (in == null) {
                throw new IOException("Classpath resource not found: " + USERS_RESOURCE);
            }
            return new ObjectMapper().readValue(in, new TypeReference<List<User>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Could not read Users.json", e);
        }
    }
}

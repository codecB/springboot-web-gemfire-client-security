package com.example.service;

import org.apache.geode.cache.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class GeodeService {

    private Region<String, String> testRegion;

    public GeodeService(@Qualifier("testRegion") Region<String, String> testRegion) {
        this.testRegion = testRegion;
    }

    public void put(String key, String value) {
        testRegion.put(key, value);
    }

    public String get(String key) {
        return testRegion.get(key);
    }

    public void remove(String key) {
        testRegion.remove(key);
    }
}

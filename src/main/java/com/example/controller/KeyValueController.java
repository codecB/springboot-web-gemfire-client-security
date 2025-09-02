package com.example.controller;

import org.apache.geode.cache.Region;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kv")
public class KeyValueController {

    private final Region<String, String> testRegion;

    public KeyValueController(@Qualifier("testRegion") Region<String, String> testRegion) {
        this.testRegion = testRegion;
    }


    @PostMapping("/{key}/{value}")
    public String put(@PathVariable String key, @PathVariable String value) {
        testRegion.put(key, value);
        return "Saved " + key + " -> " + value;
    }

    @GetMapping("/{key}")
    public String get(@PathVariable String key) {
        return testRegion.get(key);
    }
}


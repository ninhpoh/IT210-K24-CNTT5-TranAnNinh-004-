package com.medisoft.it210k24cntt5trananninh0040405.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {
    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", "dtdpmvyzq");
        config.put("api_key", "832254241169418");
        config.put("api_secret", "hLQ4s1U8qINkSogzFLmxn2UGdMs");
        return new Cloudinary(config);
    }
}
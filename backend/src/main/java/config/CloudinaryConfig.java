package com.ecommerce.backend.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "djnsgjtu4",
                "api_key", "313871589828134",
                "api_secret", "ZrU_EduG58yhsMqgrf0pmN-6dHc"
        ));
    }
}
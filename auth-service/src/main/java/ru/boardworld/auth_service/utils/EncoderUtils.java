package ru.boardworld.auth_service.utils;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.codec.Hex;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Component
public class EncoderUtils {
    private static final String HMAC_ALGO = "HmacSHA256";

    @Value("${bw.auth.secret}")
    private String secret;

    public String hmacSha256Hex(String value) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALGO);
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), HMAC_ALGO));
            byte[] raw = mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
            return new String(Hex.encode(raw));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

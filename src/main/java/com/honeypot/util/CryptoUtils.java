package com.honeypot.util;

import com.honeypot.common.SiweException;
import lombok.extern.java.Log;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 以太坊签名消息校验工具
 */
@Log
@Component
public class CryptoUtils {

    public static boolean validate(String signature, String message, String nonce,String domain) {

        try {
            // Parse string to SiweMessage
            SiweMessage siwe = new SiweMessage.Parser().parse(message);
            // Verify integrity of SiweMessage by matching its signature
            siwe.verify(domain, nonce, signature);
            return true;
        } catch (SiweException e) {
            // Handle exception
            return  false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

//0xdc68726cA2890f8786828b4fD187875C2529B5c1
//0xdc68726ca2890f8786828b4fd187875c2529b5c1

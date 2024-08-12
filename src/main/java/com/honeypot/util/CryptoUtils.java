package com.honeypot.util;

import lombok.extern.java.Log;
import org.bouncycastle.math.ec.rfc8032.Ed25519;
import org.springframework.stereotype.Component;
import org.web3j.crypto.ECDSASignature;
import org.web3j.crypto.Hash;
import org.web3j.crypto.Keys;
import org.web3j.crypto.Sign;
import org.web3j.crypto.Sign.SignatureData;
import org.web3j.utils.Numeric;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * 以太坊签名消息校验工具
 */
@Log
@Component
public class CryptoUtils {
    /**
     * 以太坊自定义的签名消息都以以下字符开头
     * 参考 eth_sign in https://github.com/ethereum/wiki/wiki/JSON-RPC
     */
//    public static final String PERSONAL_MESSAGE_PREFIX = "\u0019Ethereum Signed Message:\n";
    public static final String PERSONAL_MESSAGE_PREFIX = "\u0019Ethereum Signed Message:\n";

    /**
     * 对签名消息，原始消息，账号地址三项信息进行认证，判断签名是否有效
     *
     * @param signature
     * @param message
     * @param address
     * @return
     */
    public static boolean validate(String signature, String message, String address) {
        //参考 eth_sign in https://github.com/ethereum/wiki/wiki/JSON-RPC
        // eth_sign
        // The sign method calculates an Ethereum specific signature with:
        //    sign(keccak256("\x19Ethereum Signed Message:\n" + len(message) + message))).
        //
        // By adding a prefix to the message makes the calculated signature recognisable as an Ethereum specific signature.
        // This prevents misuse where a malicious DApp can sign arbitrary data (e.g. transaction) and use the signature to
        // impersonate the victim.
        try {
            String prefix = PERSONAL_MESSAGE_PREFIX + message.length();
            byte[] msgHash = Hash.sha3((prefix + message).getBytes());

            byte[] signatureBytes = Numeric.hexStringToByteArray(signature);
            byte v = signatureBytes[64];
            if (v < 27) {
                v += 27;
            }

            SignatureData sd = new SignatureData(
                    v,
                    Arrays.copyOfRange(signatureBytes, 0, 32),
                    Arrays.copyOfRange(signatureBytes, 32, 64));

            String addressRecovered = null;
            boolean match = false;

            // Iterate for each possible key to recover
            for (int i = 0; i < 4; i++) {

                BigInteger publicKey = Sign.recoverFromSignature(
                        (byte) i,
                        new ECDSASignature(new BigInteger(1, sd.getR()), new BigInteger(1, sd.getS())),
                        msgHash);

//                log.info(i+"=publicKey=>"+publicKey);

                if (publicKey != null) {
                    addressRecovered = "0x" + Keys.getAddress(publicKey);

//                    log.info(i+"addressRecovered=>"+addressRecovered);

                    if (addressRecovered.toLowerCase().equals(address.toLowerCase())) {
                        match = true;
                        break;
                    }
                }
            }
            return match;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
        String sign = "edsigtg5ksYfe5yx74Py98nZxTBxtxTDJezfLMHhtN8rR6SThPDzm3pch71iKn91BMUMjV1MXVVQGDDgHYavAC6btTLKUzMhTCj";
        String nonce = "mydapp.com 2021-01-14T15:16:04Z Hello world!";
//        String address = "edpkuCNrfna13zdT9aN9NyjwzK6quc1Lqj6CowdFDQvFqDToDLsPBa";
        String address = "tz1hvbsYJgCmiqQmdeSiSC2wUFFnqCqaZd7f";



        byte[] walletAddress = address.getBytes(StandardCharsets.US_ASCII);
        byte[] signature = sign.getBytes(StandardCharsets.US_ASCII);
        byte[] msg = nonce.getBytes(StandardCharsets.US_ASCII);
        final boolean verify = Ed25519.verify(signature, 0, walletAddress, 0, msg, 0, msg.length);
        System.out.println(verify);
    }
}

//0xdc68726cA2890f8786828b4fD187875C2529B5c1
//0xdc68726ca2890f8786828b4fd187875c2529b5c1

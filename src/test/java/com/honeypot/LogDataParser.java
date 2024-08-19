package com.honeypot;

import org.web3j.abi.FunctionReturnDecoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.Utils;
import org.web3j.abi.datatypes.*;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.protocol.core.methods.response.Log;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

public class LogDataParser {

    public static void main(String[] args) {
        String data = "0x00000000000000000000000000000000000000000000000000000000000000010000000000000000000000000000000000000000000000000214e8348c4f0000000000000000000000000000000000000000000000000000000000000000006000000000000000000000000000000000000000000000000000000000000000034554480000000000000000000000000000000000000000000000000000000000";

        parseLogData(data);
    }

    private static void parseLogData(String data) {
        // Define the expected types in the data field
        List<TypeReference<?>> parameterTypes = Arrays.<TypeReference<?>>asList(
                new TypeReference<Uint256>() {},
                new TypeReference<Uint256>() {},
                new TypeReference<Utf8String>() {}
        );
        List<TypeReference<Type>> convertP = Utils.convert(parameterTypes);
        // Decode the data
        List<Type> decoded = FunctionReturnDecoder.decode(data, convertP);

        // Extract the values
        BigInteger quantity = ((Uint256) decoded.get(0)).getValue();
        BigInteger totalPrice = ((Uint256) decoded.get(1)).getValue();
        String symbol = ((Utf8String) decoded.get(2)).getValue();

        // Output the results
        System.out.println("quantity: " + quantity);
        System.out.println("totalPrice: " + totalPrice);
        System.out.println("Symbol: " + symbol);
    }
}
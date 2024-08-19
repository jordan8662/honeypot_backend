package com.honeypot.util;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.honeypot.common.ErrorTypes;
import com.honeypot.common.SiweException;
import org.web3j.protocol.Web3j;

import java.io.IOException;
import java.time.OffsetDateTime;

public class SiweMessage {
    private String domain;
    private String address;
    private String statement;
    private String uri;
    private String version;
    private int chainId;
    private String nonce;
    private String issuedAt;
    private String expirationTime;
    private String notBefore;
    private String requestId;
    private String[] resources;

    private SiweMessage() {
    }

    public void verify(String domain, String nonce, String signature) throws SiweException {
        this.verify(domain, nonce, signature, (Web3j)null);
    }

    public void verify(String domain, String nonce, String signature, Web3j provider) throws SiweException {
        if (domain != null && !domain.isEmpty() && domain.equals(this.domain)) {
            if (nonce != null && !nonce.isEmpty() && nonce.equals(this.nonce)) {
                long now = OffsetDateTime.now().toEpochSecond();
                long nbfr;
                if (this.expirationTime != null) {
                    nbfr = OffsetDateTime.parse(this.expirationTime).toEpochSecond();
                    if (now >= nbfr) {
                        throw new SiweException("Message expired on " + this.expirationTime + ".", ErrorTypes.EXPIRED_MESSAGE);
                    }
                }

                if (this.notBefore != null) {
                    nbfr = OffsetDateTime.parse(this.notBefore).toEpochSecond();
                    if (now < nbfr) {
                        throw new SiweException("Message is not valid before " + this.notBefore + ".", ErrorTypes.NOT_YET_VALID_MESSAGE);
                    }
                }

                if (!SignatureValidator.isValidSignature(this, signature, provider)) {
                    throw new SiweException("Invalid signature.", ErrorTypes.INVALID_SIGNATURE);
                }
            } else {
                throw new SiweException("Nonce does not match.", ErrorTypes.NONCE_MISMATCH);
            }
        } else {
            throw new SiweException("Domain does not match.", ErrorTypes.DOMAIN_MISMATCH);
        }
    }

    private void validateMessage() throws SiweException {
        if (this.domain != null && !this.domain.isEmpty()) {
            if (this.address != null && !this.address.isEmpty() && ValidatorUtils.isEIP55Address(this.address)) {
                if (this.statement == null) {
                    throw new SiweException("Statement is invalid.", ErrorTypes.INVALID_STATEMENT);
                } else if (this.uri != null && !this.uri.isEmpty() && ValidatorUtils.isURI(this.uri)) {
                    if (this.version != null && this.version.equals("1")) {
                        if (this.nonce != null && this.nonce.matches("[a-zA-Z0-9]{8,}")) {
                            if (this.issuedAt != null && ValidatorUtils.isISO860Format(this.issuedAt)) {
                                if (this.expirationTime != null && !ValidatorUtils.isISO860Format(this.expirationTime)) {
                                    throw new SiweException("ExpirationTime does not conform to ISO-8601.", ErrorTypes.INVALID_TIME_FORMAT);
                                } else if (this.notBefore != null && !ValidatorUtils.isISO860Format(this.notBefore)) {
                                    throw new SiweException("NotBefore does not conform to ISO-8601.", ErrorTypes.INVALID_TIME_FORMAT);
                                } else {
                                    if (this.resources != null && this.resources.length > 0) {
                                        String[] var1 = this.resources;
                                        int var2 = var1.length;

                                        for(int var3 = 0; var3 < var2; ++var3) {
                                            String uri = var1[var3];
                                            if (!ValidatorUtils.isURI(uri)) {
                                                throw new SiweException("Resources contains an invalid URI.", ErrorTypes.INVALID_RESOURCES);
                                            }
                                        }
                                    }

                                }
                            } else {
                                throw new SiweException("IssuedAt does not conform to ISO-8601.", ErrorTypes.INVALID_TIME_FORMAT);
                            }
                        } else {
                            throw new SiweException("Nonce is not alphanumeric or shorter than 8 chars.", ErrorTypes.INVALID_NONCE);
                        }
                    } else {
                        throw new SiweException("Version must be 1.", ErrorTypes.INVALID_MESSAGE_VERSION);
                    }
                } else {
                    throw new SiweException("URI is not a valid URI.", ErrorTypes.INVALID_URI);
                }
            } else {
                throw new SiweException("Address does not conform to EIP-55.", ErrorTypes.INVALID_ADDRESS);
            }
        } else {
            throw new SiweException("Domain is invalid.", ErrorTypes.INVALID_DOMAIN);
        }
    }

    public String toMessage() {
        String message;
        switch (this.version) {
            case "1":
                message = this.toMessageV1();
                break;
            default:
                message = this.toMessageV1();
        }

        return message;
    }

    private String toMessageV1() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.domain).append(" wants you to sign in with your Ethereum account:").append("\n");
        sb.append(this.address).append("\n\n");
        sb.append(this.statement);
        if (this.statement != null) {
            sb.append("\n");
        }

        sb.append("\n").append("URI: ").append(this.uri);
        sb.append("\n").append("Version: ").append(this.version);
        sb.append("\n").append("Chain ID: ").append(this.chainId);
        if (this.nonce == null) {
            this.nonce = Utils.generateNonce();
        }

        sb.append("\n").append("Nonce: ").append(this.nonce);
        if (this.issuedAt == null) {
            this.issuedAt = OffsetDateTime.now().toString();
        }

        sb.append("\n").append("Issued At: ").append(this.issuedAt);
        if (this.expirationTime != null) {
            sb.append("\n").append("Expiration Time: ").append(this.expirationTime);
        }

        if (this.notBefore != null) {
            sb.append("\n").append("Not Before: ").append(this.notBefore);
        }

        if (this.requestId != null) {
            sb.append("\n").append("Request ID: ").append(this.requestId);
        }

        if (this.resources != null) {
            sb.append("\n").append("Resources:");
            String[] var2 = this.resources;
            int var3 = var2.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                String res = var2[var4];
                sb.append("\n- ").append(res);
            }
        }

        return sb.toString();
    }

    public String getDomain() {
        return this.domain;
    }

    public String getAddress() {
        return this.address;
    }

    public String getStatement() {
        return this.statement;
    }

    public String getUri() {
        return this.uri;
    }

    public String getVersion() {
        return this.version;
    }

    public int getChainId() {
        return this.chainId;
    }

    public String getNonce() {
        return this.nonce;
    }

    public String getIssuedAt() {
        return this.issuedAt;
    }

    public String getExpirationTime() {
        return this.expirationTime;
    }

    public String getNotBefore() {
        return this.notBefore;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String[] getResources() {
        return this.resources;
    }

    public static class Parser {
        private String domain;
        private String address;
        private String statement;
        private String uri;
        private String version;
        private int chainId;
        private String nonce;
        private String issuedAt;
        private String expirationTime;
        private String notBefore;
        private String requestId;
        private String[] resources;

        public Parser() {
        }

        public SiweMessage parse(String msg) throws IOException {

            return convertJsonToSiweMessage(msg);
        }
        public static SiweMessage convertJsonToSiweMessage(String jsonString) throws IOException {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule()); // 用于处理Java 8日期/时间类型

            return objectMapper.readValue(jsonString, SiweMessage.class);
        }
    }

    public static class Builder {
        private final SiweMessage siweMessage = new SiweMessage();

        public Builder(String domain, String address, String uri, String version, int chainId, String nonce, String issuedAt) {
            this.siweMessage.domain = domain;
            this.siweMessage.address = address;
            this.siweMessage.uri = uri;
            this.siweMessage.version = version;
            this.siweMessage.chainId = chainId;
            this.siweMessage.nonce = nonce;
            this.siweMessage.issuedAt = issuedAt;
        }

        public SiweMessage.Builder statement(String statement) {
            this.siweMessage.statement = statement;
            return this;
        }

        public SiweMessage.Builder expirationTime(String expirationTime) {
            this.siweMessage.expirationTime = expirationTime;
            return this;
        }

        public SiweMessage.Builder notBefore(String notBefore) {
            this.siweMessage.notBefore = notBefore;
            return this;
        }

        public SiweMessage.Builder requestId(String requestId) {
            this.siweMessage.requestId = requestId;
            return this;
        }

        public SiweMessage.Builder resources(String[] resources) {
            this.siweMessage.resources = resources;
            return this;
        }

        public SiweMessage build() throws SiweException {
            this.siweMessage.validateMessage();
            return this.siweMessage;
        }
    }
}

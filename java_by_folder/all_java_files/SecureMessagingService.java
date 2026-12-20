package com.ironsource.sdk.controller;

import com.ironsource.sdk.utils.MD5Hashing;
import java.security.MessageDigest;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class SecureMessagingService {
    private static final String SECURE_HASHING_ALGORITHM = "MD5";
    private String mTokenForMessaging;

    SecureMessagingService(String str) {
        this.mTokenForMessaging = str;
    }

    static String generateToken() {
        return UUID.randomUUID().toString();
    }

    private String hashMessage(String str) {
        try {
            return MD5Hashing.getHashString(str);
        } catch (Exception e) {
            e.printStackTrace();
            return hashWithDigest(str);
        }
    }

    private String hashWithDigest(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SECURE_HASHING_ALGORITHM);
            messageDigest.update(str.getBytes());
            return formatDigestToString(messageDigest.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private String formatDigestToString(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    boolean isValidMessage(String str, String str2, String str3) {
        try {
            return str3.equalsIgnoreCase(hashMessage(str + str2 + this.mTokenForMessaging));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    String getTokenForMessaging() {
        return this.mTokenForMessaging;
    }
}

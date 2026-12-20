package com.yodo1.sdk.kit.encode;

import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.ironsource.sdk.analytics.omid.OMIDManager;
import com.yodo1.sdk.kit.YLog;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class YEncodeUtil {
    private static final String[] a = {"0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", OMIDManager.OMID_PARTNER_VERSION, "8", "9", "a", "b", "c", "d", "e", InneractiveMediationDefs.GENDER_FEMALE};

    public static String MD5Encode(String str) {
        MessageDigest messageDigest = null;
        if (str == null) {
            return null;
        }
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return messageDigest != null ? a(messageDigest.digest(str.getBytes())) : str;
    }

    private static String a(byte b) {
        int i = b;
        if (b < 0) {
            i = b + 256;
        }
        return a[i / 16] + a[i % 16];
    }

    private static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(a(b));
        }
        return stringBuffer.toString();
    }

    private static String b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append((int) b);
        }
        return stringBuffer.toString();
    }

    public static String getSHA(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes());
            return b(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String hmacWithKey(String str, byte[] bArr) {
        String strEncodeToString = "";
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            strEncodeToString = Base64.encodeToString(mac.doFinal(bArr), 0);
            YLog.d("hmacWithKey result==" + strEncodeToString);
            return strEncodeToString;
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return strEncodeToString;
        }
    }
}

package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: AppSigning.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    private static HashMap<String, ArrayList<String>> a = new HashMap<>();

    public static ArrayList<String> a(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (a.get(str) != null) {
                return a.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : b(context, packageName)) {
                    String strA = "error!";
                    if ("MD5".equals(str)) {
                        strA = a(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        strA = a(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strA = a(signature, "SHA256");
                    }
                    arrayList.add(strA);
                }
            } catch (Exception e) {
                q.b(e.toString());
            }
            a.put(str, arrayList);
        }
        return arrayList;
    }

    public static String a(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListA = a(context, "SHA1");
        if (arrayListA != null && arrayListA.size() != 0) {
            for (int i = 0; i < arrayListA.size(); i++) {
                sb.append(arrayListA.get(i));
                if (i < arrayListA.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static Signature[] b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            q.b(e.toString());
            return null;
        }
    }

    private static String a(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            q.b(e.toString());
            return "error!";
        }
    }
}

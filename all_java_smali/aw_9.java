package com.google.android.play.core.internal;

import android.os.Build;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class aw {
    public static av a() {
        if (Build.VERSION.SDK_INT < 21) {
            throw new AssertionError("Unsupported Android Version");
        }
        switch (Build.VERSION.SDK_INT) {
            case 21:
                return new bb();
            case 22:
                return new bc();
            case 23:
                return new bg();
            case 24:
                return new bh();
            case 25:
                return new bi();
            case 26:
                return new bl();
            case 27:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new bm();
                }
                break;
        }
        return new bo();
    }

    public static String b(File file) {
        if (!file.getName().endsWith(".apk")) {
            throw new IllegalArgumentException("Non-apk found in splits directory.");
        }
        String str = "";
        String strReplaceFirst = file.getName().replaceFirst("(_\\d+)?\\.apk", "");
        if (strReplaceFirst.equals("base-master")) {
            return "";
        }
        String str2 = "base-";
        if (strReplaceFirst.startsWith("base-")) {
            str = "config.";
        } else {
            strReplaceFirst = strReplaceFirst.replace("-", ".config.");
            str2 = ".config.master";
        }
        return strReplaceFirst.replace(str2, str);
    }

    public static void c(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static <T> void d(T t, Object obj) {
        if (t == null) {
            throw new NullPointerException((String) obj);
        }
    }
}

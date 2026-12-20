package com.yandex.mobile.ads.impl;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vo {
    private static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static void a(yk ykVar) throws lk {
        int iD = ykVar.d();
        String strY = ykVar.y();
        if (strY != null && strY.startsWith("WEBVTT")) {
            return;
        }
        ykVar.c(iD);
        throw new lk("Expected WEBVTT. Got " + ykVar.y());
    }

    public static long a(String str) throws NumberFormatException {
        String[] strArrB = yw.b(str, "\\.");
        long j = 0;
        for (String str2 : yw.a(strArrB[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrB.length == 2) {
            j2 += Long.parseLong(strArrB[1]);
        }
        return j2 * 1000;
    }

    public static float b(String str) throws NumberFormatException {
        if (!str.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
    }
}

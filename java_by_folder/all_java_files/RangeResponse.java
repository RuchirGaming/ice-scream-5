package com.vungle.warren.downloader;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RangeResponse {
    private static String TAG = RangeResponse.class.getName();
    public final String dimension;
    public final long rangeEnd;
    public final long rangeStart;
    public final long total;

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[PHI: r3
      0x0080: PHI (r3v1 java.lang.String) = 
      (r3v0 java.lang.String)
      (r3v0 java.lang.String)
      (r3v4 java.lang.String)
      (r3v4 java.lang.String)
      (r3v4 java.lang.String)
     binds: [B:3:0x000a, B:5:0x0018, B:10:0x0022, B:12:0x002a, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    public RangeResponse(String str) {
        long j;
        String str2;
        long j2;
        long j3;
        long j4 = -1;
        String str3 = null;
        if (TextUtils.isEmpty(str)) {
            j = -1;
            str2 = str3;
            j2 = -1;
        } else {
            String[] strArrSplit = str.trim().split("\\s+");
            if (strArrSplit.length < 2) {
                j = -1;
                str2 = str3;
                j2 = -1;
            } else {
                str3 = strArrSplit.length > 0 ? strArrSplit[0] : null;
                if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1])) {
                    j = -1;
                    str2 = str3;
                    j2 = -1;
                } else {
                    String[] strArrSplit2 = strArrSplit[1].split("/");
                    if (strArrSplit2.length == 2) {
                        if (TextUtils.isEmpty(strArrSplit2[0])) {
                            j3 = -1;
                            j = -1;
                        } else {
                            String[] strArrSplit3 = strArrSplit2[0].split("-");
                            if (strArrSplit3.length != 2 || TextUtils.isEmpty(strArrSplit3[0]) || TextUtils.isEmpty(strArrSplit3[1])) {
                                j3 = -1;
                                j = -1;
                            } else {
                                try {
                                    j3 = Long.parseLong(strArrSplit3[0]);
                                } catch (Throwable unused) {
                                    j3 = -1;
                                }
                                try {
                                    j = Long.parseLong(strArrSplit3[1]);
                                } catch (Throwable unused2) {
                                    j = -1;
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(strArrSplit2[1])) {
                            try {
                                j4 = Long.parseLong(strArrSplit2[1]);
                            } catch (Throwable unused3) {
                            }
                        }
                        str2 = str3;
                        long j5 = j4;
                        j4 = j3;
                        j2 = j5;
                    } else {
                        j = -1;
                        str2 = str3;
                        j2 = -1;
                    }
                }
            }
        }
        this.rangeStart = j4;
        this.rangeEnd = j;
        this.total = j2;
        this.dimension = str2;
    }
}

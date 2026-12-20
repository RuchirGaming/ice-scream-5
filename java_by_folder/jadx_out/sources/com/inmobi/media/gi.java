package com.inmobi.media;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NetworkResponse.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gi {
    private static final String d = gi.class.getSimpleName();
    public gg a;
    public int b;
    public Map<String, List<String>> c;
    private String e;
    private byte[] f;

    public final boolean a() {
        return this.a != null;
    }

    public final String b() {
        if (this.e == null) {
            this.e = a(this.f);
        }
        return this.e;
    }

    public static String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return new String(bArr, C.UTF8_NAME);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return "";
    }

    public final byte[] c() {
        byte[] bArr = this.f;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final void b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            this.f = new byte[0];
            return;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.f = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public final long d() {
        try {
            if (this.e != null) {
                return ((long) this.e.length()) + 0;
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }
}

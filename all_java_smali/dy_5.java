package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class dy {
    private final String a;
    private final long b;
    private final int c;
    private final boolean d;
    private final boolean e;
    private final byte[] f;

    dy() {
    }

    dy(String str, long j, int i, boolean z, boolean z2, byte[] bArr) {
        this();
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = bArr;
    }

    static dy a(String str, long j, int i, boolean z, byte[] bArr, boolean z2) {
        return new dy(str, j, i, z, z2, bArr);
    }

    final boolean b() {
        if (d() == null) {
            return false;
        }
        return d().endsWith("/");
    }

    final boolean c() {
        return f() == 0;
    }

    String d() {
        return this.a;
    }

    long e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dy) {
            dy dyVar = (dy) obj;
            String str = this.a;
            if (str != null ? str.equals(dyVar.d()) : dyVar.d() == null) {
                if (this.b == dyVar.e() && this.c == dyVar.f() && this.d == dyVar.g() && this.e == dyVar.h()) {
                    if (Arrays.equals(this.f, dyVar instanceof dy ? dyVar.f : dyVar.i())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    int f() {
        return this.c;
    }

    boolean g() {
        return this.d;
    }

    boolean h() {
        return this.e;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ (true != this.d ? 1237 : 1231)) * 1000003) ^ (true == this.e ? 1231 : 1237)) * 1000003) ^ Arrays.hashCode(this.f);
    }

    byte[] i() {
        return this.f;
    }

    public String toString() {
        String str = this.a;
        long j = this.b;
        int i = this.c;
        boolean z = this.d;
        boolean z2 = this.e;
        String string = Arrays.toString(this.f);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 126 + String.valueOf(string).length());
        sb.append("ZipEntry{name=");
        sb.append(str);
        sb.append(", size=");
        sb.append(j);
        sb.append(", compressionMethod=");
        sb.append(i);
        sb.append(", isPartial=");
        sb.append(z);
        sb.append(", isEndOfArchive=");
        sb.append(z2);
        sb.append(", headerBytes=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}

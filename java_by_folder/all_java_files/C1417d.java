package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1417d extends IOException {
    public C1417d(String str) {
        super(str);
    }

    static C1417d a() {
        return new C1417d("Protocol message end-group tag did not match expected tag.");
    }

    static C1417d b() {
        return new C1417d("Protocol message contained an invalid tag (zero).");
    }

    static C1417d c() {
        return new C1417d("Protocol message tag had invalid wire type.");
    }

    static C1417d d() {
        return new C1417d("CodedInputStream encountered a malformed varint.");
    }

    static C1417d e() {
        return new C1417d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static C1417d f() {
        return new C1417d("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    static C1417d g() {
        return new C1417d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}

package com.fyber.inneractive.sdk.player.c.j.a;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class h {
    public final int a;
    public final String b;
    final TreeSet<l> c;
    long d;

    public h(DataInputStream dataInputStream) throws IOException {
        this(dataInputStream.readInt(), dataInputStream.readUTF(), dataInputStream.readLong());
    }

    public h(int i, String str, long j) {
        this.a = i;
        this.b = str;
        this.d = j;
        this.c = new TreeSet<>();
    }

    public final int a() {
        int iHashCode = ((this.a * 31) + this.b.hashCode()) * 31;
        long j = this.d;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }
}

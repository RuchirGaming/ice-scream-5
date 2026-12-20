package com.inmobi.media;

import com.ironsource.environment.TokenConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeContainerAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bj extends bh implements Iterable<bh> {
    public byte A;
    bh[] B;
    int C;
    public long z;

    @Override // java.lang.Iterable
    public final Iterator<bh> iterator() {
        return new a();
    }

    public bj(String str, String str2, bi biVar, byte b, JSONObject jSONObject, byte b2) {
        this(str, str2, biVar, new LinkedList(), b, jSONObject, b2);
    }

    public bj(String str, String str2, bi biVar, List<bt> list, byte b, JSONObject jSONObject, byte b2) {
        super(str, str2, "CONTAINER", biVar, list);
        this.z = 0L;
        this.f = jSONObject;
        this.B = new bh[1];
        this.i = b;
        this.C = 0;
        this.A = b2;
    }

    public final boolean a() {
        return TokenConstants.MINIMIZED_IS_ROOT_DEVICE.equalsIgnoreCase(this.d);
    }

    public final boolean b() {
        return "card_scrollable".equalsIgnoreCase(this.d);
    }

    /* JADX INFO: compiled from: NativeContainerAsset.java */
    class a implements Iterator<bh> {
        private int b = 0;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b < bj.this.C;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public final /* synthetic */ bh next() {
            bh[] bhVarArr = bj.this.B;
            int i = this.b;
            this.b = i + 1;
            return bhVarArr[i];
        }
    }

    public final bh a(int i) {
        if (i < 0 || i >= this.C) {
            return null;
        }
        return this.B[i];
    }
}

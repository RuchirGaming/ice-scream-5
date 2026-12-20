package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RetryNetworkRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gj extends gh {
    private static final String d = fg.class.getSimpleName();
    public AtomicBoolean a;
    int b;
    int c;
    private Map<String, String> e;

    protected gj(String str, String str2, hy hyVar, String str3, int i, int i2, String str4) {
        super(str, str2, false, hyVar, hl.f(), str4);
        this.a = new AtomicBoolean(false);
        this.b = 1;
        this.c = 30;
        this.b = i;
        this.c = i2;
        this.v = str3;
        this.e = null;
    }

    @Override // com.inmobi.media.gh
    public void a() {
        super.a();
        Map<String, String> map = this.e;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!this.g.containsKey(entry.getKey())) {
                    this.g.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public final void b() {
        this.a.compareAndSet(false, true);
    }
}

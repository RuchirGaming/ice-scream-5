package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1926wh implements InterfaceC1900vh {
    private final String a;
    protected Jj b;
    private Lx.a c;

    public C1926wh(Jj jj, String str) {
        this.b = jj;
        this.a = str;
        Lx.a aVar = new Lx.a();
        try {
            String strE = this.b.e(this.a);
            if (!TextUtils.isEmpty(strE)) {
                aVar = new Lx.a(strE);
            }
        } catch (Throwable unused) {
        }
        this.c = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1900vh
    public C1926wh a(long j) {
        a("SESSION_LAST_EVENT_OFFSET", Long.valueOf(j));
        return this;
    }

    public Long b() {
        return this.c.b("SESSION_INIT_TIME");
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1900vh
    public C1926wh c(long j) {
        a("SESSION_SLEEP_START", Long.valueOf(j));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1900vh
    public void clear() {
        this.c = new Lx.a();
        a();
    }

    public C1926wh d(long j) {
        a("SESSION_INIT_TIME", Long.valueOf(j));
        return this;
    }

    public Long e() {
        return this.c.b("SESSION_ID");
    }

    public Long f() {
        return this.c.b("SESSION_SLEEP_START");
    }

    public boolean g() {
        return this.c.length() > 0;
    }

    public Boolean h() {
        return this.c.a("SESSION_IS_ALIVE_REPORT_NEEDED");
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1900vh
    public C1926wh a(boolean z) {
        a("SESSION_IS_ALIVE_REPORT_NEEDED", Boolean.valueOf(z));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1900vh
    public C1926wh b(long j) {
        a("SESSION_COUNTER_ID", Long.valueOf(j));
        return this;
    }

    public Long c() {
        return this.c.b("SESSION_LAST_EVENT_OFFSET");
    }

    public Long d() {
        return this.c.b("SESSION_COUNTER_ID");
    }

    public C1926wh e(long j) {
        a("SESSION_ID", Long.valueOf(j));
        return this;
    }

    public void a() {
        this.b.c(this.a, this.c.toString());
        this.b.a();
    }

    private void a(String str, Object obj) {
        try {
            this.c.put(str, obj);
        } catch (Throwable unused) {
        }
    }
}

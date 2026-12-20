package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiNetworkClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gd<T> implements Runnable {
    private static final String b = gd.class.getSimpleName();
    Class<T> a;
    private gj c;
    private ge d;

    public gd(ge<T> geVar, gj gjVar, Class<T> cls) {
        this.d = geVar;
        this.c = gjVar;
        this.a = cls;
    }

    public final void a() {
        new Thread(this).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        for (int i = 0; i <= this.c.b; i++) {
            gi giVarA = new gf(this.c).a();
            if (this.c.a.get()) {
                return;
            }
            if (!giVarA.a()) {
                try {
                    if (this.d != null) {
                        JSONObject jSONObject = new JSONObject(giVarA.b());
                        if (this.a.equals(JSONObject.class)) {
                            this.d.a(jSONObject);
                            return;
                        } else {
                            this.d.a(new hq().a(jSONObject, (Class) this.a));
                            return;
                        }
                    }
                    return;
                } catch (Exception e) {
                    if (this.d != null && i == this.c.b) {
                        this.d.a(new gg(-10, e.getMessage()));
                        return;
                    }
                }
            } else if (i == this.c.b) {
                this.d.a(giVarA.a);
                return;
            }
            try {
                Thread.sleep(this.c.c * 1000);
            } catch (InterruptedException unused) {
            }
            if (this.c.a.get()) {
                return;
            }
        }
    }
}

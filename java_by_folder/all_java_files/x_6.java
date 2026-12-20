package com.bytedance.sdk.a.b;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: RealCall.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class x implements e {
    final v a;
    final com.bytedance.sdk.a.b.a.c.j b;
    final y c;
    final boolean d;
    private p e;
    private boolean f;

    private x(v vVar, y yVar, boolean z) {
        this.a = vVar;
        this.c = yVar;
        this.d = z;
        this.b = new com.bytedance.sdk.a.b.a.c.j(vVar, z);
    }

    static x a(v vVar, y yVar, boolean z) {
        x xVar = new x(vVar, yVar, z);
        xVar.e = vVar.x().a(xVar);
        return xVar;
    }

    @Override // com.bytedance.sdk.a.b.e
    public aa a() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        g();
        this.e.a(this);
        try {
            try {
                this.a.s().a(this);
                aa aaVarF = f();
                if (aaVarF == null) {
                    throw new IOException("Canceled");
                }
                this.a.s().b(this);
                return aaVarF;
            } catch (IOException e) {
                this.e.a(this, e);
                throw e;
            }
        } catch (Throwable th) {
            this.a.s().b(this);
            throw th;
        }
    }

    private void g() {
        this.b.a(com.bytedance.sdk.a.b.a.g.e.b().a("response.body().close()"));
    }

    public boolean b() {
        return this.b.a();
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public x clone() {
        return a(this.a, this.c, this.d);
    }

    /* JADX INFO: compiled from: RealCall.java */
    final class a extends com.bytedance.sdk.a.b.a.b {
        final /* synthetic */ x a;
        private final f c;

        String a() {
            return this.a.c.a().f();
        }

        @Override // com.bytedance.sdk.a.b.a.b
        protected void b() {
            IOException e;
            boolean z = true;
            try {
                try {
                    aa aaVarF = this.a.f();
                    try {
                        if (this.a.b.a()) {
                            this.c.a(this.a, new IOException("Canceled"));
                        } else {
                            this.c.a(this.a, aaVarF);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (!z) {
                            this.a.e.a(this.a, e);
                            this.c.a(this.a, e);
                        } else {
                            com.bytedance.sdk.a.b.a.g.e.b().a(4, "Callback failure for " + this.a.d(), e);
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    z = false;
                }
            } finally {
                this.a.a.s().a(this);
            }
        }
    }

    String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(b() ? "canceled " : "");
        sb.append(this.d ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(e());
        return sb.toString();
    }

    String e() {
        return this.c.a().m();
    }

    aa f() throws IOException {
        ArrayList arrayList = new ArrayList(this.a.v());
        arrayList.add(this.b);
        arrayList.add(new com.bytedance.sdk.a.b.a.c.a(this.a.f()));
        arrayList.add(new com.bytedance.sdk.a.b.a.a.a(this.a.g()));
        arrayList.add(new com.bytedance.sdk.a.b.a.b.a(this.a));
        if (!this.d) {
            arrayList.addAll(this.a.w());
        }
        arrayList.add(new com.bytedance.sdk.a.b.a.c.b(this.d));
        return new com.bytedance.sdk.a.b.a.c.g(arrayList, null, null, null, 0, this.c, this, this.e, this.a.a(), this.a.b(), this.a.c()).a(this.c);
    }
}

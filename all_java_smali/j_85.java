package com.bytedance.sdk.openadsdk.preload.b;

import java.util.List;

/* JADX INFO: compiled from: RetryBranchInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {
    private String d;

    protected abstract String a(b<OUT> bVar, IN in);

    protected abstract String a(b<OUT> bVar, IN in, Throwable th, String str);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    public final Object a_(b<OUT> bVar, IN in) throws Throwable {
        this.d = a(new m(bVar), in);
        l.a aVar = a().get(this.d);
        while (aVar != null) {
            List<h> list = aVar.a;
            try {
                Object objA = c.a(list, bVar.a, this).a(in);
                return !a(list) ? objA : bVar.a(objA);
            } catch (i.a e) {
                this.d = a(new m(bVar), in, e.getCause(), this.d);
                aVar = a().get(this.d);
            } catch (Throwable th) {
                this.d = a(new m(bVar), in, th, this.d);
                aVar = a().get(this.d);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.d);
    }
}

package com.bytedance.sdk.openadsdk.preload.b;

import java.util.List;

/* JADX INFO: compiled from: BranchInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class a<IN, OUT> extends l<IN, OUT> {
    protected abstract String a(b<OUT> bVar, IN in);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    public final Object a_(b<OUT> bVar, IN in) throws Exception {
        String strA = a(new m(bVar), in);
        l.a aVar = a().get(strA);
        if (aVar == null) {
            throw new IllegalArgumentException("can not found branch, branch name is：" + strA);
        }
        List<h> list = aVar.a;
        Object objA = c.a(list, ((i) bVar).a, this).a(in);
        return !a(list) ? objA : bVar.a(objA);
    }
}

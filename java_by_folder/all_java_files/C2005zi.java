package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2005zi implements InterfaceC1481fk<StackTraceElement, Up> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ StackTraceElement b(Up up) {
        a(up);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Up a(StackTraceElement stackTraceElement) {
        Up up = new Up();
        up.c = stackTraceElement.getClassName();
        up.d = (String) C1549hy.a(stackTraceElement.getFileName(), "");
        up.e = stackTraceElement.getLineNumber();
        up.f = stackTraceElement.getMethodName();
        up.g = stackTraceElement.isNativeMethod();
        return up;
    }

    public StackTraceElement a(Up up) {
        throw new UnsupportedOperationException();
    }
}

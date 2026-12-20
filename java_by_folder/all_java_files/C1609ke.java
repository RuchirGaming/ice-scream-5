package com.yandex.metrica.impl.ob;

import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1609ke implements InterfaceC1575iy<Thread, StackTraceElement[], C1720oi> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1575iy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1720oi apply(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return new C1720oi(thread.getName(), thread.getPriority(), thread.getId(), a(thread), Integer.valueOf(thread.getState().ordinal()), stackTraceElementArr == null ? null : Arrays.asList(stackTraceElementArr));
    }

    static String a(Thread thread) {
        ThreadGroup threadGroup = thread.getThreadGroup();
        return threadGroup != null ? threadGroup.getName() : "";
    }
}

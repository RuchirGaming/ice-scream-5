package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class x {
    public static <V> V a(aw<V> awVar) {
        int i = 1;
        while (true) {
            try {
                return awVar.call();
            } catch (OutOfMemoryError e) {
                if (i >= 10) {
                    throw e;
                }
                System.gc();
                i++;
            }
        }
    }
}

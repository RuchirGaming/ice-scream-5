package com.fyber.inneractive.sdk.util;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class r {

    public interface a {
        b a();

        boolean a(String str);
    }

    public enum b {
        Mraid,
        Video
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.Mraid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static boolean a(b bVar) {
        int i = AnonymousClass1.a[bVar.ordinal()];
        if (i == 1) {
            return com.fyber.inneractive.sdk.c.c.a.a.c(com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_HTML);
        }
        if (i != 2) {
            return false;
        }
        return com.fyber.inneractive.sdk.c.c.a.a.c(com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_VAST);
    }
}

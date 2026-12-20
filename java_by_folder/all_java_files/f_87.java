package com.fyber.inneractive.sdk.config.a.a;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f extends d {
    public static final a e = a.NONE;

    public f() {
        super("video_player");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.a.a.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UnitDisplayType.values().length];
            a = iArr;
            try {
                iArr[UnitDisplayType.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UnitDisplayType.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum a {
        NONE("none"),
        OPEN(TtmlNode.TEXT_EMPHASIS_MARK_OPEN);

        public String c;

        a(String str) {
            this.c = str;
        }

        public static a a(String str) {
            for (a aVar : values()) {
                if (str.equalsIgnoreCase(aVar.c)) {
                    return aVar;
                }
            }
            return NONE;
        }
    }

    @Override // com.fyber.inneractive.sdk.config.a.a.d
    public final d c() {
        f fVar = new f();
        a((d) fVar);
        return fVar;
    }

    public enum b {
        LEGACY("legacy"),
        EXTRACTOR("extractor"),
        NONE("none");

        public String d;

        b(String str) {
            this.d = str;
        }
    }
}

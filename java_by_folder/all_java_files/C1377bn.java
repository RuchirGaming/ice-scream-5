package com.yandex.metrica.impl.ob;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1377bn {
    public final _m a;
    public final C1751pn b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bn$a */
    public enum a {
        UNKNOWN("unknown"),
        FOREGROUND("fg"),
        BACKGROUND("bg"),
        VISIBLE(TJAdUnitConstants.String.VISIBLE);

        private final String f;

        a(String str) {
            this.f = str;
        }

        public String a() {
            return this.f;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f;
        }

        public static a a(String str) {
            a aVar = UNKNOWN;
            for (a aVar2 : values()) {
                if (aVar2.f.equals(str)) {
                    aVar = aVar2;
                }
            }
            return aVar;
        }

        public static a a(C1737p.a aVar) {
            a aVar2 = UNKNOWN;
            if (aVar == null) {
                return aVar2;
            }
            int i = C1350an.a[aVar.ordinal()];
            if (i == 1) {
                return VISIBLE;
            }
            if (i != 2) {
                return i != 3 ? aVar2 : BACKGROUND;
            }
            return FOREGROUND;
        }
    }

    public C1377bn(_m _mVar, C1751pn c1751pn) {
        this.a = _mVar;
        this.b = c1751pn;
    }

    public String toString() {
        return "LocationCollectionConfig{arguments=" + this.a + ", preconditions=" + this.b + '}';
    }
}

package com.yandex.mobile.ads.impl;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface on {
    a a(long j);

    boolean a();

    long b();

    public static class b implements on {
        private final long a;
        private final a b;

        @Override // com.yandex.mobile.ads.impl.on
        public final boolean a() {
            return false;
        }

        public b(long j) {
            this(j, 0L);
        }

        public b(long j, long j2) {
            this.a = j;
            this.b = new a(j2 == 0 ? oo.a : new oo(0L, j2));
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final long b() {
            return this.a;
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final a a(long j) {
            return this.b;
        }
    }

    public static final class a {
        public final oo a;
        public final oo b;

        public a(oo ooVar) {
            this(ooVar, ooVar);
        }

        public a(oo ooVar, oo ooVar2) {
            this.a = (oo) xu.b(ooVar);
            this.b = (oo) xu.b(ooVar2);
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder(Constants.RequestParameters.LEFT_BRACKETS);
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
            return sb.toString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }
}

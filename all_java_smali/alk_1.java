package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alk extends ali {
    private final List<a> a;

    public alk(String str, List<a> list) {
        super(str);
        this.a = list;
    }

    public final List<a> b() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.ali
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return this.a.equals(((alk) obj).a);
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ali
    public final int hashCode() {
        return (super.hashCode() * 31) + this.a.hashCode();
    }

    public static class a {
        private final String a;
        private final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.equals(aVar.a)) {
                return this.b.equals(aVar.b);
            }
            return false;
        }

        public final int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }
}

package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1491fu {
    public final a a;
    public final a b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fu$a */
    public static class a {
        public final int a;
        public final long b;

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public String toString() {
            return "Item{refreshEventCount=" + this.a + ", refreshPeriodSeconds=" + this.b + '}';
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fu$b */
    public enum b {
        WIFI,
        CELL
    }

    public C1491fu(a aVar, a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public String toString() {
        return "ThrottlingConfig{cell=" + this.a + ", wifi=" + this.b + '}';
    }
}

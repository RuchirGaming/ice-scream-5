package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1872uf {
    private final Object a;
    private final Bf b;
    private final HashMap<C1846tf, InterfaceC1898vf> c;
    private final C1736oy<a, C1846tf> d;
    private final Context e;
    private volatile int f;
    private final C1976yf g;

    public C1872uf(Context context, Bf bf) {
        this(context, bf, new C1976yf());
    }

    public InterfaceC1898vf a(C1846tf c1846tf, Ge ge) {
        InterfaceC1898vf interfaceC1898vfA;
        synchronized (this.a) {
            interfaceC1898vfA = this.c.get(c1846tf);
            if (interfaceC1898vfA == null) {
                interfaceC1898vfA = this.g.a(c1846tf).a(this.e, this.b, c1846tf, ge);
                this.c.put(c1846tf, interfaceC1898vfA);
                this.d.a(new a(c1846tf), c1846tf);
                this.f++;
            }
        }
        return interfaceC1898vfA;
    }

    C1872uf(Context context, Bf bf, C1976yf c1976yf) {
        this.a = new Object();
        this.c = new HashMap<>();
        this.d = new C1736oy<>();
        this.f = 0;
        this.e = context.getApplicationContext();
        this.b = bf;
        this.g = c1976yf;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uf$a */
    private static final class a {
        private final String a;
        private final Integer b;
        private final String c;

        a(String str, Integer num, String str2) {
            this.a = str;
            this.b = num;
            this.c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.a.equals(aVar.a)) {
                return false;
            }
            Integer num = this.b;
            if (num == null ? aVar.b != null : !num.equals(aVar.b)) {
                return false;
            }
            String str = this.c;
            String str2 = aVar.c;
            if (str != null) {
                return str.equals(str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Integer num = this.b;
            int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
            String str = this.c;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        a(C1846tf c1846tf) {
            this(c1846tf.b(), c1846tf.c(), c1846tf.d());
        }
    }

    public void a(String str, int i, String str2) {
        a(str, Integer.valueOf(i), str2);
    }

    private void a(String str, Integer num, String str2) {
        synchronized (this.a) {
            Collection<C1846tf> collectionB = this.d.b(new a(str, num, str2));
            if (!C1818sd.b(collectionB)) {
                this.f -= collectionB.size();
                ArrayList arrayList = new ArrayList(collectionB.size());
                Iterator<C1846tf> it = collectionB.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.c.remove(it.next()));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1898vf) it2.next()).a();
                }
            }
        }
    }

    public int a() {
        return this.f;
    }
}

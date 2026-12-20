package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Op {
    private static final int[] a = {0, 1, 2, 3};
    private final SparseArray<HashMap<String, C1487fq.a>> b;
    private int c;

    public Op() {
        this(a);
    }

    public C1487fq.a a(int i, String str) {
        return this.b.get(i).get(str);
    }

    public void b() {
        this.c++;
    }

    public C1487fq c() {
        C1487fq c1487fq = new C1487fq();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.b.size(); i++) {
            SparseArray<HashMap<String, C1487fq.a>> sparseArray = this.b;
            Iterator<C1487fq.a> it = sparseArray.get(sparseArray.keyAt(i)).values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        c1487fq.b = (C1487fq.a[]) arrayList.toArray(new C1487fq.a[arrayList.size()]);
        return c1487fq;
    }

    Op(int[] iArr) {
        this.b = new SparseArray<>();
        this.c = 0;
        for (int i : iArr) {
            this.b.put(i, new HashMap<>());
        }
    }

    void a(C1487fq.a aVar) {
        this.b.get(aVar.d).put(new String(aVar.c), aVar);
    }

    public int a() {
        return this.c;
    }
}

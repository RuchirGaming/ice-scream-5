package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zy {
    private final Yy a;
    private final Xy b;

    public Zy(Wx wx, String str) {
        this(new Yy(30, 50, 4000, str, wx), new Xy(4500, str, wx));
    }

    public boolean a(Tx tx, String str, String str2) {
        if (tx == null) {
            return false;
        }
        String strA = this.a.b().a(str);
        String strA2 = this.a.c().a(str2);
        if (!tx.containsKey(strA)) {
            if (strA2 != null) {
                return a(tx, strA, strA2, null);
            }
            return false;
        }
        String str3 = tx.get(strA);
        if (strA2 == null || !strA2.equals(str3)) {
            return a(tx, strA, strA2, str3);
        }
        return false;
    }

    Zy(Yy yy, Xy xy) {
        this.a = yy;
        this.b = xy;
    }

    synchronized boolean a(Tx tx, String str, String str2, String str3) {
        if (tx.size() >= this.a.a().a() && (this.a.a().a() != tx.size() || !tx.containsKey(str))) {
            this.a.a(str);
        } else {
            if (!this.b.a(tx, str, str2)) {
                tx.put(str, str2);
                return true;
            }
            this.b.a(str);
        }
        return false;
    }
}

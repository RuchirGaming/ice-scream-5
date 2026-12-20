package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xy {
    private final String a;
    private final int b;
    private final Wx c;

    public Xy(int i, String str, Wx wx) {
        this.b = i;
        this.a = str;
        this.c = wx;
    }

    public boolean a(Tx tx, String str, String str2) {
        int iA = tx.a();
        if (str2 != null) {
            iA += str2.length();
        }
        if (tx.containsKey(str)) {
            String str3 = tx.get(str);
            if (str3 != null) {
                iA -= str3.length();
            }
        } else {
            iA += str.length();
        }
        return iA > this.b;
    }

    public void a(String str) {
        if (this.c.c()) {
            this.c.e("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", this.a, Integer.valueOf(this.b), str);
        }
    }
}

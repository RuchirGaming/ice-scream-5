package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hr {
    public com.yandex.metrica.u a(com.yandex.metrica.u uVar) {
        return C1818sd.a(uVar.maxReportsInDatabaseCount) ? com.yandex.metrica.u.a(uVar).d(a(uVar.maxReportsInDatabaseCount, uVar.apiKey)).a() : uVar;
    }

    public com.yandex.metrica.o a(com.yandex.metrica.o oVar) {
        return C1818sd.a(oVar.maxReportsInDatabaseCount) ? com.yandex.metrica.o.a(oVar).c(a(oVar.maxReportsInDatabaseCount, oVar.apiKey)).a() : oVar;
    }

    private int a(Integer num, String str) {
        if (num.intValue() < 100) {
            Mx.b(str).e("Value passed as maxReportsInDatabaseCount is invalid. Should be greater than or equal to %d, but was: %d. Default value (%d) will be used", 100, num, 100);
            return 100;
        }
        if (num.intValue() > 10000) {
            Mx.b(str).e("Value passed as maxReportsInDatabaseCount is invalid. Should be less than or equal to %d, but was: %d. Default value (%d) will be used", 10000, num, 10000);
            return 10000;
        }
        return num.intValue();
    }
}

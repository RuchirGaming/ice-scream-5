package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tu implements Iv<Integer> {
    private final C1888uv a;

    Tu(C1888uv c1888uv) {
        this.a = c1888uv;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    @Override // com.yandex.metrica.impl.ob.Iv
    public Integer a() {
        int i = 2;
        if (this.a.d()) {
            int iIntValue = ((Integer) C1818sd.a(new Su(this), this.a.i(), "getting callState", "TelephonyManager", Integer.MIN_VALUE)).intValue();
            if (iIntValue == 0) {
                i = 1;
            } else if (iIntValue != 1) {
                if (iIntValue != 2) {
                    i = 0;
                } else {
                    i = 3;
                }
            }
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }
}

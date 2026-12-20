package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum EnumC1919wa {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);

    public final int e;

    EnumC1919wa(int i) {
        this.e = i;
    }

    public static EnumC1919wa a(Integer num) {
        if (num != null) {
            for (EnumC1919wa enumC1919wa : values()) {
                if (enumC1919wa.e == num.intValue()) {
                    return enumC1919wa;
                }
            }
        }
        return UNKNOWN;
    }
}

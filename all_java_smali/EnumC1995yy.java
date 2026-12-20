package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum EnumC1995yy {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);

    private final int e;

    EnumC1995yy(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }

    public static EnumC1995yy a(Integer num) {
        if (num != null) {
            for (EnumC1995yy enumC1995yy : values()) {
                if (enumC1995yy.a() == num.intValue()) {
                    return enumC1995yy;
                }
            }
        }
        return NONE;
    }
}

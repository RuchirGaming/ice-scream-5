package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum EnumC1952xh {
    FOREGROUND(0),
    BACKGROUND(1);

    private final int d;

    EnumC1952xh(int i) {
        this.d = i;
    }

    public int a() {
        return this.d;
    }

    public static EnumC1952xh a(Integer num) {
        EnumC1952xh enumC1952xh = FOREGROUND;
        if (num == null) {
            return enumC1952xh;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? enumC1952xh : BACKGROUND;
        }
        return FOREGROUND;
    }
}

package com.yandex.metrica.impl.ob;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1956xl implements InterfaceC1481fk<BigDecimal, Xp.e> {
    private static final BigInteger a = BigInteger.valueOf(Long.MAX_VALUE);
    private static final BigInteger b = BigInteger.valueOf(Long.MIN_VALUE);

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ BigDecimal b(Xp.e eVar) {
        a(eVar);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Xp.e a(BigDecimal bigDecimal) {
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(a) <= 0 && bigIntegerUnscaledValue.compareTo(b) >= 0) {
                long jLongValue = bigIntegerUnscaledValue.longValue();
                Xp.e eVar = new Xp.e();
                eVar.b = jLongValue;
                eVar.c = i;
                return eVar;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i++;
        }
    }

    public BigDecimal a(Xp.e eVar) {
        throw new UnsupportedOperationException();
    }
}

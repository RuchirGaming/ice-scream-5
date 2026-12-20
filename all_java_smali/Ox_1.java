package com.yandex.metrica.impl.ob;

import java.util.Random;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ox {
    private final Random a;

    public Ox() {
        this(new Random());
    }

    public long a(long j, long j2) {
        if (j >= j2) {
            throw new IllegalArgumentException("min should be less than max");
        }
        long jNextLong = this.a.nextLong();
        if (jNextLong == Long.MIN_VALUE) {
            jNextLong = 0;
        } else if (jNextLong < 0) {
            jNextLong = -jNextLong;
        }
        return j + (jNextLong % (j2 - j));
    }

    public Ox(Random random) {
        this.a = random;
    }
}

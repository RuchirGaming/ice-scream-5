package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ce {
    private final Ee a;
    private final CounterConfiguration b;

    public Ce(Bundle bundle) {
        this.a = Ee.a(bundle);
        this.b = CounterConfiguration.a(bundle);
    }

    public Ee a() {
        return this.a;
    }

    public CounterConfiguration b() {
        return this.b;
    }

    public String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.a + ", mCounterConfiguration=" + this.b + '}';
    }

    public static boolean a(Ce ce, Context context) {
        return ce == null || ce.a() == null || !context.getPackageName().equals(ce.a().f()) || ce.a().i() != 94;
    }

    public Ce(Ee ee, CounterConfiguration counterConfiguration) {
        this.a = ee;
        this.b = counterConfiguration;
    }
}

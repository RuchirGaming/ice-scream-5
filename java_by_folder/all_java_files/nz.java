package com.yandex.mobile.ads.impl;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class nz implements of {
    private static final Constructor<? extends ob> a;
    private boolean b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i = 1;
    private int j;

    static {
        Constructor<? extends ob> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.yandex.mobile.ads.exo.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.yandex.mobile.ads.exo.ext.flac.FlacExtractor").asSubclass(ob.class).getConstructor(new Class[0]);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        a = constructor;
    }

    @Override // com.yandex.mobile.ads.impl.of
    public final synchronized ob[] createExtractors() {
        ob[] obVarArr;
        obVarArr = new ob[14];
        obVarArr[0] = new pd(this.e);
        int i = 1;
        obVarArr[1] = new pq(this.g);
        obVarArr[2] = new pt(this.f);
        obVarArr[3] = new pi(this.h | (this.b ? 1 : 0));
        obVarArr[4] = new qn(this.c | (this.b ? 1 : 0));
        obVarArr[5] = new qj();
        obVarArr[6] = new rk(this.i, this.j);
        obVarArr[7] = new ow();
        obVarArr[8] = new qc();
        obVarArr[9] = new rd();
        obVarArr[10] = new ro();
        int i2 = this.d;
        if (!this.b) {
            i = 0;
        }
        obVarArr[11] = new os(i | i2);
        obVarArr[12] = new ql();
        if (a != null) {
            try {
                obVarArr[13] = a.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        } else {
            obVarArr[13] = new ou();
        }
        return obVarArr;
    }
}

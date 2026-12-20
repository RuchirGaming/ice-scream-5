package com.yandex.metrica.impl.ob;

import android.content.pm.FeatureInfo;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1456em {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$a */
    public static class a {
        public static AbstractC1456em a() {
            return C1818sd.a(24) ? new b() : new c();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$b */
    public static class b extends AbstractC1456em {
        @Override // com.yandex.metrica.impl.ob.AbstractC1456em
        public C1483fm b(FeatureInfo featureInfo) {
            return new C1483fm(featureInfo.name, featureInfo.version, c(featureInfo));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$c */
    public static class c extends AbstractC1456em {
        @Override // com.yandex.metrica.impl.ob.AbstractC1456em
        public C1483fm b(FeatureInfo featureInfo) {
            return new C1483fm(featureInfo.name, c(featureInfo));
        }
    }

    public C1483fm a(FeatureInfo featureInfo) {
        if (featureInfo.name != null) {
            return b(featureInfo);
        }
        int i = featureInfo.reqGlEsVersion;
        return i == 0 ? b(featureInfo) : new C1483fm("openGlFeature", i, c(featureInfo));
    }

    protected abstract C1483fm b(FeatureInfo featureInfo);

    boolean c(FeatureInfo featureInfo) {
        return (featureInfo.flags & 1) != 0;
    }
}

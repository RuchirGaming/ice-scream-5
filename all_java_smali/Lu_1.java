package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lu {
    private final Ju a;
    private final Xi b;
    private final Mu c;
    private final Ku d;

    public Lu(Context context, Ju ju, Ku ku) {
        this(ju, ku, new Xi(context, "uuid.dat"), new Mu(context));
    }

    public Ra a() {
        String strB = this.c.b();
        if (TextUtils.isEmpty(strB)) {
            try {
                this.b.a();
                strB = this.c.b();
                if (strB == null) {
                    strB = this.a.get();
                    if (TextUtils.isEmpty(strB) && this.d.a()) {
                        strB = this.c.a();
                    }
                }
            } catch (Throwable unused) {
            }
            this.b.c();
        }
        return strB == null ? new Ra(null, Na.UNKNOWN, "Uuid must be obtained via async API YandexMetricaInternal#requestStartupIdentifiers(@NonNull Context context, @NonNull IIdentifierCallback callback,@NonNull String... identifiers)") : new Ra(strB, Na.OK, null);
    }

    Lu(Ju ju, Ku ku, Xi xi, Mu mu) {
        this.a = ju;
        this.d = ku;
        this.b = xi;
        this.c = mu;
    }
}

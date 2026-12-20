package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Nx extends com.yandex.metrica.logger.a {
    private static String b = "";
    private final String c;

    public Nx(String str) {
        super(false);
        this.c = Constants.RequestParameters.LEFT_BRACKETS + C1818sd.a(str) + "] ";
    }

    @Override // com.yandex.metrica.logger.a
    public String a() {
        return C1662md.d(b, "") + C1662md.d(this.c, "");
    }

    @Override // com.yandex.metrica.logger.a
    protected String d(String str, Object[] objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static void a(Context context) {
        b = Constants.RequestParameters.LEFT_BRACKETS + context.getPackageName() + "] : ";
    }
}

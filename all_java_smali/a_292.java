package com.iab.omid.library.inmobi;

import android.content.Context;
import com.iab.omid.library.inmobi.b.c;
import com.iab.omid.library.inmobi.d.e;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a {
    private boolean a;

    private void b(Context context) {
        e.a(context, "Application Context cannot be null");
    }

    String a() {
        return "1.2.19-Inmobi";
    }

    void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        com.iab.omid.library.inmobi.b.e.a().a(context);
        com.iab.omid.library.inmobi.b.b.a().a(context);
        com.iab.omid.library.inmobi.d.b.a(context);
        c.a().a(context);
    }

    void a(boolean z) {
        this.a = z;
    }

    boolean a(String str) {
        return true;
    }

    boolean b() {
        return this.a;
    }
}

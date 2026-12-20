package com.a.a.a.a.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.d.e;
import com.bytedance.sdk.openadsdk.d.l;
import com.bytedance.sdk.openadsdk.utils.ag;

/* JADX INFO: compiled from: AndroidRGPDownLoader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class a extends b {
    public a(Context context, i iVar, String str) {
        super(context, iVar, str);
    }

    @Override // com.a.a.a.a.a.b, com.a.a.a.a.a.c
    public boolean a() {
        Intent intentA;
        if (this.a == null) {
            return false;
        }
        try {
            String strC = this.a.c();
            if (TextUtils.isEmpty(strC) || (intentA = ag.a(c(), strC)) == null) {
                return false;
            }
            intentA.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(c() instanceof Activity)) {
                intentA.addFlags(268435456);
            }
            c().startActivity(intentA);
            e.f(c(), this.b, this.c, "click_open", null);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.a.a.a.a.a.b
    public boolean b() {
        if (this.b.R() == null) {
            return false;
        }
        try {
            String strA = this.b.R().a();
            if (!TextUtils.isEmpty(strA)) {
                Uri uri = Uri.parse(strA);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                if (!(c() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                c().startActivity(intent);
                e.f(n.a(), this.b, this.c, "open_url_app", null);
                l.a().a(this.b, this.c);
                return true;
            }
        } catch (Throwable unused) {
        }
        if (this.d && !this.e.get()) {
            return false;
        }
        this.d = true;
        e.f(c(), this.b, this.c, "open_fallback_url", null);
        return false;
    }
}

package com.a.a.a.a.a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.d.e;
import com.bytedance.sdk.openadsdk.d.l;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: GPDownLoader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b implements c {
    protected com.bytedance.sdk.openadsdk.core.e.b a;
    protected i b;
    protected String c;
    private WeakReference<Context> f;
    protected boolean d = false;
    protected final AtomicBoolean e = new AtomicBoolean(false);
    private boolean g = false;

    public b(Context context, i iVar, String str) {
        this.f = new WeakReference<>(context);
        this.b = iVar;
        if (iVar != null) {
            q.c("GPDownLoader", iVar.ai().toString());
        }
        this.a = iVar.Q();
        this.c = str;
        q.c("GPDownLoader", "====tag===" + str);
        if (n.a() == null) {
            n.a(context);
        }
    }

    @Override // com.a.a.a.a.a.c
    public void a(boolean z) {
        this.g = z;
    }

    public boolean a(Context context, String str) {
        return b(context, str);
    }

    public static boolean b(Context context, String str) {
        Intent launchIntentForPackage;
        if (context != null && str != null && !TextUtils.isEmpty(str)) {
            q.c("GPDownLoader", "gotoGooglePlay :market://details?id=" + str);
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri uri = Uri.parse("market://details?id=" + str);
            intent.setData(uri);
            for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
                if (resolveInfo.activityInfo.packageName.equals("com.android.vending") && (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.android.vending")) != null) {
                    launchIntentForPackage.setComponent(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
                    launchIntentForPackage.setData(uri);
                    if (!(context instanceof Activity)) {
                        launchIntentForPackage.setFlags(268435456);
                    }
                    context.startActivity(launchIntentForPackage);
                    return true;
                }
            }
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str));
                intent2.setFlags(268435456);
                context.startActivity(intent2);
                return true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    protected Context c() {
        WeakReference<Context> weakReference = this.f;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f.get();
    }

    @Override // com.a.a.a.a.a.c
    public void d() {
        if (c() == null) {
            return;
        }
        if (b()) {
            this.e.set(true);
        } else {
            if (a() || e() || this.b.Q() != null || this.b.G() == null) {
                return;
            }
            y.a(c(), this.b.G(), this.b, ag.a(this.c), this.c, true);
        }
    }

    public boolean b() {
        if (this.b.R() == null) {
            return false;
        }
        String strA = this.b.R().a();
        if (!TextUtils.isEmpty(strA)) {
            Uri uri = Uri.parse(strA);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (ag.a(c(), intent)) {
                if (!(c() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                try {
                    c().startActivity(intent);
                    e.f(n.a(), this.b, this.c, "open_url_app", null);
                    l.a().a(this.b, this.c);
                    return true;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        if (this.d && !this.e.get()) {
            return false;
        }
        this.d = true;
        e.f(c(), this.b, this.c, "open_fallback_url", null);
        return false;
    }

    @Override // com.a.a.a.a.a.c
    public boolean e() {
        this.e.set(true);
        return this.a != null && a(c(), this.a.c());
    }

    @Override // com.a.a.a.a.a.c
    public boolean a() {
        Intent intentA;
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.a;
        if (bVar == null) {
            return false;
        }
        String strC = bVar.c();
        if (TextUtils.isEmpty(strC) || !ag.b(c(), strC) || (intentA = ag.a(c(), strC)) == null) {
            return false;
        }
        intentA.putExtra("START_ONLY_FOR_ANDROID", true);
        try {
            c().startActivity(intentA);
            e.f(c(), this.b, this.c, "click_open", null);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}

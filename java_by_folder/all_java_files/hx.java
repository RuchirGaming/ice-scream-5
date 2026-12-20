package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.browser.customtabs.CustomTabsIntent;
import com.my.target.common.MyTargetActivity;
import com.tapjoy.TJAdUnitConstants;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hx {
    private static final WeakHashMap<by, Boolean> pa = new WeakHashMap<>();

    static abstract class a {
        protected final by pd;

        protected a(by byVar) {
            this.pd = byVar;
        }

        static a a(String str, by byVar) {
            return ip.an(str) ? new c(str, byVar) : new d(str, byVar);
        }

        static a f(by byVar) {
            return new b(byVar);
        }

        protected abstract boolean W(Context context);
    }

    static class b extends a {
        private b(by byVar) {
            super(byVar);
        }

        private boolean a(Intent intent, Context context) {
            if (intent == null) {
                return false;
            }
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        private boolean a(String str, String str2, Context context) {
            if (str2 == null) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (str != null) {
                    intent.setPackage(str);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        private boolean b(String str, String str2, Context context) {
            if (str2 == null) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (str != null) {
                    intent.setPackage(str);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // com.my.target.hx.a
        protected boolean W(Context context) {
            Intent launchIntentForPackage;
            if (!"store".equals(this.pd.getNavigationType())) {
                return false;
            }
            String bundleId = null;
            if (Build.VERSION.SDK_INT < 30 || this.pd.isAppInWhiteList()) {
                bundleId = this.pd.getBundleId();
                if (bundleId == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(bundleId)) == null) {
                    return false;
                }
            } else {
                launchIntentForPackage = null;
            }
            if (a(bundleId, this.pd.getDeeplink(), context)) {
                im.a(this.pd.getStatHolder().K("deeplinkClick"), context);
                return true;
            }
            if (!b(bundleId, this.pd.getUrlscheme(), context) && !a(launchIntentForPackage, context)) {
                return false;
            }
            im.a(this.pd.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
            String trackingLink = this.pd.getTrackingLink();
            if (trackingLink != null && !ip.an(trackingLink)) {
                ip.aq(trackingLink).af(context);
            }
            return true;
        }
    }

    static class c extends d {
        private c(String str, by byVar) {
            super(str, byVar);
        }

        private boolean h(String str, Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        private boolean i(String str, Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // com.my.target.hx.d, com.my.target.hx.a
        protected boolean W(Context context) {
            if (ip.ao(this.url)) {
                if (h(this.url, context)) {
                    return true;
                }
            } else if (i(this.url, context)) {
                return true;
            }
            return super.W(context);
        }
    }

    static class d extends a {
        protected final String url;

        private d(String str, by byVar) {
            super(byVar);
            this.url = str;
        }

        private boolean X(Context context) {
            if (!context.getPackageName().equals("ru.mail.browser")) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
                intent.putExtra("com.android.browser.application_id", "ru.mail.browser");
                intent.setPackage("ru.mail.browser");
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable th) {
                ae.a("Unable to start atom: " + th.getMessage());
                return false;
            }
        }

        private boolean j(String str, Context context) {
            e.ad(str).o(context);
            return true;
        }

        private boolean k(String str, Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                Bundle bundle = new Bundle();
                bundle.putBinder(CustomTabsIntent.EXTRA_SESSION, null);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setPackage("com.android.chrome");
                intent.putExtras(bundle);
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        private boolean l(String str, Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // com.my.target.hx.a
        protected boolean W(Context context) {
            if (X(context)) {
                return true;
            }
            if (this.pd.isOpenInBrowser()) {
                return l(this.url, context);
            }
            if (Build.VERSION.SDK_INT < 18 || !k(this.url, context)) {
                return ("store".equals(this.pd.getNavigationType()) || (Build.VERSION.SDK_INT >= 28 && !ip.ap(this.url))) ? l(this.url, context) : j(this.url, context);
            }
            return true;
        }
    }

    static class e implements MyTargetActivity.ActivityEngine {
        private final String pe;
        private gi pf;

        private e(String str) {
            this.pe = str;
        }

        public static e ad(String str) {
            return new e(str);
        }

        public void o(Context context) {
            MyTargetActivity.activityEngine = this;
            Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityBackPressed() {
            gi giVar = this.pf;
            if (giVar == null || !giVar.canGoBack()) {
                return true;
            }
            this.pf.goBack();
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityCreate(final MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
            myTargetActivity.setTheme(android.R.style.Theme.Light.NoTitleBar);
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = myTargetActivity.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(-12232092);
            }
            try {
                gi giVar = new gi(myTargetActivity);
                this.pf = giVar;
                frameLayout.addView(giVar);
                this.pf.dj();
                this.pf.setUrl(this.pe);
                this.pf.setListener(new gi.b() { // from class: com.my.target.hx.e.1
                    @Override // com.my.target.gi.b
                    public void p() {
                        myTargetActivity.finish();
                    }
                });
            } catch (Throwable th) {
                ae.b(th.getMessage());
                myTargetActivity.finish();
            }
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityDestroy() {
            gi giVar = this.pf;
            if (giVar != null) {
                giVar.destroy();
                this.pf = null;
            }
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityPause() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityResume() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStart() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStop() {
        }
    }

    private hx() {
    }

    private void a(String str, final by byVar, final Context context) {
        if (byVar.isDirectLink() || ip.an(str)) {
            b(str, byVar, context);
        } else {
            pa.put(byVar, true);
            ip.aq(str).a(new ip.a() { // from class: com.my.target.hx.1
                @Override // com.my.target.ip.a
                public void ac(String str2) {
                    if (!TextUtils.isEmpty(str2)) {
                        hx.this.b(str2, byVar, context);
                    }
                    hx.pa.remove(byVar);
                }
            }).af(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, by byVar, Context context) {
        a.a(str, byVar).W(context);
    }

    public static hx eD() {
        return new hx();
    }

    public void a(by byVar, Context context) {
        c(byVar, byVar.getTrackingLink(), context);
    }

    public void c(by byVar, String str, Context context) {
        if (pa.containsKey(byVar) || a.f(byVar).W(context)) {
            return;
        }
        if (str != null) {
            a(str, byVar, context);
        }
        im.a(byVar.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
    }
}

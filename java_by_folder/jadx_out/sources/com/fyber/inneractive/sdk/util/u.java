package com.fyber.inneractive.sdk.util;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.ironsource.sdk.constants.Constants;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class u extends l {

    public enum c {
        FAILED,
        OPENED_IN_INTERNAL_BROWSER,
        OPEN_IN_EXTERNAL_APPLICATION,
        OPEN_IN_EXTERNAL_BROWSER,
        OPENED_USING_CHROME_NAVIGATE
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class d {
        public static final int a = 1;
        public static final int b = 2;
        private static final /* synthetic */ int[] c = {1, 2};
    }

    public static boolean a(String str) {
        if (!str.startsWith("tel:") && !str.startsWith("voicemail:") && !str.startsWith("sms:") && !str.startsWith("mailto:") && !str.startsWith("geo:") && !str.startsWith("google.streetview:")) {
            try {
                new URL(str);
                return false;
            } catch (MalformedURLException unused) {
                IAlog.d("Failed to open Url: %s", str);
            }
        }
        return true;
    }

    public static final class a {
        public final c a;
        public final Throwable b;
        public final String c;

        public a(c cVar, Throwable th, String str) {
            this.a = cVar;
            this.b = th;
            this.c = str;
        }
    }

    public static final class b extends Exception {
        b(String str) {
            super(str);
        }
    }

    private static String a(Context context) {
        try {
            return context.getClass().getName();
        } catch (Throwable unused) {
            return Constants.ParametersKeys.FAILED;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    public static a a(Context context, String str, boolean z, int i) {
        Intent intent;
        ResolveInfo resolveInfo;
        am amVar;
        c cVar;
        String strA = a(context);
        Uri uriG = g(str);
        if (uriG != null) {
            if ("smartlink".equalsIgnoreCase(uriG.getScheme())) {
                i iVar = new i();
                String queryParameter = uriG.getQueryParameter("primaryUrl");
                if (n.a(context, queryParameter)) {
                    iVar.a(am.a.Primary, queryParameter, uriG.getQueryParameters("primaryTrackingUrl"));
                }
                String queryParameter2 = uriG.getQueryParameter("fallbackUrl");
                if (n.a(context, queryParameter2)) {
                    iVar.a(am.a.FallBack, queryParameter2, uriG.getQueryParameters("fallbackTrackingUrl"));
                }
                if (!(iVar.a.size() > 0)) {
                    return new a(c.FAILED, new b("!fyberDeepLink.isValid()"), strA);
                }
                PriorityQueue priorityQueue = (PriorityQueue) iVar.a;
                do {
                    amVar = (am) priorityQueue.poll();
                    if (amVar == null) {
                        break;
                    }
                } while (!n.a(context, amVar.a));
                if (amVar == null) {
                    cVar = c.FAILED;
                } else {
                    boolean zA = a(context, new Intent("android.intent.action.VIEW", amVar.a));
                    if (zA) {
                        for (final String str2 : amVar.b) {
                            if (!TextUtils.isEmpty(str2)) {
                                IAlog.a(IAlog.b, "%s %s", "SMART_LINK", str2);
                            }
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            IAConfigManager.h().a(new com.fyber.inneractive.sdk.h.ae(new com.fyber.inneractive.sdk.h.r<String>() { // from class: com.fyber.inneractive.sdk.util.n.1
                                final /* synthetic */ String a;
                                final /* synthetic */ long b;

                                AnonymousClass1() {
                                    str = str2;
                                    j = jCurrentTimeMillis;
                                }

                                @Override // com.fyber.inneractive.sdk.h.r
                                public final /* synthetic */ void a(String str3, Exception exc, boolean z2) {
                                    String str4 = str3;
                                    IAlog.b("Hit Request: Hitting URL finished: %s", str);
                                    if (exc == null) {
                                        IAlog.b("Hit Request: Hitting URL response code: %s", str4);
                                    } else {
                                        IAlog.b("Hit Request: Hitting URL failed: %s", exc);
                                    }
                                    IAlog.b("Hit Request: Url hit took %s millis", Long.valueOf(System.currentTimeMillis() - j));
                                }
                            }, str2));
                        }
                    }
                    if (zA) {
                        cVar = c.OPEN_IN_EXTERNAL_BROWSER;
                    } else {
                        cVar = c.FAILED;
                    }
                }
                if (cVar == c.FAILED) {
                    return new a(c.FAILED, new b("IADeeplinkUtil.tryHandleDeepLinkWithExternalApp has failed"), strA);
                }
                return new a(cVar, null, strA);
            }
            if ("intent".equalsIgnoreCase(uriG.getScheme())) {
                return a(uriG, context);
            }
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", uriG), 32);
            if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("http://www.fyber.com")), 32);
                TreeSet treeSet = new TreeSet(l.b);
                treeSet.addAll(listQueryIntentActivities2);
                listQueryIntentActivities.removeAll(treeSet);
                if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0 || (resolveInfo = listQueryIntentActivities.get(0)) == null) {
                    intent = null;
                } else {
                    intent = new Intent("android.intent.action.VIEW", uriG);
                    intent.setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
                    if (!(context instanceof Activity)) {
                        intent.setFlags(268435456);
                    }
                }
                if (intent != null) {
                    try {
                        context.startActivity(intent);
                        return new a(c.OPEN_IN_EXTERNAL_APPLICATION, null, strA);
                    } catch (Exception e) {
                        IAlog.b(e.getLocalizedMessage(), new Object[0]);
                        return new a(c.FAILED, new b("deep linkk failed to open with message - " + e.getMessage()), strA);
                    }
                }
            }
            if (i == d.a) {
                return new a(c.FAILED, new b("Redirect from internal browser didn't success "), strA);
            }
            if (z) {
                if (!(!TextUtils.isEmpty(str) && str.toLowerCase(Locale.US).startsWith("http"))) {
                    z = false;
                }
            }
            a aVarB = b(context, str, z, i);
            return aVarB.a != c.FAILED ? new a(aVarB.a, new b("Used fallback for opening the click"), strA) : aVarB;
        }
        return new a(c.FAILED, new b("all methods has been exhausted, illegal uri"), strA);
    }

    public static boolean b(String str) {
        return str.startsWith("http%3A%2F%2F") || str.startsWith("https%3A%2F%2F");
    }

    public static String e(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (scheme != null && scheme.equals("fybernativebrowser") && host != null && host.equals("navigate")) {
                return uri.getQueryParameter("url");
            }
        }
        return null;
    }

    public static boolean f(String str) {
        if (str != null && (!p.a() || IAConfigManager.l())) {
            if (!((str.startsWith("http://") || str.startsWith("http%3A%2F%2F")) ? false : true)) {
                return false;
            }
        }
        return true;
    }

    private static Uri g(String str) {
        try {
            return Uri.parse(str);
        } catch (Exception unused) {
            IAlog.b("IAJavaUtil: getValidUri: Invalid url %s", str);
            return null;
        }
    }

    private static a b(Context context, String str, boolean z, int i) {
        String strA = a(context);
        try {
            IAlog.b("IAJavaUtil - valid url found: '%s' opening browser", str);
            if (z) {
                try {
                    if (h(str) && i != d.a) {
                        context.startActivity(c(context, str));
                        return new a(c.OPENED_IN_INTERNAL_BROWSER, null, strA);
                    }
                    return new a(c.FAILED, new b("canOpenInExternalBrowser has decided it cant be opened and shouldUseInternalBrowser was set to false"), strA);
                } catch (ActivityNotFoundException unused) {
                    context.startActivity(b(context, str));
                    return new a(c.OPEN_IN_EXTERNAL_BROWSER, null, strA);
                }
            }
            try {
                context.startActivity(b(context, str));
                return new a(c.OPEN_IN_EXTERNAL_BROWSER, null, strA);
            } catch (ActivityNotFoundException unused2) {
                if (a(context, str)) {
                    return new a(c.OPENED_USING_CHROME_NAVIGATE, null, strA);
                }
                return new a(c.FAILED, new b("tryOpeningChromeGracefully has failed and couldn't open the url"), strA);
            } catch (Throwable unused3) {
                if (h(str) && i != d.a) {
                    context.startActivity(c(context, str));
                    return new a(c.OPENED_IN_INTERNAL_BROWSER, null, strA);
                }
                return new a(c.FAILED, new b("canOpenInExternalBrowser has decided it cant be opened and shouldUseInternalBrowser was set to true"), strA);
            }
        } catch (Throwable th) {
            IAlog.b("IAJavaUtil - could not open a browser for url: %s", str);
            return new a(c.FAILED, th, strA);
        }
        IAlog.b("IAJavaUtil - could not open a browser for url: %s", str);
        return new a(c.FAILED, th, strA);
    }

    private static boolean h(String str) {
        return (a(str) || b(str)) ? false : true;
    }

    private static boolean a(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("googlechrome://navigate?url=%s", str)));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            IAlog.d("Failed opening chrome for a special uri.", new Object[0]);
            return false;
        }
    }

    private static Intent b(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    private static Intent c(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) InneractiveInternalBrowserActivity.class);
        intent.putExtra(InneractiveInternalBrowserActivity.URL_EXTRA, str);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    private static boolean a(Context context, Intent intent) {
        if (context != null && intent != null) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (resolveInfo.activityInfo.exported) {
                    arrayList.add(resolveInfo);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                context.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        return false;
    }

    private static a a(Uri uri, Context context) {
        String strA = a(context);
        try {
            Intent uri2 = Intent.parseUri(uri.toString(), 1);
            if (a(context, uri2)) {
                IAlog.a(IAlog.b, "%s %s", "DEEPLINK", uri);
                return new a(c.OPEN_IN_EXTERNAL_APPLICATION, null, strA);
            }
            String stringExtra = uri2.getStringExtra("browser_fallback_url");
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    context.startActivity(b(context, stringExtra));
                    IAlog.a(IAlog.b, "%s %s", "Intent opened successfully, url:", stringExtra);
                    return new a(c.OPEN_IN_EXTERNAL_BROWSER, null, strA);
                } catch (ActivityNotFoundException unused) {
                    IAlog.a(IAlog.b, "%s %s", "Intent failed, url:", stringExtra);
                }
            }
            return new a(c.FAILED, new b("tryToOpenExternalApp has failed (intent scheme)"), strA);
        } catch (URISyntaxException e) {
            IAlog.b(e.getLocalizedMessage(), new Object[0]);
            return new a(c.FAILED, e, strA);
        }
    }
}

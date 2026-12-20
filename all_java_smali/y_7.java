package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.utils.ag;

/* JADX INFO: compiled from: WebHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class y {
    private static boolean a = false;

    public static void a(boolean z) {
        a = z;
    }

    public static boolean a(final Context context, final com.bytedance.sdk.openadsdk.core.e.i iVar, final int i, TTNativeAd tTNativeAd, TTNativeExpressAd tTNativeExpressAd, final String str, com.a.a.a.a.a.c cVar, final boolean z) {
        String strG;
        if (context == null || iVar == null || i == -1) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.e.e eVarR = iVar.R();
        if (eVarR != null) {
            strG = eVarR.a();
            if (!TextUtils.isEmpty(strG)) {
                Uri uri = Uri.parse(eVarR.a());
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                if (ag.l(context)) {
                    if (ag.a(context, intent)) {
                        if (n.h().c()) {
                            ag.a(iVar, str);
                        }
                        if (!(context instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        com.bytedance.sdk.openadsdk.utils.c.a(context, intent, new com.bytedance.sdk.openadsdk.utils.c.a() { // from class: com.bytedance.sdk.openadsdk.core.y.1
                            @Override // com.bytedance.sdk.openadsdk.utils.c.a
                            public void a() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.utils.c.a
                            public void a(Throwable th) {
                                if (n.h().c()) {
                                    return;
                                }
                                y.a(context, iVar.G(), iVar, i, str, z);
                                com.bytedance.sdk.openadsdk.utils.q.c("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", th);
                            }
                        });
                        com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_url_app", null);
                        com.bytedance.sdk.openadsdk.d.l.a().a(iVar, str);
                        return true;
                    }
                } else {
                    try {
                        if (n.h().c()) {
                            ag.a(iVar, str);
                        }
                        if (!(context instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context.startActivity(intent);
                        com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_url_app", null);
                        com.bytedance.sdk.openadsdk.d.l.a().a(iVar, str);
                        return true;
                    } catch (Throwable unused) {
                        strG = iVar.G();
                    }
                }
            }
            if (eVarR.c() != 2 || iVar.T() == 5 || iVar.T() == 15) {
                if (eVarR.c() == 1) {
                    strG = eVarR.b();
                } else {
                    strG = iVar.G();
                }
            } else if (cVar != null) {
                if (!cVar.a()) {
                    if (cVar.e()) {
                        com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_fallback_url", null);
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_fallback_url", null);
                    return false;
                }
                com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_fallback_url", null);
                return true;
            }
            com.bytedance.sdk.openadsdk.d.e.f(context, iVar, str, "open_fallback_url", null);
        } else {
            strG = iVar.G();
        }
        if (TextUtils.isEmpty(strG) && !iVar.w()) {
            return false;
        }
        if (iVar.D() == 2) {
            if (!com.bytedance.sdk.openadsdk.utils.t.a(strG)) {
                return false;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(Uri.parse(strG));
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.utils.c.a(context, intent2, null);
            } catch (Exception unused2) {
                return false;
            }
        } else {
            com.bytedance.sdk.openadsdk.utils.c.a(context, a(context, strG, iVar, i, tTNativeAd, tTNativeExpressAd, str, z), null);
            a = false;
        }
        return true;
    }

    public static boolean a(Context context, String str, com.bytedance.sdk.openadsdk.core.e.i iVar, int i, String str2, boolean z) {
        try {
            context.startActivity(a(context, str, iVar, i, (TTNativeAd) null, (TTNativeExpressAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent a(Context context, String str, com.bytedance.sdk.openadsdk.core.e.i iVar, int i, TTNativeAd tTNativeAd, TTNativeExpressAd tTNativeExpressAd, String str2, boolean z) {
        Intent intent;
        if (iVar.w() && (tTNativeAd != null || tTNativeExpressAd != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", a(iVar, z));
            if (iVar.B() != null && !TextUtils.isEmpty(iVar.B().i())) {
                String strI = iVar.B().i();
                if (strI.contains("?")) {
                    str = strI + "&orientation=portrait";
                } else {
                    str = strI + "?orientation=portrait";
                }
            }
        } else {
            intent = ((tTNativeAd instanceof TTDrawFeedAd) || iVar.T() != 5 || a) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageActivity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", iVar.V());
        intent.putExtra("web_title", iVar.M());
        intent.putExtra("sdk_version", 3604);
        intent.putExtra("adid", iVar.P());
        intent.putExtra("log_extra", iVar.S());
        com.bytedance.sdk.openadsdk.multipro.b.a videoModel = null;
        intent.putExtra("icon_url", iVar.E() == null ? null : iVar.E().a());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, iVar.ai().toString());
        } else {
            t.a().g();
            t.a().a(iVar);
        }
        if (iVar.T() == 5) {
            if (tTNativeAd != null) {
                videoModel = tTNativeAd instanceof com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0076a ? ((com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0076a) tTNativeAd).a() : null;
                if (videoModel != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, videoModel.a().toString());
                }
            }
            if (tTNativeExpressAd != null && (videoModel = tTNativeExpressAd.getVideoModel()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, videoModel.a().toString());
            }
            if (videoModel != null) {
                intent.putExtra("video_is_auto_play", videoModel.d);
                com.bytedance.sdk.openadsdk.utils.q.c("videoDataModel", "videoDataModel=" + videoModel.a().toString());
            }
        }
        return intent;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.i iVar, boolean z) {
        return z && iVar != null && iVar.D() == 4 && iVar.w();
    }
}

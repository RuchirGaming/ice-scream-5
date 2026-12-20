package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: TTFullScreenVideoAdImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class j implements TTFullScreenVideoAd {
    private final Context a;
    private final com.bytedance.sdk.openadsdk.core.e.i b;
    private final AdSlot c;
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener d;
    private com.a.a.a.a.a.c e;
    private boolean g;
    private String h;
    private String i;
    private String l;
    private boolean f = true;
    private AtomicBoolean j = new AtomicBoolean(false);
    private boolean k = false;

    j(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot) {
        this.a = context;
        this.b = iVar;
        this.c = adSlot;
        if (getInteractionType() == 4) {
            this.e = com.a.a.a.a.a.d.a(this.a, this.b, "fullscreen_interstitial_ad");
        }
        this.g = false;
        this.l = com.bytedance.sdk.openadsdk.utils.i.a(this.b.hashCode() + this.b.ai().toString());
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void a(String str) {
        if (this.j.get()) {
            return;
        }
        this.g = true;
        this.h = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setFullScreenVideoAdInteractionListener(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.d = fullScreenVideoAdInteractionListener;
        a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public int getInteractionType() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar == null) {
            return -1;
        }
        return iVar.D();
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            q.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            q.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        if (this.j.get()) {
            return;
        }
        this.j.set(true);
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar != null) {
            if (iVar.B() == null && this.b.H() == null) {
                return;
            }
            Context contextA = activity == null ? this.a : activity;
            if (contextA == null) {
                contextA = n.a();
            }
            if (this.b.c() == 2) {
                intent = new Intent(contextA, (Class<?>) TTFullScreenExpressVideoActivity.class);
            } else {
                intent = new Intent(contextA, (Class<?>) TTFullScreenVideoActivity.class);
            }
            if (activity == null) {
                intent.addFlags(268435456);
            }
            intent.putExtra("show_download_bar", this.f);
            intent.putExtra("orientation", this.c.getOrientation());
            intent.putExtra("is_verity_playable", this.k);
            if (!TextUtils.isEmpty(this.i)) {
                intent.putExtra("rit_scene", this.i);
            }
            if (this.g) {
                intent.putExtra("video_cache_url", this.h);
            }
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.b.ai().toString());
                intent.putExtra("multi_process_meta_md5", this.l);
            } else {
                t.a().g();
                t.a().a(this.b);
                t.a().a(this.d);
                t.a().a(this.e);
                this.d = null;
            }
            com.bytedance.sdk.openadsdk.utils.c.a(contextA, intent, new com.bytedance.sdk.openadsdk.utils.c.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.j.1
                @Override // com.bytedance.sdk.openadsdk.utils.c.a
                public void a() {
                    if (j.this.k) {
                        try {
                            com.bytedance.sdk.openadsdk.i.a.a().a(j.this.b.B().i());
                        } catch (Throwable unused) {
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.c.a
                public void a(Throwable th) {
                    q.c("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
                    if (j.this.k) {
                        try {
                            com.bytedance.sdk.openadsdk.i.a.a().a(j.this.b.B().i(), -1, th != null ? th.getMessage() : "playable tool error open");
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            if (TextUtils.isEmpty(this.b.S())) {
                return;
            }
            try {
                String strOptString = new JSONObject(this.b.S()).optString("rit", null);
                AdSlot adSlotB = c.a(this.a).b(strOptString);
                c.a(this.a).a(strOptString);
                if (adSlotB != null) {
                    if (this.g && !TextUtils.isEmpty(this.h)) {
                        c.a(this.a).b(adSlotB);
                    } else {
                        c.a(this.a).a(adSlotB);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str) {
        if (ritScenes == null) {
            q.e("TTFullScreenVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        if (ritScenes == TTAdConstant.RitScenes.CUSTOMIZE_SCENES) {
            this.i = str;
        } else {
            this.i = ritScenes.getScenesName();
        }
        showFullScreenVideoAd(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setShowDownLoadBar(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar != null) {
            return iVar.aa();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public int getFullVideoAdType() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar == null) {
            return -1;
        }
        if (iVar.w() && this.b.f() == 1) {
            return 2;
        }
        return (this.b.w() && this.b.f() == 0) ? 1 : 0;
    }

    private void a(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.l.e.b(new com.bytedance.sdk.openadsdk.l.g("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.j.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a aVarA = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(j.this.a);
                    if (i == 1 && j.this.d != null) {
                        q.b("MultiProcess", "start registerFullScreenVideoListener ! ");
                        com.bytedance.sdk.openadsdk.multipro.aidl.b.a aVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.a(j.this.d);
                        IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.d.asInterface(aVarA.a(1));
                        if (iListenerManagerAsInterface != null) {
                            try {
                                iListenerManagerAsInterface.registerFullVideoListener(j.this.l, aVar);
                                q.b("MultiProcess", "end registerFullScreenVideoListener ! ");
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }, 5);
        }
    }
}

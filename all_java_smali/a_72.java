package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.utils.y;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardFullDownloadManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    com.a.a.a.a.a.c a;
    private Activity b;
    private i c;
    private String d;
    private boolean e = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardFullDownloadManager.java */
    public interface InterfaceC0055a {
        void a(View view);

        void a(String str, JSONObject jSONObject);
    }

    public a(Activity activity) {
        this.b = activity;
    }

    public void a(i iVar, String str) {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c = iVar;
        this.d = str;
        d();
    }

    private void d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            i iVar = this.c;
            if (iVar == null || iVar.D() != 4) {
                return;
            }
            this.a = com.a.a.a.a.a.d.a(this.b, this.c, this.d);
            return;
        }
        this.a = t.a().f();
    }

    public void a() {
        i iVar;
        if (this.a != null || (iVar = this.c) == null) {
            return;
        }
        this.a = com.a.a.a.a.a.d.a(this.b, iVar, this.d);
    }

    public void b() {
        com.a.a.a.a.a.c cVar = this.a;
        if (cVar != null) {
            cVar.d();
        }
    }

    public com.a.a.a.a.a.c c() {
        return this.a;
    }

    public void a(View view, InterfaceC0055a interfaceC0055a) {
        if (this.a != null) {
            if (view.getId() == y.e(this.b, "tt_rb_score")) {
                interfaceC0055a.a("click_play_star_level", null);
                return;
            }
            if (view.getId() == y.e(this.b, "tt_comment_vertical")) {
                interfaceC0055a.a("click_play_star_nums", null);
                return;
            } else if (view.getId() == y.e(this.b, "tt_reward_ad_appname")) {
                interfaceC0055a.a("click_play_source", null);
                return;
            } else {
                if (view.getId() == y.e(this.b, "tt_reward_ad_icon")) {
                    interfaceC0055a.a("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        interfaceC0055a.a(view);
    }
}

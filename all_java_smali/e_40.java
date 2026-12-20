package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;

/* JADX INFO: compiled from: VideoTrafficTipLayout.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class e {
    private View a;
    private TextView b;
    private Context c;
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.d d;
    private b e;
    private boolean f = false;
    private o g;
    private ViewStub h;
    private View i;

    /* JADX INFO: compiled from: VideoTrafficTipLayout.java */
    public enum a {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* JADX INFO: compiled from: VideoTrafficTipLayout.java */
    public interface b {
        boolean h();

        void j();
    }

    public void a(Context context, View view) {
        if (context == null || !(view instanceof ViewGroup)) {
            return;
        }
        this.i = view;
        this.c = n.a().getApplicationContext();
        this.h = (ViewStub) LayoutInflater.from(context).inflate(y.f(context, "tt_video_traffic_tip"), (ViewGroup) view, true).findViewById(y.e(context, "tt_video_traffic_tip_layout_viewStub"));
    }

    private void a(Context context, View view, boolean z) {
        ViewStub viewStub;
        if (context == null || view == null || (viewStub = this.h) == null || viewStub.getParent() == null || this.a != null) {
            return;
        }
        this.h.inflate();
        this.a = view.findViewById(y.e(context, "tt_video_traffic_tip_layout"));
        this.b = (TextView) view.findViewById(y.e(context, "tt_video_traffic_tip_tv"));
        View viewFindViewById = view.findViewById(y.e(context, "tt_video_traffic_continue_play_btn"));
        if (z) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    e.this.c();
                    if (e.this.d != null) {
                        e.this.d.a(a.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.d dVar, b bVar) {
        this.e = bVar;
        this.d = dVar;
    }

    private void b() {
        this.g = null;
    }

    public boolean a(int i, o oVar, boolean z) {
        Context context = this.c;
        if (context == null || oVar == null) {
            return true;
        }
        a(context, this.i, z);
        this.g = oVar;
        if (i == 1 || i == 2) {
            return a(i);
        }
        return true;
    }

    private boolean a(int i) {
        b bVar;
        if (a() || this.f) {
            return true;
        }
        if (this.d != null && (bVar = this.e) != null) {
            if (bVar.h()) {
                this.d.e(null, null);
            }
            this.d.a(a.PAUSE_VIDEO, (String) null);
        }
        a(this.g, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.c == null) {
            return;
        }
        d();
    }

    public void a(boolean z) {
        if (z) {
            b();
        }
        d();
    }

    public boolean a() {
        View view = this.a;
        return view != null && view.getVisibility() == 0;
    }

    private void d() {
        View view = this.a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void a(o oVar, boolean z) {
        View view;
        String str;
        View view2;
        if (oVar == null || (view = this.a) == null || this.c == null || view.getVisibility() == 0) {
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.j();
        }
        double d = oVar.d();
        Double.isNaN(d);
        double dCeil = Math.ceil((d * 1.0d) / 1048576.0d);
        if (z) {
            str = String.format(y.a(this.c, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(dCeil).floatValue()));
        } else {
            str = y.a(this.c, "tt_video_without_wifi_tips") + y.a(this.c, "tt_video_bytesize");
        }
        ah.a(this.a, 0);
        ah.a(this.b, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!ah.d(this.a) || (view2 = this.a) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}

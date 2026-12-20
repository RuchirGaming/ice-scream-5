package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class BackupView extends FrameLayout {
    protected Context a;
    protected com.bytedance.sdk.openadsdk.core.e.i b;
    protected com.bytedance.sdk.openadsdk.dislike.b c;
    protected TTDislikeDialogAbstract d;
    protected String e;
    protected int f;
    protected int g;
    protected int h;
    protected boolean i;
    protected boolean j;
    protected String k;

    protected abstract void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar);

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public BackupView(Context context) {
        super(context);
        this.e = "embeded_ad";
        this.i = true;
        this.j = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public BackupView(Context context, String str) {
        super(context);
        this.e = "embeded_ad";
        this.i = true;
        this.j = true;
        this.k = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void setDislikeInner(TTAdDislike tTAdDislike) {
        if (tTAdDislike instanceof com.bytedance.sdk.openadsdk.dislike.b) {
            this.c = (com.bytedance.sdk.openadsdk.dislike.b) tTAdDislike;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.e.i iVar;
        if (tTDislikeDialogAbstract != null && (iVar = this.b) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(iVar);
        }
        this.d = tTDislikeDialogAbstract;
    }

    public void a() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.d;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.dislike.b bVar = this.c;
        if (bVar != null) {
            bVar.showDislikeDialog();
        } else {
            TTDelegateActivity.a(this.b);
        }
    }

    protected String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar == null) {
            return "";
        }
        if (iVar.Q() == null || TextUtils.isEmpty(this.b.Q().b())) {
            return !TextUtils.isEmpty(this.b.C()) ? this.b.C() : "";
        }
        return this.b.Q().b();
    }

    protected String getTitle() {
        if (this.b.Q() != null && !TextUtils.isEmpty(this.b.Q().b())) {
            return this.b.Q().b();
        }
        if (TextUtils.isEmpty(this.b.C())) {
            return !TextUtils.isEmpty(this.b.M()) ? this.b.M() : "";
        }
        return this.b.C();
    }

    protected String getDescription() {
        if (TextUtils.isEmpty(this.b.M())) {
            return !TextUtils.isEmpty(this.b.N()) ? this.b.N() : "";
        }
        return this.b.M();
    }

    public float getRealWidth() {
        return ah.c(this.a, this.f);
    }

    public float getRealHeight() {
        return ah.c(this.a, this.g);
    }

    protected void a(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.b.b bVar;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.a;
            com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
            String str = this.e;
            bVar = new com.bytedance.sdk.openadsdk.core.b.a(context, iVar, str, ag.a(str));
        } else {
            Context context2 = this.a;
            com.bytedance.sdk.openadsdk.core.e.i iVar2 = this.b;
            String str2 = this.e;
            bVar = new com.bytedance.sdk.openadsdk.core.b.b(context2, iVar2, str2, ag.a(str2));
        }
        view.setOnTouchListener(bVar);
        view.setOnClickListener(bVar);
        bVar.a(new a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.a
            public void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
                BackupView.this.a(i, gVar);
            }
        });
    }

    protected View getVideoView() {
        NativeVideoTsView nativeVideoTsView;
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar != null && this.a != null) {
            if (com.bytedance.sdk.openadsdk.core.e.i.e(iVar)) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.a, this.b, this.e, true, false);
                    nativeVideoTsView.setVideoCacheUrl(this.k);
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                        public void a(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    nativeVideoTsView.setIsAutoPlay(this.i);
                    nativeVideoTsView.setIsQuiet(this.j);
                } catch (Throwable unused) {
                    nativeVideoTsView = null;
                }
            } else {
                nativeVideoTsView = null;
            }
            if (com.bytedance.sdk.openadsdk.core.e.i.e(this.b) && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
                return nativeVideoTsView;
            }
        }
        return null;
    }

    protected void a(int i) {
        this.j = com.bytedance.sdk.openadsdk.core.n.h().a(this.h);
        int iC = com.bytedance.sdk.openadsdk.core.n.h().c(i);
        if (3 == iC) {
            this.i = false;
            return;
        }
        if (1 == iC && t.d(this.a)) {
            this.i = true;
            return;
        }
        if (2 == iC) {
            if (t.e(this.a) || t.d(this.a) || t.f(this.a)) {
                this.i = true;
                return;
            }
            return;
        }
        if (5 == iC) {
            if (t.d(this.a) || t.f(this.a)) {
                this.i = true;
            }
        }
    }

    protected void a(View view) {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.b;
        if (iVar == null || iVar.B() == null || view == null) {
            return;
        }
        if (this.b.h() == 1 && this.i) {
            a(view, true);
        } else {
            a(view, false);
        }
    }
}

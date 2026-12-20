package com.bytedance.sdk.openadsdk.core;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ah;

/* JADX INFO: compiled from: InsertAdDialog.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class l extends Dialog {
    private View a;
    private Context b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private TextView f;
    private FrameLayout g;
    private a h;
    private boolean i;

    /* JADX INFO: compiled from: InsertAdDialog.java */
    public interface a {
        void a(View view);

        void a(ImageView imageView, ImageView imageView2, FrameLayout frameLayout);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public l(Context context) {
        this(context, 0);
    }

    public l(Context context, int i) {
        super(context, i == 0 ? com.bytedance.sdk.openadsdk.utils.y.g(context, "tt_wg_insert_dialog") : i);
        this.i = false;
        this.b = context;
    }

    public void a(boolean z, a aVar) {
        this.i = z;
        this.h = aVar;
        a();
        a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.a(this.c, this.d, this.g);
        }
    }

    private void a() {
        setCancelable(false);
        View viewInflate = LayoutInflater.from(this.b).inflate(com.bytedance.sdk.openadsdk.utils.y.f(this.b, "tt_insert_ad_layout"), (ViewGroup) null);
        this.a = viewInflate;
        setContentView(viewInflate);
        this.c = (ImageView) this.a.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_insert_ad_img"));
        this.d = (ImageView) this.a.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_insert_dislike_icon_img"));
        this.e = (ImageView) this.a.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_insert_ad_logo"));
        this.f = (TextView) this.a.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_insert_ad_text"));
        this.g = (FrameLayout) this.a.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_insert_express_ad_fl"));
        int iC = ah.c(this.b);
        int i = iC / 3;
        this.c.setMaxWidth(iC);
        this.c.setMinimumWidth(i);
        this.c.setMinimumHeight(i);
        this.g.setMinimumWidth(i);
        this.g.setMinimumHeight(i);
        this.c.setVisibility(this.i ? 8 : 0);
        this.f.setVisibility(this.i ? 8 : 0);
        this.e.setVisibility(this.i ? 8 : 0);
        this.f.setVisibility(this.i ? 8 : 0);
        this.g.setVisibility(this.i ? 0 : 8);
        int iB = (int) ah.b(this.b, 15.0f);
        ah.a(this.d, iB, iB, iB, iB);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.h != null) {
                    l.this.h.a(view);
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        b();
        super.show();
    }

    private void b() {
        try {
            if (this.g != null && this.g.getChildCount() > 0) {
                View childAt = this.g.getChildAt(0);
                if (childAt instanceof NativeExpressView) {
                    NativeExpressView nativeExpressView = (NativeExpressView) childAt;
                    if (nativeExpressView.o()) {
                        this.g.setVisibility(0);
                        this.c.setVisibility(8);
                        this.d.setVisibility(8);
                        this.e.setVisibility(8);
                        this.f.setVisibility(8);
                        View viewFindViewById = nativeExpressView.findViewById(com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_bu_close"));
                        if (viewFindViewById == null || this.h == null) {
                            return;
                        }
                        this.h.a(viewFindViewById);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}

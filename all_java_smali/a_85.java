package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.y;

/* JADX INFO: compiled from: CustomCommonDialog.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a extends Dialog {
    public InterfaceC0065a a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private Button e;
    private Button f;
    private View g;
    private Context h;
    private String i;
    private String j;
    private String k;
    private String l;
    private int m;
    private boolean n;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomCommonDialog.java */
    public interface InterfaceC0065a {
        void a();

        void b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public a(Context context) {
        super(context, y.g(context, "tt_custom_dialog"));
        this.m = -1;
        this.n = false;
        this.h = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(y.f(this.h, "tt_custom_dailog_layout"));
        setCanceledOnTouchOutside(false);
        c();
        b();
        a();
    }

    private void a() {
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.a != null) {
                    a.this.a.a();
                }
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.a != null) {
                    a.this.a.b();
                }
            }
        });
    }

    private void b() {
        if (!TextUtils.isEmpty(this.j)) {
            this.c.setText(this.j);
            this.c.setVisibility(0);
        } else {
            this.c.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.i)) {
            this.d.setText(this.i);
        }
        if (!TextUtils.isEmpty(this.k)) {
            this.f.setText(this.k);
        } else {
            this.f.setText(y.a(n.a(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.l)) {
            this.e.setText(this.l);
        } else {
            this.e.setText(y.a(n.a(), "tt_negtive_txt"));
        }
        int i = this.m;
        if (i != -1) {
            this.b.setImageResource(i);
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        if (this.n) {
            this.g.setVisibility(8);
            this.e.setVisibility(8);
        } else {
            this.e.setVisibility(0);
            this.g.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        b();
    }

    private void c() {
        this.e = (Button) findViewById(y.e(this.h, "tt_negtive"));
        this.f = (Button) findViewById(y.e(this.h, "tt_positive"));
        this.c = (TextView) findViewById(y.e(this.h, "tt_title"));
        this.d = (TextView) findViewById(y.e(this.h, "tt_message"));
        this.b = (ImageView) findViewById(y.e(this.h, "tt_image"));
        this.g = findViewById(y.e(this.h, "tt_column_line"));
    }

    public a a(InterfaceC0065a interfaceC0065a) {
        this.a = interfaceC0065a;
        return this;
    }

    public a a(String str) {
        this.i = str;
        return this;
    }

    public a b(String str) {
        this.k = str;
        return this;
    }

    public a c(String str) {
        this.l = str;
        return this;
    }
}

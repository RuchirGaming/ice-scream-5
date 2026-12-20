package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akj extends LinearLayout {
    private final fe a;
    private aki b;
    private TextView c;
    private final View.OnClickListener d;

    public akj(Context context) {
        super(context);
        this.d = new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.akj.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z = !akj.this.b.isSelected();
                akj.this.b.setSelected(z);
                akj.this.c.setVisibility(z ? 0 : 8);
            }
        };
        this.a = new fe();
        setOrientation(0);
        int iA = fe.a(context, 4.0f);
        setPadding(iA, iA, iA, iA);
        aki akiVar = new aki(context, this.a);
        this.b = akiVar;
        akiVar.setOnClickListener(this.d);
        addView(this.b);
        this.c = new TextView(context);
        int iA2 = fe.a(context, 3.0f);
        this.c.setPadding(iA2, iA2, iA2, iA2);
        int iA3 = fe.a(context, 2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(iA3, SupportMenu.CATEGORY_MASK);
        this.c.setBackgroundDrawable(gradientDrawable);
        addView(this.c);
        int iA4 = fe.a(context, 2.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.setMargins(iA4, 0, iA4, iA4);
        this.c.setLayoutParams(layoutParams);
        this.c.setVisibility(8);
    }

    public final void setDescription(String str) {
        this.c.setText(str);
    }
}

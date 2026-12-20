package com.my.target;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fp extends RelativeLayout {
    private final View iF;
    private a iG;
    private String title;
    private final TextView titleTextView;

    public interface a {
        void p();
    }

    public fp(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.titleTextView = textView;
        textView.setTextColor(-1);
        this.titleTextView.setTypeface(null, 1);
        this.titleTextView.setTextSize(2, 20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) TypedValue.applyDimension(1, 8.0f, getContext().getResources().getDisplayMetrics());
        layoutParams.addRule(15);
        layoutParams.addRule(1, 256);
        addView(this.titleTextView, layoutParams);
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (context.getResources().getDisplayMetrics().density + 0.5f));
        layoutParams2.addRule(12);
        View view = new View(context);
        this.iF = view;
        view.setBackgroundColor(-10066330);
        addView(this.iF, layoutParams2);
        fx fxVar = new fx(context);
        fxVar.a(fg.N(context), false);
        fxVar.setId(256);
        fxVar.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.fp.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (fp.this.iG != null) {
                    fp.this.iG.p();
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) TypedValue.applyDimension(1, 5.0f, getContext().getResources().getDisplayMetrics());
        layoutParams3.addRule(15);
        layoutParams3.addRule(9);
        fxVar.setLayoutParams(layoutParams3);
        addView(fxVar);
    }

    public String getTitle() {
        return this.title;
    }

    public void setMainColor(int i) {
        setBackgroundColor(i);
    }

    public void setOnCloseClickListener(a aVar) {
        this.iG = aVar;
    }

    public void setStripeColor(int i) {
        this.iF.setBackgroundColor(i);
    }

    public void setTitle(String str) {
        this.title = str;
        this.titleTextView.setText(str);
    }

    public void setTitleColor(int i) {
        this.titleTextView.setTextColor(i);
    }
}

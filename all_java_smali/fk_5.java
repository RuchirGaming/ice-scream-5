package com.my.target;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fk extends Dialog {
    private final a is;

    public interface a {
        void a(fk fkVar, FrameLayout frameLayout);

        void a(boolean z);

        void o();
    }

    private fk(a aVar, Context context) {
        super(context);
        this.is = aVar;
    }

    public static fk a(a aVar, Context context) {
        return new fk(aVar, context);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.is.o();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        setContentView(frameLayout);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
        }
        this.is.a(this, frameLayout);
        super.onCreate(bundle);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.is.a(z);
        super.onWindowFocusChanged(z);
    }
}

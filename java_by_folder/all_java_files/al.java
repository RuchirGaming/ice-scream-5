package com.my.target;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class al implements fk.a, fr.a {
    private WeakReference<fk> F;
    private iq ab;
    private WeakReference<fr> ac;
    private a ae;
    private boolean af;
    private boolean ag;
    private final ci content;

    public interface a {
        void a(ci ciVar, String str, Context context);
    }

    private al(ci ciVar) {
        this.content = ciVar;
    }

    public static al a(ci ciVar) {
        return new al(ciVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(fk fkVar) {
        if (fkVar.isShowing()) {
            fkVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(fr frVar, ProgressBar progressBar) {
        this.ac = new WeakReference<>(frVar);
        progressBar.setVisibility(8);
        frVar.setVisibility(0);
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
        iq iqVarA = iq.a(this.content.getViewability(), this.content.getStatHolder());
        this.ab = iqVarA;
        if (this.ag) {
            iqVarA.m(frVar);
        }
        im.a(this.content.getStatHolder().K("playbackStarted"), frVar.getContext());
    }

    public void a(a aVar) {
        this.ae = aVar;
    }

    @Override // com.my.target.fk.a
    public void a(final fk fkVar, FrameLayout frameLayout) {
        fu fuVar = new fu(frameLayout.getContext());
        fuVar.setOnCloseListener(new fu.a() { // from class: com.my.target.al.1
            @Override // com.my.target.fu.a
            public void onClose() {
                al.this.a(fkVar);
            }
        });
        frameLayout.addView(fuVar, -1, -1);
        final fr frVar = new fr(frameLayout.getContext());
        frVar.setVisibility(8);
        frVar.setBannerWebViewListener(this);
        fuVar.addView(frVar, new FrameLayout.LayoutParams(-1, -1));
        frVar.setData(this.content.getSource());
        final ProgressBar progressBar = new ProgressBar(frameLayout.getContext(), null, android.R.attr.progressBarStyle);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        frameLayout.postDelayed(new Runnable() { // from class: com.my.target.al.2
            @Override // java.lang.Runnable
            public void run() {
                al.this.a(frVar, progressBar);
            }
        }, 555L);
    }

    @Override // com.my.target.fk.a
    public void a(boolean z) {
        fr frVar;
        if (z == this.ag) {
            return;
        }
        this.ag = z;
        iq iqVar = this.ab;
        if (iqVar != null) {
            if (!z) {
                iqVar.fk();
                return;
            }
            WeakReference<fr> weakReference = this.ac;
            if (weakReference == null || (frVar = weakReference.get()) == null) {
                return;
            }
            this.ab.m(frVar);
        }
    }

    @Override // com.my.target.fr.a
    public void d(String str) {
        fk fkVar;
        WeakReference<fk> weakReference = this.F;
        if (weakReference == null || (fkVar = weakReference.get()) == null) {
            return;
        }
        a aVar = this.ae;
        if (aVar != null) {
            aVar.a(this.content, str, fkVar.getContext());
        }
        this.af = true;
        a(fkVar);
    }

    public void k(Context context) {
        fk fkVarA = fk.a(this, context);
        this.F = new WeakReference<>(fkVarA);
        try {
            fkVarA.show();
        } catch (Throwable th) {
            th.printStackTrace();
            ae.b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            o();
        }
    }

    @Override // com.my.target.fk.a
    public void o() {
        WeakReference<fk> weakReference = this.F;
        if (weakReference != null) {
            fk fkVar = weakReference.get();
            if (!this.af) {
                im.a(this.content.getStatHolder().K("closedByUser"), fkVar.getContext());
            }
            this.F.clear();
            this.F = null;
        }
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
            this.ab = null;
        }
        WeakReference<fr> weakReference2 = this.ac;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.ac = null;
        }
    }

    @Override // com.my.target.fr.a
    public void onError(String str) {
        ae.a("content JS error: " + str);
    }
}

package com.yandex.mobile.ads.instream.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.impl.acm;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InstreamMuteView extends ImageView {
    private final acm a;
    private boolean b;

    public InstreamMuteView(Context context) {
        this(context, null);
    }

    public InstreamMuteView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InstreamMuteView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = b();
        c();
    }

    public InstreamMuteView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = b();
        c();
    }

    private static acm b() {
        return new acm(R.drawable.yandex_instream_internal_ic_sound_off, R.drawable.yandex_instream_internal_ic_sound_on);
    }

    private void c() {
        setMuted(this.b);
    }

    public final boolean a() {
        return this.b;
    }

    public void setMuted(boolean z) {
        this.b = z;
        this.a.a(this, z);
    }
}

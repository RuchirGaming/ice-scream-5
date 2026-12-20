package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ks {
    private final AudioManager a;
    private final a b;
    private b c;
    private mc d;
    private int f;
    private AudioFocusRequest h;
    private boolean i;
    private float g = 1.0f;
    private int e = 0;

    public interface b {
        void a(int i);

        void b();
    }

    public ks(Context context, Handler handler, b bVar) {
        this.a = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.c = bVar;
        this.b = new a(handler);
    }

    public final float a() {
        return this.g;
    }

    public final void b() {
        this.c = null;
        c();
    }

    private void c() {
        if (this.e == 0) {
            return;
        }
        if (yw.a >= 26) {
            e();
        } else {
            d();
        }
        a(0);
    }

    private void d() {
        this.a.abandonAudioFocus(this.b);
    }

    private void e() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            this.a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private boolean f() {
        mc mcVar = this.d;
        return mcVar != null && mcVar.b == 1;
    }

    private void a(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        b bVar = this.c;
        if (bVar != null) {
            bVar.b();
        }
    }

    private void b(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class a implements AudioManager.OnAudioFocusChangeListener {
        private final Handler b;

        public a(Handler handler) {
            this.b = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i) {
            ks.a(ks.this, i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(final int i) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ks$a$fKLj1kNW1NzHzVHVgnaXKoGNWZw
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(i);
                }
            });
        }
    }

    public final int a(boolean z, int i) {
        int iRequestAudioFocus;
        if (i == 1 || this.f != 1) {
            c();
            return z ? 1 : -1;
        }
        if (z) {
            if (this.e == 1) {
                return 1;
            }
            if (yw.a >= 26) {
                if (this.h == null || this.i) {
                    this.h = (this.h == null ? new AudioFocusRequest.Builder(this.f) : new AudioFocusRequest.Builder(this.h)).setAudioAttributes(((mc) xu.b(this.d)).a()).setWillPauseWhenDucked(f()).setOnAudioFocusChangeListener(this.b).build();
                    this.i = false;
                }
                iRequestAudioFocus = this.a.requestAudioFocus(this.h);
            } else {
                iRequestAudioFocus = this.a.requestAudioFocus(this.b, yw.f(((mc) xu.b(this.d)).d), this.f);
            }
            if (iRequestAudioFocus == 1) {
                a(1);
                return 1;
            }
            a(0);
        }
        return -1;
    }

    static /* synthetic */ void a(ks ksVar, int i) {
        if (i == -3 || i == -2) {
            if (i == -2 || ksVar.f()) {
                ksVar.b(0);
                ksVar.a(2);
                return;
            } else {
                ksVar.a(3);
                return;
            }
        }
        if (i == -1) {
            ksVar.b(-1);
            ksVar.c();
        } else if (i == 1) {
            ksVar.a(1);
            ksVar.b(1);
        } else {
            ye.c("AudioFocusManager", "Unknown focus change type: ".concat(String.valueOf(i)));
        }
    }
}

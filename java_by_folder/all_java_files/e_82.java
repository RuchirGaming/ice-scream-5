package com.fyber.inneractive.sdk.player.b;

import android.media.AudioManager;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.aj;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e extends h<j> {
    private boolean a;
    private boolean b;
    private boolean c;

    @Override // com.fyber.inneractive.sdk.player.b.b
    public final void b(int i) {
    }

    public e(com.fyber.inneractive.sdk.player.b bVar, com.fyber.inneractive.sdk.player.e.b bVar2, u uVar, s sVar, boolean z, Skip skip, boolean z2) {
        super(bVar, bVar2, uVar, sVar, z, skip);
        this.a = false;
        this.b = false;
        this.a = false;
        this.c = z2;
    }

    @Override // com.fyber.inneractive.sdk.player.b.h, com.fyber.inneractive.sdk.player.b.b
    public final void a(boolean z) {
        super.a(z);
        if (this.a) {
            this.g.g();
            this.g.e(false);
            this.i = 0;
        }
        boolean z2 = true;
        this.g.a(true, ((com.fyber.inneractive.sdk.config.a.a.f) this.f.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("cta_text_all_caps", false));
        if (this.d == null || this.d.f() == null || (this.d.f().p() != com.fyber.inneractive.sdk.player.enums.b.Preparing && this.d.f().p() != com.fyber.inneractive.sdk.player.enums.b.Prepared)) {
            z2 = false;
        }
        this.g.a(z2);
        this.g.f(false);
        this.g.b(false, false);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final boolean e() {
        int ringerMode;
        int streamVolume;
        if (!super.e()) {
            return false;
        }
        if (this.d != null && this.d.f() != null && !this.b) {
            try {
                AudioManager audioManager = (AudioManager) this.g.getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                ringerMode = audioManager.getRingerMode();
                try {
                    streamVolume = audioManager.getStreamVolume(2);
                } catch (Throwable unused) {
                    streamVolume = 0;
                }
            } catch (Throwable unused2) {
                ringerMode = 0;
            }
            if (!this.a && this.e.g().b().booleanValue()) {
                h(false);
            } else {
                if (this.c && this.e.g().h() != UnitDisplayType.REWARDED) {
                    h(false);
                } else if (streamVolume > 0 && ringerMode == 2) {
                    IAlog.b("%s setting default volume. unmuting player", IAlog.a(this));
                    i(false);
                }
            }
            w();
            this.b = true;
        }
        f(false);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final boolean f() {
        return !this.a;
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final int g() {
        com.fyber.inneractive.sdk.config.i iVar = IAConfigManager.c().a;
        u uVar = this.e;
        Skip skipF = this.s;
        int iC = iVar.b("vast_configuration").c("skip_d");
        if (iC >= 0) {
            return iC;
        }
        if (skipF == null) {
            skipF = uVar.g().f();
        }
        if (skipF == Skip.DEFAULT) {
            return 99999;
        }
        return skipF.value().intValue();
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void h() {
        super.h();
        this.g.a(true, ((com.fyber.inneractive.sdk.config.a.a.f) this.f.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("cta_text_all_caps", false));
        x();
        e();
        f(true);
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final int i() {
        return IAConfigManager.c().a.a("VideoFullscreenBufferingTimeout", 12, 1) * 1000;
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void j() {
        this.q = true;
        IAlog.b("%s onBufferingTimeout reached. Skipping to end card", IAlog.a(this));
        d(false);
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void k() {
        super.k();
        this.g.a(false);
        if (this.a) {
            this.g.g();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.h, com.fyber.inneractive.sdk.player.e.f
    public final void l() {
        super.l();
        if (this.k) {
            u();
        } else {
            e();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.h, com.fyber.inneractive.sdk.player.e.f
    public final void e(boolean z) {
        if (z && this.d != null && this.d.f() != null && !this.d.f().p().equals(com.fyber.inneractive.sdk.player.enums.b.Completed) && !this.g.e()) {
            f(false);
        }
        super.e(z);
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void a(aj ajVar) {
        TapAction tapActionG = this.e.g().g();
        if (tapActionG == TapAction.CTR) {
            a(false, VideoClickOrigin.VIDEO, ajVar);
            return;
        }
        if (tapActionG == TapAction.FULLSCREEN || tapActionG == TapAction.DO_NOTHING) {
            if (com.fyber.inneractive.sdk.config.a.a.f.a.a(((com.fyber.inneractive.sdk.config.a.a.f) this.f.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("click_action", com.fyber.inneractive.sdk.config.a.a.f.e.c)).equals(com.fyber.inneractive.sdk.config.a.a.f.a.OPEN)) {
                a(false, VideoClickOrigin.VIDEO, ajVar);
                return;
            }
            return;
        }
        IAlog.b("% sonVideoClicked called, but we recieved an unknown tap action %s", IAlog.a(this), tapActionG);
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void m() {
        if (this.j != 0) {
            this.j.g();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.h
    protected final void n() {
        super.n();
        if (this.d == null || this.d.f() == null || !this.d.f().p().equals(com.fyber.inneractive.sdk.player.enums.b.Completed) || !this.a) {
            return;
        }
        this.g.g();
    }
}

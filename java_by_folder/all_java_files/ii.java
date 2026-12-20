package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ii {
    private Context context;
    private String fc;
    private boolean logErrors;
    private boolean pM;
    private Set<cx> pN;
    private float pO;
    private cz statHolder;

    private ii(cf cfVar, Context context) {
        this.logErrors = true;
        if (context != null) {
            this.context = context.getApplicationContext();
        }
        if (cfVar != null) {
            this.statHolder = cfVar.getStatHolder();
            this.pN = cfVar.getStatHolder().cA();
            this.fc = cfVar.getId();
            this.pO = cfVar.getDuration();
            this.logErrors = cfVar.isLogErrors();
        }
    }

    public static ii b(cf cfVar, Context context) {
        return new ii(cfVar, context);
    }

    public static ii eP() {
        return new ii(null, null);
    }

    private boolean eV() {
        return this.context == null || this.statHolder == null || this.pN == null;
    }

    public static ii h(cf cfVar) {
        return new ii(cfVar, null);
    }

    public void P(boolean z) {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K(z ? "volumeOn" : "volumeOff"), this.context);
    }

    public void d(float f, float f2) {
        if (eV()) {
            return;
        }
        if (!this.pM) {
            im.a(this.statHolder.K("playbackStarted"), this.context);
            this.pM = true;
        }
        if (!this.pN.isEmpty()) {
            Iterator<cx> it = this.pN.iterator();
            while (it.hasNext()) {
                cx next = it.next();
                if (next.cu() <= f) {
                    im.a(next, this.context);
                    it.remove();
                }
            }
        }
        if (this.pO <= 0.0f || f2 <= 0.0f || TextUtils.isEmpty(this.fc) || !this.logErrors || Math.abs(f2 - this.pO) <= 1.5f) {
            return;
        }
        dh.M("Bad value").N("Media duration error: expected " + this.pO + ", but was " + f2).P(this.fc).v(this.context);
        this.logErrors = false;
    }

    public void eQ() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("playbackPaused"), this.context);
    }

    public void eR() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("playbackStopped"), this.context);
    }

    public void eS() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("closedByUser"), this.context);
    }

    public void eT() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("playbackError"), this.context);
    }

    public void eU() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("playbackTimeout"), this.context);
    }

    public void i(cf cfVar) {
        if (cfVar != null) {
            if (cfVar.getStatHolder() != this.statHolder) {
                this.pM = false;
            }
            this.statHolder = cfVar.getStatHolder();
            this.pN = cfVar.getStatHolder().cA();
            this.logErrors = cfVar.isLogErrors();
        } else {
            this.statHolder = null;
            this.pN = null;
        }
        this.fc = null;
        this.pO = 0.0f;
    }

    public void refresh() {
        if (eV()) {
            return;
        }
        this.pN = this.statHolder.cA();
        this.pM = false;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void trackFullscreen(boolean z) {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K(z ? "fullscreenOn" : "fullscreenOff"), this.context);
    }

    public void trackResume() {
        if (eV()) {
            return;
        }
        im.a(this.statHolder.K("playbackResumed"), this.context);
    }
}

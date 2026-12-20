package com.inmobi.media;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: BannerPreloadCallbacks.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b extends PublisherCallbacks {
    protected WeakReference<InMobiBanner> a;

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return (byte) 1;
    }

    public b(InMobiBanner inMobiBanner) {
        this.a = new WeakReference<>(inMobiBanner);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onAdFetchSuccessful(inMobiBanner, adMetaInfo);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onAdFetchFailed(inMobiBanner, inMobiAdRequestStatus);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.c.t() || !inMobiBanner.c.b(inMobiBanner)) {
            return;
        }
        inMobiBanner.c.p();
        try {
            InMobiBanner.AnimationType animationType = inMobiBanner.d;
            float width = inMobiBanner.getWidth();
            float height = inMobiBanner.getHeight();
            Animation animation = null;
            if (animationType == InMobiBanner.AnimationType.ANIMATION_ALPHA) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.5f);
                alphaAnimation.setDuration(1000L);
                alphaAnimation.setFillAfter(false);
                alphaAnimation.setInterpolator(new DecelerateInterpolator());
                animation = alphaAnimation;
            } else if (animationType == InMobiBanner.AnimationType.ROTATE_HORIZONTAL_AXIS) {
                a.C0151a c0151a = new a.C0151a(width / 2.0f, height / 2.0f);
                c0151a.setDuration(500L);
                c0151a.setFillAfter(false);
                c0151a.setInterpolator(new AccelerateInterpolator());
                animation = c0151a;
            } else if (animationType == InMobiBanner.AnimationType.ROTATE_VERTICAL_AXIS) {
                a.b bVar = new a.b(width / 2.0f, height / 2.0f);
                bVar.setDuration(500L);
                bVar.setFillAfter(false);
                bVar.setInterpolator(new AccelerateInterpolator());
                animation = bVar;
            }
            inMobiBanner.c.a(inMobiBanner);
            if (animation != null) {
                inMobiBanner.startAnimation(animation);
            }
        } catch (Exception unused) {
            ha.a((byte) 1, InMobiBanner.a, "Unexpected error while displaying Banner Ad.");
        }
        if (inMobiBanner.b != null) {
            inMobiBanner.b.onAdLoadSucceeded(inMobiBanner);
        }
        if (inMobiBanner.b != null) {
            inMobiBanner.b.onAdLoadSucceeded(inMobiBanner, adMetaInfo);
        }
        inMobiBanner.b();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null) {
            return;
        }
        if (inMobiBanner.b != null) {
            inMobiBanner.b.onAdLoadFailed(inMobiBanner, inMobiAdRequestStatus);
        }
        inMobiBanner.b();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onAdDisplayed(inMobiBanner);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null) {
            return;
        }
        if (inMobiBanner.b != null) {
            inMobiBanner.b.onAdDismissed(inMobiBanner);
        }
        inMobiBanner.b();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(Map<Object, Object> map) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onAdClicked(inMobiBanner, map);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onUserLeftApplication(inMobiBanner);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(Map<Object, Object> map) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onRewardsUnlocked(inMobiBanner, map);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(byte[] bArr) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onRequestPayloadCreated(bArr);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || inMobiBanner.b == null) {
            return;
        }
        inMobiBanner.b.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
    }
}

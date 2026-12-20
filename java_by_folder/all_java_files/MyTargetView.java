package com.my.target.ads;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.my.target.R;
import com.my.target.a;
import com.my.target.ab;
import com.my.target.ae;
import com.my.target.bj;
import com.my.target.common.CustomParams;
import com.my.target.cu;
import com.my.target.fv;
import com.my.target.io;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class MyTargetView extends FrameLayout {
    private final a adConfig;
    private AdSize adSize;
    private boolean attached;
    private bj engine;
    private boolean fixedSize;
    private MyTargetViewListener listener;
    private boolean loadCalled;
    private String[] testDevices;

    public static final class AdSize {
        public static final int BANNER_300x250 = 1;
        public static final int BANNER_320x50 = 0;
        public static final int BANNER_728x90 = 2;
        public static final int BANNER_ADAPTIVE = 3;
        private static final float MAX_HEIGHT_PROPORTION = 0.15f;
        private static final int MIN_HEIGHT = 50;
        private final int height;
        private final int heightPixels;
        private final int type;
        private final int width;
        private final int widthPixels;
        public static final AdSize ADSIZE_320x50 = new AdSize(320, 50, 0);
        public static final AdSize ADSIZE_300x250 = new AdSize(300, 250, 1);
        public static final AdSize ADSIZE_728x90 = new AdSize(728, 90, 2);

        private AdSize(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            float f = Resources.getSystem().getDisplayMetrics().density;
            this.widthPixels = (int) (i * f);
            this.heightPixels = (int) (i2 * f);
            this.type = i3;
        }

        private AdSize(int i, int i2, int i3, int i4, int i5) {
            this.width = i;
            this.height = i2;
            this.widthPixels = i3;
            this.heightPixels = i4;
            this.type = i5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static AdSize fromInt(int i, Context context) {
            if (i == 1) {
                return ADSIZE_300x250;
            }
            if (i != 2) {
                return i != 3 ? ADSIZE_320x50 : getAdSizeForCurrentOrientation(context);
            }
            return ADSIZE_728x90;
        }

        public static AdSize getAdSizeForCurrentOrientation(int i, int i2, Context context) {
            Point pointG = io.G(context);
            float f = Resources.getSystem().getDisplayMetrics().density;
            return getSize(i * f, Math.min(i2 * f, pointG.y * MAX_HEIGHT_PROPORTION));
        }

        public static AdSize getAdSizeForCurrentOrientation(int i, Context context) {
            return getSize(i * Resources.getSystem().getDisplayMetrics().density, io.G(context).y * MAX_HEIGHT_PROPORTION);
        }

        public static AdSize getAdSizeForCurrentOrientation(Context context) {
            Point pointG = io.G(context);
            return getSize(pointG.x, pointG.y * MAX_HEIGHT_PROPORTION);
        }

        private static AdSize getSize(float f, float f2) {
            float f3 = Resources.getSystem().getDisplayMetrics().density;
            float fMax = Math.max(Math.min(f > 524.0f ? (f / 728.0f) * 90.0f : (f / 320.0f) * 50.0f, f2), 50.0f * f3);
            return new AdSize((int) (f / f3), (int) (fMax / f3), (int) f, (int) fMax, 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isSame(AdSize adSize, AdSize adSize2) {
            return adSize.height == adSize2.height && adSize.width == adSize2.width && adSize.type == adSize2.type;
        }

        public int getHeight() {
            return this.height;
        }

        public int getHeightPixels() {
            return this.heightPixels;
        }

        public int getType() {
            return this.type;
        }

        public int getWidth() {
            return this.width;
        }

        public int getWidthPixels() {
            return this.widthPixels;
        }
    }

    public interface MyTargetViewListener {
        void onClick(MyTargetView myTargetView);

        void onLoad(MyTargetView myTargetView);

        void onNoAd(String str, MyTargetView myTargetView);

        void onShow(MyTargetView myTargetView);
    }

    public MyTargetView(Context context) {
        this(context, null);
    }

    public MyTargetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyTargetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fixedSize = false;
        ae.c("MyTargetView created. Version: 5.11.12");
        this.adConfig = a.newConfig(0, "");
        this.adSize = AdSize.getAdSizeForCurrentOrientation(context);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MyTargetView);
        } catch (Throwable th) {
            ae.a("unable to get view attributes: " + th.getMessage());
        }
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.adConfig.setSlotId(typedArrayObtainStyledAttributes.getInt(R.styleable.MyTargetView_myTarget_slotId, 0));
        this.adConfig.setRefreshAd(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MyTargetView_myTarget_isRefreshAd, true));
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.MyTargetView_myTarget_adSize, -1);
        if (i2 >= 0) {
            if (i2 != 3) {
                this.fixedSize = true;
            }
            this.adSize = AdSize.fromInt(i2, context);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(cu cuVar, String str) {
        MyTargetViewListener myTargetViewListener = this.listener;
        if (myTargetViewListener == null) {
            return;
        }
        if (cuVar == null) {
            if (str == null) {
                str = "no ad";
            }
            myTargetViewListener.onNoAd(str, this);
            return;
        }
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.destroy();
        }
        bj bjVarA = bj.a(this, this.adConfig);
        this.engine = bjVarA;
        bjVarA.j(this.attached);
        this.engine.a(cuVar);
        this.adConfig.setBidId(null);
    }

    public static void setDebugMode(boolean z) {
        ae.enabled = z;
        if (z) {
            ae.a("Debug mode enabled");
        }
    }

    private void setFormat() {
        a aVar;
        String str;
        if (this.adSize == AdSize.ADSIZE_320x50) {
            aVar = this.adConfig;
            str = "standard_320x50";
        } else if (this.adSize == AdSize.ADSIZE_300x250) {
            aVar = this.adConfig;
            str = "standard_300x250";
        } else if (this.adSize == AdSize.ADSIZE_728x90) {
            aVar = this.adConfig;
            str = "standard_728x90";
        } else {
            aVar = this.adConfig;
            str = "standard";
        }
        aVar.setFormat(str);
    }

    private void updateAdaptiveSize() {
        Context context = getContext();
        Point pointG = io.G(context);
        int i = pointG.x;
        float f = pointG.y;
        if (i != this.adSize.width || this.adSize.height > f * 0.15f) {
            AdSize adSizeForCurrentOrientation = AdSize.getAdSizeForCurrentOrientation(context);
            this.adSize = adSizeForCurrentOrientation;
            bj bjVar = this.engine;
            if (bjVar != null) {
                bjVar.a(adSizeForCurrentOrientation);
            }
        }
    }

    public void destroy() {
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.destroy();
            this.engine = null;
        }
        this.listener = null;
    }

    public String getAdSource() {
        bj bjVar = this.engine;
        if (bjVar != null) {
            return bjVar.ad();
        }
        return null;
    }

    public float getAdSourcePriority() {
        bj bjVar = this.engine;
        if (bjVar != null) {
            return bjVar.ae();
        }
        return 0.0f;
    }

    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    public MyTargetViewListener getListener() {
        return this.listener;
    }

    public AdSize getSize() {
        return this.adSize;
    }

    public final void handleSection(cu cuVar, AdSize adSize) {
        ab.a(cuVar, this.adConfig).a(new ab.a() { // from class: com.my.target.ads.MyTargetView.2
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cu cuVar2, String str) {
                MyTargetView.this.handleResult(cuVar2, str);
            }
        }).a(getContext());
    }

    @Deprecated
    public void init(int i) {
        init(i, true);
    }

    @Deprecated
    public void init(int i, int i2) {
        init(i, i2, true);
    }

    @Deprecated
    public void init(int i, int i2, boolean z) {
        setAdSize(AdSize.fromInt(i2, getContext()));
        this.adConfig.setSlotId(i);
        this.adConfig.setRefreshAd(z);
        this.adConfig.setTestDevices(this.testDevices);
        ae.a("MyTargetView initialized");
    }

    @Deprecated
    public void init(int i, boolean z) {
        init(i, 0, z);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.adConfig.isTrackingEnvironmentEnabled();
    }

    public boolean isTrackingLocationEnabled() {
        return this.adConfig.isTrackingLocationEnabled();
    }

    public final void load() {
        ae.a("MyTargetView load");
        this.loadCalled = true;
        setFormat();
        ab.a(this.adConfig).a(new ab.a() { // from class: com.my.target.ads.MyTargetView.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cu cuVar, String str) {
                MyTargetView.this.handleResult(cuVar, str);
            }
        }).a(getContext());
    }

    public void loadFromBid(String str) {
        this.adConfig.setBidId(str);
        this.adConfig.setRefreshAd(false);
        load();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attached = true;
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.j(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attached = false;
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.j(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!this.fixedSize) {
            updateAdaptiveSize();
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.onWindowFocusChanged(z);
        }
    }

    public void setAdSize(AdSize adSize) {
        if (adSize == null) {
            ae.a("AdSize cannot be null");
            return;
        }
        if (this.fixedSize && AdSize.isSame(this.adSize, adSize)) {
            return;
        }
        this.fixedSize = true;
        if (this.loadCalled && (AdSize.isSame(this.adSize, AdSize.ADSIZE_300x250) || AdSize.isSame(adSize, AdSize.ADSIZE_300x250))) {
            ae.a("unable to switch size to/from 300x250");
            return;
        }
        bj bjVar = this.engine;
        if (bjVar != null) {
            bjVar.a(adSize);
            View childAt = getChildAt(0);
            if (childAt instanceof fv) {
                childAt.requestLayout();
            }
        }
        this.adSize = adSize;
        setFormat();
    }

    public void setListener(MyTargetViewListener myTargetViewListener) {
        this.listener = myTargetViewListener;
    }

    public void setMediationEnabled(boolean z) {
        this.adConfig.setMediationEnabled(z);
    }

    public void setRefreshAd(boolean z) {
        this.adConfig.setRefreshAd(z);
    }

    public void setSlotId(int i) {
        this.adConfig.setSlotId(i);
    }

    public void setTrackingEnvironmentEnabled(boolean z) {
        this.adConfig.setTrackingEnvironmentEnabled(z);
    }

    public void setTrackingLocationEnabled(boolean z) {
        this.adConfig.setTrackingLocationEnabled(z);
    }

    public void withTestDevices(String... strArr) {
        this.testDevices = strArr;
        this.adConfig.setTestDevices(strArr);
    }
}

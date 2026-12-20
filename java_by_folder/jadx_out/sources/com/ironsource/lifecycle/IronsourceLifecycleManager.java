package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class IronsourceLifecycleManager implements Application.ActivityLifecycleCallbacks {
    static final long TIMEOUT_MS = 700;
    private Handler mHandler;
    private static IronsourceLifecycleManager sInstance = new IronsourceLifecycleManager();
    private static AtomicBoolean sInitialized = new AtomicBoolean(false);
    private String TAG = "IronsourceLifecycleManager";
    private int mStartedCounter = 0;
    private int mResumedCounter = 0;
    private boolean mPauseSent = true;
    private boolean mStopSent = true;
    private IronsourceLifecycleState mState = IronsourceLifecycleState.NONE;
    private List<IronsourceLifecycleListener> mObservers = new CopyOnWriteArrayList();
    private Runnable mDelayedPauseRunnable = new Runnable() { // from class: com.ironsource.lifecycle.IronsourceLifecycleManager.1
        @Override // java.lang.Runnable
        public void run() {
            IronsourceLifecycleManager.this.dispatchPauseIfNeeded();
            IronsourceLifecycleManager.this.dispatchStopIfNeeded();
        }
    };
    private IronsourceLifecycleFragment.ActivityInitializationListener mInitializationListener = new IronsourceLifecycleFragment.ActivityInitializationListener() { // from class: com.ironsource.lifecycle.IronsourceLifecycleManager.2
        @Override // com.ironsource.lifecycle.IronsourceLifecycleFragment.ActivityInitializationListener
        public void onCreate(Activity activity) {
        }

        @Override // com.ironsource.lifecycle.IronsourceLifecycleFragment.ActivityInitializationListener
        public void onStart(Activity activity) {
            IronsourceLifecycleManager.this.activityStarted(activity);
        }

        @Override // com.ironsource.lifecycle.IronsourceLifecycleFragment.ActivityInitializationListener
        public void onResume(Activity activity) {
            IronsourceLifecycleManager.this.activityResumed(activity);
        }
    };

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    public static IronsourceLifecycleManager getInstance() {
        return sInstance;
    }

    public void addObserver(IronsourceLifecycleListener ironsourceLifecycleListener) {
        if (!IronsourceLifecycleProvider.isCreated() || ironsourceLifecycleListener == null || this.mObservers.contains(ironsourceLifecycleListener)) {
            return;
        }
        this.mObservers.add(ironsourceLifecycleListener);
    }

    public void removeObserver(IronsourceLifecycleListener ironsourceLifecycleListener) {
        if (this.mObservers.contains(ironsourceLifecycleListener)) {
            this.mObservers.remove(ironsourceLifecycleListener);
        }
    }

    public IronsourceLifecycleState getCurrentState() {
        return this.mState;
    }

    public boolean isAppInBackground() {
        return this.mState == IronsourceLifecycleState.STOPPED;
    }

    void init(Context context) {
        if (sInitialized.compareAndSet(false, true)) {
            this.mHandler = new Handler(Looper.getMainLooper());
            Application application = (Application) context.getApplicationContext();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        IronsourceLifecycleFragment.injectIfNeededIn(activity);
        IronsourceLifecycleFragment ironsourceLifecycleFragment = IronsourceLifecycleFragment.get(activity);
        if (ironsourceLifecycleFragment != null) {
            ironsourceLifecycleFragment.setProcessListener(this.mInitializationListener);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activityPaused(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activityStopped(activity);
    }

    void activityStarted(Activity activity) {
        int i = this.mStartedCounter + 1;
        this.mStartedCounter = i;
        if (i == 1 && this.mStopSent) {
            Iterator<IronsourceLifecycleListener> it = this.mObservers.iterator();
            while (it.hasNext()) {
                it.next().appStarted();
            }
            this.mStopSent = false;
            this.mState = IronsourceLifecycleState.STARTED;
        }
    }

    void activityResumed(Activity activity) {
        int i = this.mResumedCounter + 1;
        this.mResumedCounter = i;
        if (i == 1) {
            if (this.mPauseSent) {
                Iterator<IronsourceLifecycleListener> it = this.mObservers.iterator();
                while (it.hasNext()) {
                    it.next().appResumed();
                }
                this.mPauseSent = false;
                this.mState = IronsourceLifecycleState.RESUMED;
                return;
            }
            this.mHandler.removeCallbacks(this.mDelayedPauseRunnable);
        }
    }

    void activityPaused(Activity activity) {
        int i = this.mResumedCounter - 1;
        this.mResumedCounter = i;
        if (i == 0) {
            this.mHandler.postDelayed(this.mDelayedPauseRunnable, TIMEOUT_MS);
        }
    }

    void activityStopped(Activity activity) {
        this.mStartedCounter--;
        dispatchStopIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchPauseIfNeeded() {
        if (this.mResumedCounter == 0) {
            this.mPauseSent = true;
            Iterator<IronsourceLifecycleListener> it = this.mObservers.iterator();
            while (it.hasNext()) {
                it.next().appPaused();
            }
            this.mState = IronsourceLifecycleState.PAUSED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchStopIfNeeded() {
        if (this.mStartedCounter == 0 && this.mPauseSent) {
            Iterator<IronsourceLifecycleListener> it = this.mObservers.iterator();
            while (it.hasNext()) {
                it.next().appStopped();
            }
            this.mStopSent = true;
            this.mState = IronsourceLifecycleState.STOPPED;
        }
    }
}

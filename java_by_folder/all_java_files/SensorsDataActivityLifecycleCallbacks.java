package com.sensorsdata.analytics.android.minisdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class SensorsDataActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "SA.LifecycleCallbacks";
    private static final SimpleDateFormat mIsFirstDayDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private final PersistentFirstDay mFirstDay;
    private final PersistentFirstStart mFirstStart;
    private final Yodo1SensorsDataAPI mSensorsDataInstance;
    private Integer startedActivityCount = 0;
    private final Object mActivityLifecycleCallbacksLock = new Object();

    public SensorsDataActivityLifecycleCallbacks(Yodo1SensorsDataAPI yodo1SensorsDataAPI, PersistentFirstStart persistentFirstStart, PersistentFirstDay persistentFirstDay) {
        this.mSensorsDataInstance = yodo1SensorsDataAPI;
        this.mFirstStart = persistentFirstStart;
        this.mFirstDay = persistentFirstDay;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            synchronized (this.mActivityLifecycleCallbacksLock) {
                try {
                    if (this.startedActivityCount.intValue() == 0) {
                        if (this.mFirstDay.get() == null) {
                            this.mFirstDay.commit(mIsFirstDayDateFormat.format(Long.valueOf(System.currentTimeMillis())));
                        }
                        this.mFirstStart.get().booleanValue();
                        try {
                            this.mSensorsDataInstance.appBecomeActive();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        this.mSensorsDataInstance.resumeTrackScreenOrientation();
                    }
                    this.startedActivityCount = Integer.valueOf(this.startedActivityCount.intValue() + 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            synchronized (this.mActivityLifecycleCallbacksLock) {
                try {
                    Integer numValueOf = Integer.valueOf(this.startedActivityCount.intValue() - 1);
                    this.startedActivityCount = numValueOf;
                    if (numValueOf.intValue() == 0) {
                        try {
                            this.mSensorsDataInstance.stopTrackScreenOrientation();
                            this.mSensorsDataInstance.appEnterBackground();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            this.mSensorsDataInstance.flush();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}

package com.vungle.warren.utility;

import com.vungle.warren.SessionData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AppSession {
    ActivityManager.LifeCycleCallback appLifeCycleCallback = new ActivityManager.LifeCycleCallback() { // from class: com.vungle.warren.utility.AppSession.1
        private long timestamp;

        @Override // com.vungle.warren.utility.ActivityManager.LifeCycleCallback
        public void onStart() {
            if (this.timestamp <= 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.timestamp;
            if (AppSession.this.sessionData == null || AppSession.this.sessionData.getTimeout() <= -1 || jCurrentTimeMillis < AppSession.this.sessionData.getTimeout() * 1000 || AppSession.this.sessionCallback == null) {
                return;
            }
            AppSession.this.sessionCallback.onSessionTimeout();
        }

        @Override // com.vungle.warren.utility.ActivityManager.LifeCycleCallback
        public void onStop() {
            this.timestamp = System.currentTimeMillis();
        }
    };
    private SessionCallback sessionCallback;
    private SessionData sessionData;

    public interface SessionCallback {
        void onSessionTimeout();
    }

    public AppSession setSessionData(SessionData sessionData) {
        this.sessionData = sessionData;
        return this;
    }

    public AppSession setSessionCallback(SessionCallback sessionCallback) {
        this.sessionCallback = sessionCallback;
        return this;
    }

    public void observe() {
        ActivityManager.getInstance().addListener(this.appLifeCycleCallback);
    }
}

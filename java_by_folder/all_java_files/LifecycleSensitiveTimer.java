package com.ironsource.lifecycle;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class LifecycleSensitiveTimer implements IronsourceLifecycleListener {
    private long timeIntervalInMs;
    private Timer timer;
    private Runnable timerTask;
    private String TAG = "INTERNAL";
    private boolean started = false;
    private Long fireTimestamp = null;

    @Override // com.ironsource.lifecycle.IronsourceLifecycleListener
    public void appPaused() {
    }

    @Override // com.ironsource.lifecycle.IronsourceLifecycleListener
    public void appResumed() {
    }

    public LifecycleSensitiveTimer(long j, Runnable runnable, boolean z) {
        this.timeIntervalInMs = j;
        this.timerTask = runnable;
        if (z) {
            startNow();
        }
    }

    public void startNow() {
        if (this.started) {
            return;
        }
        this.started = true;
        IronsourceLifecycleManager.getInstance().addObserver(this);
        this.fireTimestamp = Long.valueOf(System.currentTimeMillis() + this.timeIntervalInMs);
        if (IronsourceLifecycleManager.getInstance().isAppInBackground()) {
            return;
        }
        startTimer();
    }

    public void invalidate() {
        invalidateTimer();
        this.started = false;
        this.fireTimestamp = null;
        IronsourceLifecycleManager.getInstance().removeObserver(this);
    }

    @Override // com.ironsource.lifecycle.IronsourceLifecycleListener
    public void appStarted() {
        Long l;
        if (this.timer == null && (l = this.fireTimestamp) != null) {
            long jLongValue = l.longValue() - System.currentTimeMillis();
            this.timeIntervalInMs = jLongValue;
            if (jLongValue <= 0) {
                invalidate();
                this.timerTask.run();
            } else {
                startTimer();
            }
        }
    }

    @Override // com.ironsource.lifecycle.IronsourceLifecycleListener
    public void appStopped() {
        if (this.timer != null) {
            invalidateTimer();
        }
    }

    private void startTimer() {
        if (this.timer == null) {
            Timer timer = new Timer();
            this.timer = timer;
            timer.schedule(new TimerTask() { // from class: com.ironsource.lifecycle.LifecycleSensitiveTimer.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    LifecycleSensitiveTimer.this.timerTask.run();
                }
            }, this.timeIntervalInMs);
            Calendar.getInstance().setTimeInMillis(this.fireTimestamp.longValue());
        }
    }

    private void invalidateTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
    }
}

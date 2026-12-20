package com.ironsource.environment;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ANRHandler extends Thread {
    private static final ANRListener DEFAULT_ANR_LISTENER = new ANRListener() { // from class: com.ironsource.environment.ANRHandler.1
        @Override // com.ironsource.environment.ANRListener
        public void onAppNotResponding(ANRError aNRError) {
            throw aNRError;
        }

        @Override // com.ironsource.environment.ANRListener
        public void onANRHandlerDogGivingUp() {
            throw new RuntimeException("ANRHandler has given up");
        }
    };
    private static final InterruptionListener DEFAULT_INTERRUPTION_LISTENER = new InterruptionListener() { // from class: com.ironsource.environment.ANRHandler.2
        @Override // com.ironsource.environment.InterruptionListener
        public void onInterrupted(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    };
    private static final int DEFAULT_NUM_TRIES = 1;
    private final int _timeoutInterval;
    private ANRListener _anrListener = DEFAULT_ANR_LISTENER;
    private InterruptionListener _interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
    private final Handler _uiHandler = new Handler(Looper.getMainLooper());
    private String _namePrefix = "";
    private boolean _logThreadsWithoutStackTrace = false;
    private boolean _ignoreDebugger = false;
    private volatile int _tick = 0;
    private int tries = 1;
    private int triedCount = 0;
    private final Runnable _ticker = new Runnable() { // from class: com.ironsource.environment.ANRHandler.3
        @Override // java.lang.Runnable
        public void run() {
            ANRHandler aNRHandler = ANRHandler.this;
            aNRHandler._tick = (aNRHandler._tick + 1) % Integer.MAX_VALUE;
        }
    };

    public void setTries(int i) {
        this.tries = i;
    }

    public int getTries() {
        return this.tries;
    }

    public int getTriedCount() {
        return this.triedCount;
    }

    public ANRHandler(int i) {
        this._timeoutInterval = i;
    }

    public ANRHandler setANRListener(ANRListener aNRListener) {
        if (aNRListener == null) {
            this._anrListener = DEFAULT_ANR_LISTENER;
        } else {
            this._anrListener = aNRListener;
        }
        return this;
    }

    public ANRHandler setInterruptionListener(InterruptionListener interruptionListener) {
        if (interruptionListener == null) {
            this._interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
        } else {
            this._interruptionListener = interruptionListener;
        }
        return this;
    }

    public ANRHandler setReportThreadNamePrefix(String str) {
        if (str == null) {
            str = "";
        }
        this._namePrefix = str;
        return this;
    }

    public ANRHandler setReportMainThreadOnly() {
        this._namePrefix = null;
        return this;
    }

    public ANRHandler setLogThreadsWithoutStackTrace(boolean z) {
        this._logThreadsWithoutStackTrace = z;
        return this;
    }

    public ANRHandler setIgnoreDebugger(boolean z) {
        this._ignoreDebugger = z;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ANRError aNRErrorNewMainOnly;
        setName("|ANR-ANRHandler|");
        int i = -1;
        while (!isInterrupted() && this.triedCount < this.tries) {
            int i2 = this._tick;
            this._uiHandler.post(this._ticker);
            try {
                Thread.sleep(this._timeoutInterval);
                if (this._tick == i2) {
                    if (!this._ignoreDebugger && Debug.isDebuggerConnected()) {
                        if (this._tick != i) {
                            Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                        }
                        i = this._tick;
                    } else {
                        String str = this._namePrefix;
                        if (str != null) {
                            aNRErrorNewMainOnly = ANRError.New(str, this._logThreadsWithoutStackTrace);
                        } else {
                            aNRErrorNewMainOnly = ANRError.NewMainOnly();
                        }
                        this.triedCount++;
                        this._anrListener.onAppNotResponding(aNRErrorNewMainOnly);
                        new ExceptionLog(aNRErrorNewMainOnly.toString(), String.valueOf(System.currentTimeMillis())).Save();
                    }
                } else {
                    this.triedCount = 0;
                }
            } catch (InterruptedException e) {
                this._interruptionListener.onInterrupted(e);
                return;
            }
        }
        if (this.triedCount >= this.tries) {
            this._anrListener.onANRHandlerDogGivingUp();
        }
    }
}

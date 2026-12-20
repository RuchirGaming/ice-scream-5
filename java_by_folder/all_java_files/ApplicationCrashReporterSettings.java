package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ApplicationCrashReporterSettings {
    private int defaultAnrTimeout;
    private String reporterKeyword;
    private String reporterURL;
    private HashSet<String> keyParamsToIncludeInReporter = new HashSet<>();
    private boolean isEnabled = false;
    private boolean isANRIncluded = false;

    public HashSet<String> getKeyParamsToIncludeInReporter() {
        return this.keyParamsToIncludeInReporter;
    }

    public void setKeyParamsToIncludeInReporter(boolean z) {
        this.isEnabled = z;
    }

    public boolean isCrashReporterEnabled() {
        return this.isEnabled;
    }

    public void addKeyParamToInclude(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.keyParamsToIncludeInReporter.add(str);
    }

    public String getReporterURL() {
        return this.reporterURL;
    }

    public void setReporterURL(String str) {
        this.reporterURL = str;
    }

    public String getReporterKeyword() {
        return this.reporterKeyword;
    }

    public void setReporterKeyword(String str) {
        this.reporterKeyword = str;
    }

    public boolean isANRIncluded() {
        return this.isANRIncluded;
    }

    public void shouldIncludeANR(boolean z) {
        this.isANRIncluded = z;
    }

    public int getDefaultAnrTimeout() {
        return this.defaultAnrTimeout;
    }

    public void setDefaultAnrTimeout(int i) {
        this.defaultAnrTimeout = i;
    }
}

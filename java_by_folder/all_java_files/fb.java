package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class fb {
    private final Map<String, String> map = new HashMap();

    static boolean checkPermission(String str, Context context) {
        int iCheckCallingOrSelfPermission;
        try {
            iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission(str);
        } catch (Throwable th) {
            ae.a("unable to check " + str + " permission! Unexpected throwable in Context.checkCallingOrSelfPermission() method: " + th.getMessage());
            iCheckCallingOrSelfPermission = -1;
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    protected synchronized boolean addParam(String str, String str2) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            z = false;
        } else {
            if (str2 == null) {
                return removeParam(str);
            }
            this.map.put(str, str2);
            z = true;
        }
        return z;
    }

    protected synchronized void addParams(Map<String, String> map) {
        this.map.putAll(map);
    }

    public abstract void collectData(Context context);

    public synchronized Map<String, String> getData() {
        HashMap map;
        map = new HashMap();
        map.putAll(this.map);
        return map;
    }

    protected synchronized Map<String, String> getMap() {
        return this.map;
    }

    protected synchronized String getParam(String str) {
        return this.map.get(str);
    }

    public synchronized void putDataTo(Map<String, String> map) {
        map.putAll(this.map);
    }

    protected synchronized void removeAll() {
        this.map.clear();
    }

    protected synchronized boolean removeParam(String str) {
        boolean z;
        if (this.map.containsKey(str)) {
            this.map.remove(str);
            z = true;
        } else {
            z = false;
        }
        return z;
    }
}

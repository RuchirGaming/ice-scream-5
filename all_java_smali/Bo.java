package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Bo {
    private static final Io a = new Io("UNDEFINED_");
    protected Io b;
    protected final String c;
    protected final SharedPreferences d;
    private final Map<String, Object> e = new HashMap();
    private boolean f = false;

    public Bo(Context context, String str) {
        this.c = str;
        this.d = a(context);
        this.b = new Io(a.b(), this.c);
    }

    private SharedPreferences a(Context context) {
        return Jo.a(context, c());
    }

    private void e() {
        SharedPreferences.Editor editorEdit = this.d.edit();
        if (this.f) {
            editorEdit.clear();
            a(editorEdit);
            return;
        }
        for (Map.Entry<String, Object> entry : this.e.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == this) {
                editorEdit.remove(key);
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value != null) {
                throw new UnsupportedOperationException();
            }
        }
        a(editorEdit);
    }

    protected String b() {
        return this.c;
    }

    protected abstract String c();

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Bo> T d() {
        synchronized (this) {
            this.f = true;
            this.e.clear();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Bo> T a(String str, Object obj) {
        synchronized (this) {
            if (obj != null) {
                this.e.put(str, obj);
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Bo> T a(String str) {
        synchronized (this) {
            this.e.put(str, this);
        }
        return this;
    }

    public void a() {
        synchronized (this) {
            e();
            this.e.clear();
            this.f = false;
        }
    }

    private void a(SharedPreferences.Editor editor) {
        editor.apply();
    }
}

package com.sensorsdata.analytics.android.minisdk;

import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class PersistentIdentity<T> {
    private static final String LOGTAG = "SA.PersistentIdentity";
    private T item;
    private final Future<SharedPreferences> loadStoredPreferences;
    private final String persistentKey;
    private final PersistentSerializer serializer;

    interface PersistentSerializer<T> {
        T create();

        T load(String str);

        String save(T t);
    }

    PersistentIdentity(Future<SharedPreferences> future, String str, PersistentSerializer<T> persistentSerializer) {
        this.loadStoredPreferences = future;
        this.serializer = persistentSerializer;
        this.persistentKey = str;
    }

    void commit(T t) {
        String str;
        String str2;
        Throwable e;
        SharedPreferences sharedPreferences;
        this.item = t;
        synchronized (this.loadStoredPreferences) {
            try {
                sharedPreferences = this.loadStoredPreferences.get();
            } catch (InterruptedException e2) {
                e = e2;
                str = LOGTAG;
                str2 = "Cannot read distinct ids from sharedPreferences.";
                Log.e(str, str2, e);
                sharedPreferences = null;
            } catch (ExecutionException e3) {
                str = LOGTAG;
                str2 = "Cannot read distinct ids from sharedPreferences.";
                e = e3.getCause();
                Log.e(str, str2, e);
                sharedPreferences = null;
            }
            if (sharedPreferences == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(this.persistentKey, this.serializer.save(this.item));
            if (Build.VERSION.SDK_INT >= 9) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    T get() {
        String str;
        String str2;
        Throwable e;
        if (this.item == null) {
            synchronized (this.loadStoredPreferences) {
                String string = null;
                try {
                    SharedPreferences sharedPreferences = this.loadStoredPreferences.get();
                    if (sharedPreferences != null) {
                        string = sharedPreferences.getString(this.persistentKey, null);
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    str = LOGTAG;
                    str2 = "Cannot read distinct ids from sharedPreferences.";
                    Log.e(str, str2, e);
                } catch (ExecutionException e3) {
                    str = LOGTAG;
                    str2 = "Cannot read distinct ids from sharedPreferences.";
                    e = e3.getCause();
                    Log.e(str, str2, e);
                }
                Object objCreate = string == null ? this.serializer.create() : this.serializer.load(string);
                if (objCreate != null) {
                    commit(objCreate);
                }
            }
        }
        return this.item;
    }
}

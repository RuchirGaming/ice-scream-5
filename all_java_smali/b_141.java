package com.google.android.play.core.missingsplits;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.play.core.internal.ag;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class b implements MissingSplitsManager {
    private static final ag a = new ag("MissingSplitsManagerImpl");
    private final Context b;
    private final Runtime c;
    private final a d;
    private final AtomicReference<Boolean> e;

    b(Context context, Runtime runtime, a aVar, AtomicReference<Boolean> atomicReference) {
        this.b = context;
        this.c = runtime;
        this.d = aVar;
        this.e = atomicReference;
    }

    private final boolean a() {
        try {
            ApplicationInfo applicationInfo = this.b.getPackageManager().getApplicationInfo(this.b.getPackageName(), 128);
            return (applicationInfo == null || applicationInfo.metaData == null || !Boolean.TRUE.equals(applicationInfo.metaData.get("com.android.vending.splits.required"))) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
            a.e("App '%s' is not found in the PackageManager", this.b.getPackageName());
            return false;
        }
    }

    private final Set<String> b() {
        if (Build.VERSION.SDK_INT < 21) {
            return Collections.emptySet();
        }
        try {
            PackageInfo packageInfo = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0);
            HashSet hashSet = new HashSet();
            if (packageInfo == null || packageInfo.splitNames == null) {
                return hashSet;
            }
            Collections.addAll(hashSet, packageInfo.splitNames);
            return hashSet;
        } catch (PackageManager.NameNotFoundException unused) {
            a.e("App '%s' is not found in PackageManager", this.b.getPackageName());
            return Collections.emptySet();
        }
    }

    private static boolean c(Set<String> set) {
        return set.isEmpty() || (set.size() == 1 && set.contains(""));
    }

    private final List<ActivityManager.AppTask> d() {
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) this.b.getSystemService("activity")).getAppTasks();
        return appTasks != null ? appTasks : Collections.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // com.google.android.play.core.missingsplits.MissingSplitsManager
    public final boolean disableAppIfMissingRequiredSplits() {
        boolean zBooleanValue;
        boolean z;
        Set setEmptySet;
        boolean z2;
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        synchronized (this.e) {
            if (this.e.get() == null) {
                AtomicReference<Boolean> atomicReference = this.e;
                if (Build.VERSION.SDK_INT < 21) {
                    z2 = false;
                    atomicReference.set(Boolean.valueOf(z2));
                    zBooleanValue = this.e.get().booleanValue();
                } else {
                    try {
                        ApplicationInfo applicationInfo = this.b.getPackageManager().getApplicationInfo(this.b.getPackageName(), 128);
                        if (applicationInfo == null || applicationInfo.metaData == null || !Boolean.TRUE.equals(applicationInfo.metaData.get("com.android.vending.splits.required"))) {
                            z2 = false;
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.e.get().booleanValue();
                        } else if (Build.VERSION.SDK_INT < 21) {
                            setEmptySet = Collections.emptySet();
                            if (!setEmptySet.isEmpty() || (setEmptySet.size() == 1 && setEmptySet.contains(""))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.e.get().booleanValue();
                        } else {
                            try {
                                PackageInfo packageInfo = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0);
                                HashSet hashSet = new HashSet();
                                if (packageInfo != null && packageInfo.splitNames != null) {
                                    Collections.addAll(hashSet, packageInfo.splitNames);
                                }
                                setEmptySet = hashSet;
                            } catch (PackageManager.NameNotFoundException unused) {
                                a.e("App '%s' is not found in PackageManager", this.b.getPackageName());
                                setEmptySet = Collections.emptySet();
                            }
                            if (setEmptySet.isEmpty()) {
                            }
                            z2 = true;
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.e.get().booleanValue();
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        a.e("App '%s' is not found in the PackageManager", this.b.getPackageName());
                    }
                }
            } else {
                zBooleanValue = this.e.get().booleanValue();
            }
            throw th;
        }
        if (!zBooleanValue) {
            if (this.d.a()) {
                this.d.c();
                this.c.exit(0);
            }
            return false;
        }
        for (ActivityManager.AppTask appTask : d()) {
            if (appTask.getTaskInfo() != null && appTask.getTaskInfo().baseIntent != null && appTask.getTaskInfo().baseIntent.getComponent() != null && PlayCoreMissingSplitsActivity.class.getName().equals(appTask.getTaskInfo().baseIntent.getComponent().getClassName())) {
                return true;
            }
        }
        Iterator<ActivityManager.AppTask> it = d().iterator();
        loop1: while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
            if (taskInfo != null && taskInfo.baseIntent != null && taskInfo.baseIntent.getComponent() != null) {
                ComponentName component = taskInfo.baseIntent.getComponent();
                String className = component.getClassName();
                try {
                    Class<?> cls = Class.forName(className);
                    while (true) {
                        if (cls == null) {
                            continue;
                        } else {
                            if (cls.equals(Activity.class)) {
                                z = true;
                                break loop1;
                            }
                            Class<? super Object> superclass = cls.getSuperclass();
                            cls = superclass != cls ? superclass : null;
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    a.e("ClassNotFoundException when scanning class hierarchy of '%s'", className);
                    try {
                        if (this.b.getPackageManager().getActivityInfo(component, 0) != null) {
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                    }
                }
            }
        }
        this.d.b();
        Iterator<ActivityManager.AppTask> it2 = d().iterator();
        while (it2.hasNext()) {
            it2.next().finishAndRemoveTask();
        }
        if (z) {
            this.b.getPackageManager().setComponentEnabledSetting(new ComponentName(this.b, (Class<?>) PlayCoreMissingSplitsActivity.class), 1, 1);
            this.b.startActivity(new Intent(this.b, (Class<?>) PlayCoreMissingSplitsActivity.class).addFlags(884998144));
        }
        this.c.exit(0);
        return true;
    }

    @Override // com.google.android.play.core.missingsplits.MissingSplitsManager
    public final boolean isMissingRequiredSplits() {
        boolean zBooleanValue;
        synchronized (this.e) {
            if (this.e.get() == null) {
                AtomicReference<Boolean> atomicReference = this.e;
                boolean z = false;
                if (Build.VERSION.SDK_INT >= 21 && a() && c(b())) {
                    z = true;
                }
                atomicReference.set(Boolean.valueOf(z));
            }
            zBooleanValue = this.e.get().booleanValue();
        }
        return zBooleanValue;
    }
}

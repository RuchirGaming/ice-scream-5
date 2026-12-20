package com.yandex.metrica.uiaccessor;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class FragmentLifecycleCallback extends FragmentManager.FragmentLifecycleCallbacks {
    private final WeakReference<Activity> activityReference;
    private final a.InterfaceC0201a fragmentAttachedCallback;

    public FragmentLifecycleCallback(a.InterfaceC0201a interfaceC0201a, Activity activity) {
        this.fragmentAttachedCallback = interfaceC0201a;
        this.activityReference = new WeakReference<>(activity);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentAttached(fragmentManager, fragment, context);
        Activity activity = this.activityReference.get();
        if (activity != null) {
            this.fragmentAttachedCallback.a(activity);
        }
    }
}

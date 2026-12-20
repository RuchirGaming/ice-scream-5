package androidx.savedstate;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface SavedStateRegistryOwner extends LifecycleOwner {
    SavedStateRegistry getSavedStateRegistry();
}

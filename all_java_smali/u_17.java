package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class u implements Runnable {
    final /* synthetic */ SplitInstallRequest a;
    final /* synthetic */ w b;

    u(w wVar, SplitInstallRequest splitInstallRequest) {
        this.b = wVar;
        this.a = splitInstallRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.b.b;
        List<String> moduleNames = this.a.getModuleNames();
        List listE = w.e(this.a.getLanguages());
        Bundle bundle = new Bundle();
        bundle.putInt(TapjoyConstants.TJC_SESSION_ID, 0);
        bundle.putInt("status", 5);
        bundle.putInt("error_code", 0);
        if (!moduleNames.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(moduleNames));
        }
        if (!listE.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(listE));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        tVar.k(SplitInstallSessionState.d(bundle));
    }
}

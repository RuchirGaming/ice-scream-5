package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import com.tapjoy.TapjoyConstants;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class ak<T> extends com.google.android.play.core.internal.u {
    final com.google.android.play.core.tasks.i<T> a;
    final /* synthetic */ ar b;

    ak(ar arVar, com.google.android.play.core.tasks.i<T> iVar) {
        this.b = arVar;
        this.a = iVar;
    }

    ak(ar arVar, com.google.android.play.core.tasks.i iVar, byte[] bArr) {
        this(arVar, iVar);
    }

    ak(ar arVar, com.google.android.play.core.tasks.i iVar, char[] cArr) {
        this(arVar, iVar);
    }

    ak(ar arVar, com.google.android.play.core.tasks.i iVar, int[] iArr) {
        this(arVar, iVar);
    }

    ak(ar arVar, com.google.android.play.core.tasks.i iVar, short[] sArr) {
        this(arVar, iVar);
    }

    @Override // com.google.android.play.core.internal.v
    public void b(int i, Bundle bundle) {
        this.b.e.b();
        ar.a.d("onStartDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void c(List<Bundle> list) {
        this.b.e.b();
        ar.a.d("onGetSessionStates", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void d(Bundle bundle, Bundle bundle2) {
        this.b.f.b();
        ar.a.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // com.google.android.play.core.internal.v
    public void e(Bundle bundle, Bundle bundle2) throws RemoteException {
        this.b.e.b();
        ar.a.d("onGetChunkFileDescriptor", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void f(Bundle bundle, Bundle bundle2) {
        this.b.e.b();
        ar.a.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void g(Bundle bundle) {
        this.b.e.b();
        int i = bundle.getInt("error_code");
        ar.a.b("onError(%d)", Integer.valueOf(i));
        this.a.d(new AssetPackException(i));
    }

    @Override // com.google.android.play.core.internal.v
    public final void h(int i) {
        this.b.e.b();
        ar.a.d("onCancelDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void i() {
        this.b.e.b();
        ar.a.d("onCancelDownloads()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public final void j(int i) {
        this.b.e.b();
        ar.a.d("onGetSession(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void k(Bundle bundle) {
        this.b.e.b();
        ar.a.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString("module_name"), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt(TapjoyConstants.TJC_SESSION_ID)));
    }

    @Override // com.google.android.play.core.internal.v
    public void l(Bundle bundle) {
        this.b.e.b();
        ar.a.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString("module_name"), Integer.valueOf(bundle.getInt(TapjoyConstants.TJC_SESSION_ID)));
    }

    @Override // com.google.android.play.core.internal.v
    public void m(Bundle bundle) {
        this.b.e.b();
        ar.a.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt(TapjoyConstants.TJC_SESSION_ID)));
    }

    @Override // com.google.android.play.core.internal.v
    public void n() {
        this.b.e.b();
        ar.a.d("onRemoveModule()", new Object[0]);
    }
}

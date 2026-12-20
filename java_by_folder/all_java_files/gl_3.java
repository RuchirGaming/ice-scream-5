package com.inmobi.media;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: VastBitRateNetworkConnection.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gl extends gf {
    @Override // com.inmobi.media.gf
    public final /* bridge */ /* synthetic */ gi a() {
        return super.a();
    }

    public gl(gh ghVar) {
        super(ghVar);
    }

    @Override // com.inmobi.media.gf
    protected final gi b() {
        gi giVar = new gi();
        try {
            this.c.getResponseCode();
            try {
                giVar.b = this.c.getContentLength();
            } finally {
                this.c.disconnect();
            }
        } catch (OutOfMemoryError unused) {
            giVar.a = new gg(-3, "OUT_OF_MEMORY_ERROR");
        } catch (SocketTimeoutException unused2) {
            giVar.a = new gg(504, "HTTP_GATEWAY_TIMEOUT");
        } catch (IOException unused3) {
            giVar.a = new gg(-2, "NETWORK_IO_ERROR");
        } catch (Exception unused4) {
            giVar.a = new gg(-1, "UNKNOWN_ERROR");
        }
        return giVar;
    }
}

package okhttp3.internal.cache;

import java.io.IOException;
import okio.Sink;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}

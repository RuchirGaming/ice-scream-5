package androidx.browser.customtabs;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface PostMessageBackend {
    void onDisconnectChannel(Context appContext);

    boolean onNotifyMessageChannelReady(Bundle extras);

    boolean onPostMessage(String message, Bundle extras);
}

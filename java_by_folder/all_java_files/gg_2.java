package com.yandex.mobile.ads.impl;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class gg extends WebChromeClient {
    gg() {
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        consoleMessage.sourceId();
        Integer.valueOf(consoleMessage.lineNumber());
        return true;
    }
}

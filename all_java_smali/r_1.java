package com.tapjoy.internal;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.net.ContentHandler;
import java.net.URLConnection;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class r extends ContentHandler {
    public static final r a = new r();

    @Override // java.net.ContentHandler
    @Nullable
    public final /* synthetic */ Object getContent(URLConnection uRLConnection) {
        return a(uRLConnection);
    }

    private r() {
    }

    @Nullable
    private static Bitmap a(URLConnection uRLConnection) throws IOException {
        InputStream inputStream = uRLConnection.getInputStream();
        try {
            return s.a.b(inputStream);
        } finally {
            inputStream.close();
        }
    }

    @Nullable
    public static Bitmap a(InputStream inputStream) throws IOException {
        try {
            return s.a.b(inputStream);
        } finally {
            inputStream.close();
        }
    }
}

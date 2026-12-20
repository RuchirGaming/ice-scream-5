package com.yandex.mobile.ads.impl;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import com.yandex.mobile.ads.impl.no;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface np<T extends no> {

    public static final class a {
    }

    public interface b<T extends no> {
        np<T> a();
    }

    public static final class c {
    }

    byte[] a() throws MediaDrmException;

    a b() throws NotProvisionedException;

    byte[] c() throws DeniedByServerException, NotProvisionedException;

    c d();

    Map<String, String> e();

    T f() throws MediaCryptoException;

    Class<T> g();
}

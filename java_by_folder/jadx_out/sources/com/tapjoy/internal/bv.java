package com.tapjoy.internal;

import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class bv<Result> {
    public static ExecutorService a;
    public static by b;
    private Future<?> c;

    public abstract Result a(URI uri, InputStream inputStream);

    public abstract String b();

    public abstract String c();

    public String d() {
        return null;
    }

    public Map<String, Object> a() {
        return Collections.emptyMap();
    }

    public Map<String, Object> e() {
        return new LinkedHashMap();
    }

    protected Result f() {
        return (Result) b.a(this);
    }

    public final synchronized void a(@Nullable ca<Result> caVar, ExecutorService executorService) {
        if (this.c == null || this.c.isDone()) {
            this.c = executorService.submit(new bx(this, caVar));
        } else {
            throw new IllegalStateException("Call has not completed");
        }
    }
}

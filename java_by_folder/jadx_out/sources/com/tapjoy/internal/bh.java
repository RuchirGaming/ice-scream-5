package com.tapjoy.internal;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bh implements bg {
    public final String a;

    public bh(String str) {
        this.a = str;
    }

    @Override // com.tapjoy.internal.bg
    public final void a(Writer writer) throws IOException {
        writer.write(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bh) {
            return this.a.equals(((bh) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}

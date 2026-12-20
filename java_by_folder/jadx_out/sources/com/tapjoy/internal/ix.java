package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ix {
    static final Logger a = Logger.getLogger(ix.class.getName());

    private ix() {
    }

    public static iv a(je jeVar) {
        if (jeVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        return new iz(jeVar);
    }

    public static iu a(jd jdVar) {
        if (jdVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        return new iy(jdVar);
    }

    public static jd a(final OutputStream outputStream) {
        final jf jfVar = new jf();
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        return new jd() { // from class: com.tapjoy.internal.ix.1
            @Override // com.tapjoy.internal.jd
            public final void a(it itVar, long j) throws IOException {
                jg.a(itVar.b, 0L, j);
                while (j > 0) {
                    jfVar.a();
                    ja jaVar = itVar.a;
                    int iMin = (int) Math.min(j, jaVar.c - jaVar.b);
                    outputStream.write(jaVar.a, jaVar.b, iMin);
                    jaVar.b += iMin;
                    long j2 = iMin;
                    j -= j2;
                    itVar.b -= j2;
                    if (jaVar.b == jaVar.c) {
                        itVar.a = jaVar.a();
                        jb.a(jaVar);
                    }
                }
            }

            @Override // com.tapjoy.internal.jd, java.io.Flushable
            public final void flush() throws IOException {
                outputStream.flush();
            }

            @Override // com.tapjoy.internal.jd, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.je
            public final void close() throws IOException {
                outputStream.close();
            }

            public final String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    public static je a(final InputStream inputStream) {
        final jf jfVar = new jf();
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        return new je() { // from class: com.tapjoy.internal.ix.2
            @Override // com.tapjoy.internal.je
            public final long b(it itVar, long j) throws IOException {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    jfVar.a();
                    ja jaVarC = itVar.c(1);
                    int i = inputStream.read(jaVarC.a, jaVarC.c, (int) Math.min(j, 8192 - jaVarC.c));
                    if (i == -1) {
                        return -1L;
                    }
                    jaVarC.c += i;
                    long j2 = i;
                    itVar.b += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (ix.a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }

            @Override // com.tapjoy.internal.je, java.lang.AutoCloseable
            public final void close() throws IOException {
                inputStream.close();
            }

            public final String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}

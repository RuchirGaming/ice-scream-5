package com.tapjoy.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bj extends bi {
    public static final bi.a a = new bi.a() { // from class: com.tapjoy.internal.bj.1
        @Override // com.tapjoy.internal.bi.a
        public final bi a(Reader reader) {
            return new bj(reader);
        }

        @Override // com.tapjoy.internal.bi.a
        public final bi a(String str) {
            return new bj(new StringReader(str));
        }
    };
    private final Reader c;
    private bn k;
    private String l;
    private String m;
    private int n;
    private int o;
    private boolean p;
    private final ce b = new ce();
    private boolean d = false;
    private final char[] e = new char[1024];
    private int f = 0;
    private int g = 0;
    private int h = 1;
    private int i = 1;
    private final List<bl> j = new ArrayList();

    public bj(Reader reader) {
        a(bl.EMPTY_DOCUMENT);
        this.p = false;
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.c = reader;
    }

    @Override // com.tapjoy.internal.bk
    public final void f() throws IOException {
        a(bn.BEGIN_ARRAY);
    }

    @Override // com.tapjoy.internal.bk
    public final void g() throws IOException {
        a(bn.END_ARRAY);
    }

    @Override // com.tapjoy.internal.bk
    public final void h() throws IOException {
        a(bn.BEGIN_OBJECT);
    }

    @Override // com.tapjoy.internal.bk
    public final void i() throws IOException {
        a(bn.END_OBJECT);
    }

    private void a(bn bnVar) throws IOException {
        k();
        if (this.k != bnVar) {
            throw new IllegalStateException("Expected " + bnVar + " but was " + k());
        }
        t();
    }

    @Override // com.tapjoy.internal.bk
    public final boolean j() throws IOException {
        k();
        return (this.k == bn.END_OBJECT || this.k == bn.END_ARRAY) ? false : true;
    }

    @Override // com.tapjoy.internal.bk
    public final bn k() throws IOException {
        bn bnVar = this.k;
        if (bnVar != null) {
            return bnVar;
        }
        int[] iArr = AnonymousClass2.a;
        List<bl> list = this.j;
        switch (iArr[list.get(list.size() - 1).ordinal()]) {
            case 1:
                b(bl.NONEMPTY_DOCUMENT);
                bn bnVarV = v();
                if (this.d || this.k == bn.BEGIN_ARRAY || this.k == bn.BEGIN_OBJECT) {
                    return bnVarV;
                }
                throw new IOException("Expected JSON document to start with '[' or '{' but was " + this.k);
            case 2:
                return a(true);
            case 3:
                return a(false);
            case 4:
                return b(true);
            case 5:
                int iY = y();
                if (iY != 58) {
                    if (iY == 61) {
                        z();
                        if (this.f < this.g || a(1)) {
                            char[] cArr = this.e;
                            int i = this.f;
                            if (cArr[i] == '>') {
                                this.f = i + 1;
                            }
                        }
                    } else {
                        throw e("Expected ':'");
                    }
                }
                b(bl.NONEMPTY_OBJECT);
                return v();
            case 6:
                return b(false);
            case 7:
                try {
                    bn bnVarV2 = v();
                    if (this.d) {
                        return bnVarV2;
                    }
                    throw e("Expected EOF");
                } catch (EOFException unused) {
                    bn bnVar2 = bn.END_DOCUMENT;
                    this.k = bnVar2;
                    return bnVar2;
                }
            case 8:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.bj$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bl.values().length];
            a = iArr;
            try {
                iArr[bl.EMPTY_DOCUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bl.EMPTY_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[bl.NONEMPTY_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[bl.EMPTY_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[bl.DANGLING_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[bl.NONEMPTY_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[bl.NONEMPTY_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[bl.CLOSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private bn t() throws IOException {
        k();
        bn bnVar = this.k;
        this.k = null;
        this.m = null;
        this.l = null;
        return bnVar;
    }

    @Override // com.tapjoy.internal.bk
    public final String l() throws IOException {
        k();
        if (this.k != bn.NAME) {
            throw new IllegalStateException("Expected a name but was " + k());
        }
        String str = this.l;
        t();
        return str;
    }

    @Override // com.tapjoy.internal.bk
    public final String m() throws IOException {
        k();
        if (this.k != bn.STRING && this.k != bn.NUMBER) {
            throw new IllegalStateException("Expected a string but was " + k());
        }
        String str = this.m;
        t();
        return str;
    }

    @Override // com.tapjoy.internal.bk
    public final boolean n() throws IOException {
        k();
        if (this.k != bn.BOOLEAN) {
            throw new IllegalStateException("Expected a boolean but was " + this.k);
        }
        boolean z = this.m == "true";
        t();
        return z;
    }

    @Override // com.tapjoy.internal.bk
    public final void o() throws IOException {
        k();
        if (this.k != bn.NULL) {
            throw new IllegalStateException("Expected null but was " + this.k);
        }
        t();
    }

    @Override // com.tapjoy.internal.bk
    public final double p() throws IOException {
        k();
        if (this.k != bn.STRING && this.k != bn.NUMBER) {
            throw new IllegalStateException("Expected a double but was " + this.k);
        }
        double d = Double.parseDouble(this.m);
        t();
        return d;
    }

    @Override // com.tapjoy.internal.bk
    public final long q() throws IOException {
        long j;
        k();
        if (this.k != bn.STRING && this.k != bn.NUMBER) {
            throw new IllegalStateException("Expected a long but was " + this.k);
        }
        try {
            j = Long.parseLong(this.m);
        } catch (NumberFormatException unused) {
            double d = Double.parseDouble(this.m);
            long j2 = (long) d;
            if (j2 != d) {
                throw new NumberFormatException(this.m);
            }
            j = j2;
        }
        t();
        return j;
    }

    @Override // com.tapjoy.internal.bk
    public final int r() throws IOException {
        int i;
        k();
        if (this.k != bn.STRING && this.k != bn.NUMBER) {
            throw new IllegalStateException("Expected an int but was " + this.k);
        }
        try {
            i = Integer.parseInt(this.m);
        } catch (NumberFormatException unused) {
            double d = Double.parseDouble(this.m);
            int i2 = (int) d;
            if (i2 != d) {
                throw new NumberFormatException(this.m);
            }
            i = i2;
        }
        t();
        return i;
    }

    @Override // com.tapjoy.internal.bk, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.m = null;
        this.k = null;
        this.j.clear();
        this.j.add(bl.CLOSED);
        this.c.close();
    }

    @Override // com.tapjoy.internal.bk
    public final void s() throws IOException {
        k();
        if (this.k == bn.END_ARRAY || this.k == bn.END_OBJECT) {
            throw new IllegalStateException("Expected a value but was " + this.k);
        }
        this.p = true;
        int i = 0;
        do {
            try {
                bn bnVarT = t();
                if (bnVarT == bn.BEGIN_ARRAY || bnVarT == bn.BEGIN_OBJECT) {
                    i++;
                } else if (bnVarT == bn.END_ARRAY || bnVarT == bn.END_OBJECT) {
                    i--;
                }
            } finally {
                this.p = false;
            }
        } while (i != 0);
    }

    private bl u() {
        List<bl> list = this.j;
        return list.remove(list.size() - 1);
    }

    private void a(bl blVar) {
        this.j.add(blVar);
    }

    private void b(bl blVar) {
        List<bl> list = this.j;
        list.set(list.size() - 1, blVar);
    }

    private bn a(boolean z) throws IOException {
        if (z) {
            b(bl.NONEMPTY_ARRAY);
        } else {
            int iY = y();
            if (iY != 44) {
                if (iY != 59) {
                    if (iY == 93) {
                        u();
                        bn bnVar = bn.END_ARRAY;
                        this.k = bnVar;
                        return bnVar;
                    }
                    throw e("Unterminated array");
                }
                z();
            }
        }
        int iY2 = y();
        if (iY2 != 44 && iY2 != 59) {
            if (iY2 != 93) {
                this.f--;
                return v();
            }
            if (z) {
                u();
                bn bnVar2 = bn.END_ARRAY;
                this.k = bnVar2;
                return bnVar2;
            }
        }
        z();
        this.f--;
        this.m = "null";
        bn bnVar3 = bn.NULL;
        this.k = bnVar3;
        return bnVar3;
    }

    private bn b(boolean z) throws IOException {
        if (z) {
            if (y() == 125) {
                u();
                bn bnVar = bn.END_OBJECT;
                this.k = bnVar;
                return bnVar;
            }
            this.f--;
        } else {
            int iY = y();
            if (iY != 44 && iY != 59) {
                if (iY == 125) {
                    u();
                    bn bnVar2 = bn.END_OBJECT;
                    this.k = bnVar2;
                    return bnVar2;
                }
                throw e("Unterminated object");
            }
        }
        int iY2 = y();
        if (iY2 == 34) {
            this.l = a((char) iY2);
        } else if (iY2 == 39) {
            z();
            this.l = a((char) iY2);
        } else {
            z();
            this.f--;
            String strC = c(false);
            this.l = strC;
            if (strC.length() == 0) {
                throw e("Expected name");
            }
        }
        b(bl.DANGLING_NAME);
        bn bnVar3 = bn.NAME;
        this.k = bnVar3;
        return bnVar3;
    }

    private bn v() throws IOException {
        int iY = y();
        if (iY != 34) {
            if (iY != 39) {
                if (iY == 91) {
                    a(bl.EMPTY_ARRAY);
                    bn bnVar = bn.BEGIN_ARRAY;
                    this.k = bnVar;
                    return bnVar;
                }
                if (iY == 123) {
                    a(bl.EMPTY_OBJECT);
                    bn bnVar2 = bn.BEGIN_OBJECT;
                    this.k = bnVar2;
                    return bnVar2;
                }
                this.f--;
                return C();
            }
            z();
        }
        this.m = a((char) iY);
        bn bnVar3 = bn.STRING;
        this.k = bnVar3;
        return bnVar3;
    }

    private boolean a(int i) throws IOException {
        int i2;
        int i3;
        int i4 = 0;
        while (true) {
            i2 = this.f;
            if (i4 >= i2) {
                break;
            }
            if (this.e[i4] == '\n') {
                this.h++;
                this.i = 1;
            } else {
                this.i++;
            }
            i4++;
        }
        int i5 = this.g;
        if (i5 != i2) {
            int i6 = i5 - i2;
            this.g = i6;
            char[] cArr = this.e;
            System.arraycopy(cArr, i2, cArr, 0, i6);
        } else {
            this.g = 0;
        }
        this.f = 0;
        do {
            Reader reader = this.c;
            char[] cArr2 = this.e;
            int i7 = this.g;
            int i8 = reader.read(cArr2, i7, cArr2.length - i7);
            if (i8 == -1) {
                return false;
            }
            int i9 = this.g + i8;
            this.g = i9;
            if (this.h == 1 && (i3 = this.i) == 1 && i9 > 0 && this.e[0] == 65279) {
                this.f++;
                this.i = i3 - 1;
            }
        } while (this.g < i);
        return true;
    }

    private int w() {
        int i = this.h;
        for (int i2 = 0; i2 < this.f; i2++) {
            if (this.e[i2] == '\n') {
                i++;
            }
        }
        return i;
    }

    private int x() {
        int i = this.i;
        for (int i2 = 0; i2 < this.f; i2++) {
            i = this.e[i2] == '\n' ? 1 : i + 1;
        }
        return i;
    }

    private int y() throws IOException {
        while (true) {
            if (this.f < this.g || a(1)) {
                char[] cArr = this.e;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                char c = cArr[i];
                if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                    if (c == '#') {
                        z();
                        A();
                    } else {
                        if (c != '/') {
                            return c;
                        }
                        if (i2 == this.g && !a(1)) {
                            return c;
                        }
                        z();
                        char[] cArr2 = this.e;
                        int i3 = this.f;
                        char c2 = cArr2[i3];
                        if (c2 == '*') {
                            this.f = i3 + 1;
                            if (!d("*/")) {
                                throw e("Unterminated comment");
                            }
                            this.f += 2;
                        } else {
                            if (c2 != '/') {
                                return c;
                            }
                            this.f = i3 + 1;
                            A();
                        }
                    }
                }
            } else {
                throw new EOFException("End of input");
            }
        }
    }

    private void z() throws IOException {
        if (!this.d) {
            throw e("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void A() {
        char c;
        do {
            if (this.f >= this.g && !a(1)) {
                return;
            }
            char[] cArr = this.e;
            int i = this.f;
            this.f = i + 1;
            c = cArr[i];
            if (c == '\r') {
                return;
            }
        } while (c != '\n');
    }

    private boolean d(String str) {
        while (true) {
            if (this.f + str.length() > this.g && !a(str.length())) {
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                if (this.e[this.f + i] != str.charAt(i)) {
                    this.f++;
                }
            }
            return true;
        }
    }

    private String a(char c) throws IOException {
        StringBuilder sb = null;
        do {
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 < this.g) {
                    char[] cArr = this.e;
                    int i3 = i2 + 1;
                    this.f = i3;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        if (this.p) {
                            return "skipped!";
                        }
                        if (sb == null) {
                            return this.b.a(cArr, i, (i3 - i) - 1);
                        }
                        sb.append(cArr, i, (i3 - i) - 1);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        if (sb == null) {
                            sb = new StringBuilder();
                        }
                        sb.append(this.e, i, (this.f - i) - 1);
                        sb.append(B());
                        i = this.f;
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.e, i, this.f - i);
        } while (a(1));
        throw e("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x004a. Please report as an issue. */
    private String c(boolean z) throws IOException {
        this.n = -1;
        int i = 0;
        this.o = 0;
        String string = null;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.f;
                if (i3 + i2 < this.g) {
                    char c = this.e[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z();
                    }
                    i = i2;
                } else if (i2 < this.e.length) {
                    if (!a(i2 + 1)) {
                        this.e[this.g] = 0;
                        i = i2;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.e, this.f, i2);
                    this.o += i2;
                    this.f += i2;
                    if (!a(1)) {
                    }
                }
                if (z && sb == null) {
                    this.n = this.f;
                } else if (this.p) {
                    string = "skipped!";
                } else if (sb == null) {
                    string = this.b.a(this.e, this.f, i);
                } else {
                    sb.append(this.e, this.f, i);
                    string = sb.toString();
                }
                this.o += i;
                this.f += i;
                return string;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" near ");
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(this.f, 20);
        sb2.append(this.e, this.f - iMin, iMin);
        sb2.append(this.e, this.f, Math.min(this.g - this.f, 20));
        sb.append((Object) sb2);
        return sb.toString();
    }

    private char B() throws IOException {
        if (this.f == this.g && !a(1)) {
            throw e("Unterminated escape sequence");
        }
        char[] cArr = this.e;
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        char c = cArr[i];
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            return c;
        }
        if (i2 + 4 > this.g && !a(4)) {
            throw e("Unterminated escape sequence");
        }
        String strA = this.b.a(this.e, this.f, 4);
        this.f += 4;
        return (char) Integer.parseInt(strA, 16);
    }

    private bn C() throws IOException {
        this.m = c(true);
        if (this.o == 0) {
            throw e("Expected literal value");
        }
        bn bnVarD = D();
        this.k = bnVarD;
        if (bnVarD == bn.STRING) {
            z();
        }
        return this.k;
    }

    private bn D() {
        int i = this.n;
        if (i == -1) {
            return bn.STRING;
        }
        if (this.o == 4) {
            char[] cArr = this.e;
            if ('n' == cArr[i] || 'N' == cArr[i]) {
                char[] cArr2 = this.e;
                int i2 = this.n;
                if ('u' == cArr2[i2 + 1] || 'U' == cArr2[i2 + 1]) {
                    char[] cArr3 = this.e;
                    int i3 = this.n;
                    if ('l' == cArr3[i3 + 2] || 'L' == cArr3[i3 + 2]) {
                        char[] cArr4 = this.e;
                        int i4 = this.n;
                        if ('l' == cArr4[i4 + 3] || 'L' == cArr4[i4 + 3]) {
                            this.m = "null";
                            return bn.NULL;
                        }
                    }
                }
            }
        }
        if (this.o == 4) {
            char[] cArr5 = this.e;
            int i5 = this.n;
            if ('t' == cArr5[i5] || 'T' == cArr5[i5]) {
                char[] cArr6 = this.e;
                int i6 = this.n;
                if ('r' == cArr6[i6 + 1] || 'R' == cArr6[i6 + 1]) {
                    char[] cArr7 = this.e;
                    int i7 = this.n;
                    if ('u' == cArr7[i7 + 2] || 'U' == cArr7[i7 + 2]) {
                        char[] cArr8 = this.e;
                        int i8 = this.n;
                        if ('e' == cArr8[i8 + 3] || 'E' == cArr8[i8 + 3]) {
                            this.m = "true";
                            return bn.BOOLEAN;
                        }
                    }
                }
            }
        }
        if (this.o == 5) {
            char[] cArr9 = this.e;
            int i9 = this.n;
            if ('f' == cArr9[i9] || 'F' == cArr9[i9]) {
                char[] cArr10 = this.e;
                int i10 = this.n;
                if ('a' == cArr10[i10 + 1] || 'A' == cArr10[i10 + 1]) {
                    char[] cArr11 = this.e;
                    int i11 = this.n;
                    if ('l' == cArr11[i11 + 2] || 'L' == cArr11[i11 + 2]) {
                        char[] cArr12 = this.e;
                        int i12 = this.n;
                        if ('s' == cArr12[i12 + 3] || 'S' == cArr12[i12 + 3]) {
                            char[] cArr13 = this.e;
                            int i13 = this.n;
                            if ('e' == cArr13[i13 + 4] || 'E' == cArr13[i13 + 4]) {
                                this.m = "false";
                                return bn.BOOLEAN;
                            }
                        }
                    }
                }
            }
        }
        this.m = this.b.a(this.e, this.n, this.o);
        return a(this.e, this.n, this.o);
    }

    private static bn a(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        char c;
        char c2 = cArr[i];
        if (c2 == '-') {
            int i5 = i + 1;
            i3 = i5;
            c2 = cArr[i5];
        } else {
            i3 = i;
        }
        if (c2 == '0') {
            i4 = i3 + 1;
            c = cArr[i4];
        } else if (c2 >= '1' && c2 <= '9') {
            i4 = i3 + 1;
            c = cArr[i4];
            while (c >= '0' && c <= '9') {
                i4++;
                c = cArr[i4];
            }
        } else {
            return bn.STRING;
        }
        if (c == '.') {
            i4++;
            c = cArr[i4];
            while (c >= '0' && c <= '9') {
                i4++;
                c = cArr[i4];
            }
        }
        if (c == 'e' || c == 'E') {
            int i6 = i4 + 1;
            char c3 = cArr[i6];
            if (c3 == '+' || c3 == '-') {
                i6++;
                c3 = cArr[i6];
            }
            if (c3 >= '0' && c3 <= '9') {
                i4 = i6 + 1;
                char c4 = cArr[i4];
                while (c4 >= '0' && c4 <= '9') {
                    i4++;
                    c4 = cArr[i4];
                }
            } else {
                return bn.STRING;
            }
        }
        if (i4 == i + i2) {
            return bn.NUMBER;
        }
        return bn.STRING;
    }

    private IOException e(String str) throws bp {
        throw new bp(str + " at line " + w() + " column " + x());
    }
}

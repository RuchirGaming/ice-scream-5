package com.tapjoy.internal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class bi implements bf, bk {
    private HashMap<String, Object> a;

    public static bi a(InputStream inputStream) {
        return a.a().a(inputStream);
    }

    public static bi b(String str) {
        return a.a().a(str);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static abstract class a {
        private static a a;

        public static a a() {
            a aVar = a;
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = bj.a;
            a = aVar2;
            return aVar2;
        }

        public final bi a(InputStream inputStream) {
            return a(new InputStreamReader(inputStream, jo.c));
        }

        public bi a(String str) {
            return a(new ByteArrayInputStream(str.getBytes(jo.c.name())));
        }

        public bi a(Reader reader) {
            return a(ka.a(reader).toString());
        }
    }

    @Override // com.tapjoy.internal.bf
    public final Object a(String str) {
        HashMap<String, Object> map = this.a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.tapjoy.internal.bf
    public final void a(String str, Object obj) {
        if (this.a == null) {
            this.a = new HashMap<>();
        }
        this.a.put(str, obj);
    }

    public final boolean a() {
        return k() == bn.BEGIN_OBJECT;
    }

    private boolean t() {
        if (k() != bn.NULL) {
            return false;
        }
        o();
        return true;
    }

    public final String b() {
        if (t()) {
            return null;
        }
        return m();
    }

    public final String c(String str) {
        return t() ? str : m();
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.bi$1, reason: invalid class name */
    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bn.values().length];
            a = iArr;
            try {
                iArr[bn.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bn.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[bn.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[bn.BOOLEAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[bn.NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[bn.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private Object u() {
        bn bnVarK = k();
        switch (AnonymousClass1.a[bnVarK.ordinal()]) {
            case 1:
                return c();
            case 2:
                return d();
            case 3:
                o();
                return null;
            case 4:
                return Boolean.valueOf(n());
            case 5:
                return new cd(m());
            case 6:
                return m();
            default:
                throw new IllegalStateException("Expected a value but was ".concat(String.valueOf(bnVarK)));
        }
    }

    public final <E> List<E> c() {
        LinkedList linkedList = new LinkedList();
        a(linkedList);
        return linkedList;
    }

    private void a(List list) {
        f();
        while (j()) {
            list.add(u());
        }
        g();
    }

    public final Map<String, Object> d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap);
        return linkedHashMap;
    }

    public final void a(Map map) {
        h();
        while (j()) {
            map.put(l(), u());
        }
        i();
    }

    @Nullable
    public final <T> T a(bd<T> bdVar) {
        if (t()) {
            return null;
        }
        return bdVar.a(this);
    }

    public final <T> void a(List<T> list, bd<T> bdVar) {
        f();
        while (j()) {
            list.add(bdVar.a(this));
        }
        g();
    }

    private static URI d(String str) throws bq {
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new bq(e);
        }
    }

    public final URL e() {
        URI uri = (URI) a("BASE_URI");
        if (uri != null) {
            return uri.resolve(d(m())).toURL();
        }
        return new URL(m());
    }
}

package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.os.ResultReceiver;
import com.yandex.metrica.CounterConfiguration;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ge {
    public final C1704ns.a a;
    public final a b;
    public final ResultReceiver c;

    public static class a implements InterfaceC1409cs<a, a> {
        public final String a;
        public final String b;
        public final String c;
        public final String d;
        public final Boolean e;
        public final Location f;
        public final Boolean g;
        public final Integer h;
        public final Integer i;
        public final Integer j;
        public final Boolean k;
        public final Boolean l;
        public final Boolean m;
        public final Map<String, String> n;
        public final Integer o;
        public final Boolean p;
        public final Boolean q;

        a(String str, String str2, String str3, String str4, Boolean bool, Location location, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, Boolean bool4, Boolean bool5, Map<String, String> map, Integer num4, Boolean bool6, Boolean bool7) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = bool;
            this.f = location;
            this.g = bool2;
            this.m = bool3;
            this.h = num;
            this.i = num2;
            this.j = num3;
            this.k = bool4;
            this.l = bool5;
            this.n = map;
            this.o = num4;
            this.p = bool6;
            this.q = bool7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.a;
            if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 == null ? aVar.b != null : !str2.equals(aVar.b)) {
                return false;
            }
            String str3 = this.c;
            if (str3 == null ? aVar.c != null : !str3.equals(aVar.c)) {
                return false;
            }
            String str4 = this.d;
            if (str4 == null ? aVar.d != null : !str4.equals(aVar.d)) {
                return false;
            }
            Boolean bool = this.e;
            if (bool == null ? aVar.e != null : !bool.equals(aVar.e)) {
                return false;
            }
            Location location = this.f;
            if (location == null ? aVar.f != null : !location.equals(aVar.f)) {
                return false;
            }
            Boolean bool2 = this.g;
            if (bool2 == null ? aVar.g != null : !bool2.equals(aVar.g)) {
                return false;
            }
            Integer num = this.h;
            if (num == null ? aVar.h != null : !num.equals(aVar.h)) {
                return false;
            }
            Integer num2 = this.i;
            if (num2 == null ? aVar.i != null : !num2.equals(aVar.i)) {
                return false;
            }
            Integer num3 = this.j;
            if (num3 == null ? aVar.j != null : !num3.equals(aVar.j)) {
                return false;
            }
            Boolean bool3 = this.k;
            if (bool3 == null ? aVar.k != null : !bool3.equals(aVar.k)) {
                return false;
            }
            Boolean bool4 = this.l;
            if (bool4 == null ? aVar.l != null : !bool4.equals(aVar.l)) {
                return false;
            }
            Boolean bool5 = this.m;
            if (bool5 == null ? aVar.m != null : !bool5.equals(aVar.m)) {
                return false;
            }
            Map<String, String> map = this.n;
            if (map == null ? aVar.n != null : !map.equals(aVar.n)) {
                return false;
            }
            Integer num4 = this.o;
            if (num4 == null ? aVar.o != null : !num4.equals(aVar.o)) {
                return false;
            }
            Boolean bool6 = this.p;
            Boolean bool7 = aVar.p;
            if (bool6 != null) {
                return bool6.equals(bool7);
            }
            return bool7 == null;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.d;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            Boolean bool = this.e;
            int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
            Location location = this.f;
            int iHashCode6 = (iHashCode5 + (location != null ? location.hashCode() : 0)) * 31;
            Boolean bool2 = this.g;
            int iHashCode7 = (iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            Integer num = this.h;
            int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
            Integer num2 = this.i;
            int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.j;
            int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 31;
            Boolean bool3 = this.k;
            int iHashCode11 = (iHashCode10 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            Boolean bool4 = this.l;
            int iHashCode12 = (iHashCode11 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
            Boolean bool5 = this.m;
            int iHashCode13 = (iHashCode12 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
            Map<String, String> map = this.n;
            int iHashCode14 = (iHashCode13 + (map != null ? map.hashCode() : 0)) * 31;
            Integer num4 = this.o;
            int iHashCode15 = (iHashCode14 + (num4 != null ? num4.hashCode() : 0)) * 31;
            Boolean bool6 = this.p;
            return iHashCode15 + (bool6 != null ? bool6.hashCode() : 0);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean b(a aVar) {
            return equals(aVar);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public a a(a aVar) {
            return new a((String) C1549hy.b(this.a, aVar.a), (String) C1549hy.b(this.b, aVar.b), (String) C1549hy.b(this.c, aVar.c), (String) C1549hy.b(this.d, aVar.d), (Boolean) C1549hy.b(this.e, aVar.e), (Location) C1549hy.b(this.f, aVar.f), (Boolean) C1549hy.b(this.g, aVar.g), (Boolean) C1549hy.b(this.m, aVar.m), (Integer) C1549hy.b(this.h, aVar.h), (Integer) C1549hy.b(this.i, aVar.i), (Integer) C1549hy.b(this.j, aVar.j), (Boolean) C1549hy.b(this.k, aVar.k), (Boolean) C1549hy.b(this.l, aVar.l), (Map) C1549hy.b(this.n, aVar.n), (Integer) C1549hy.b(this.o, aVar.o), (Boolean) C1549hy.b(this.p, aVar.p), (Boolean) C1549hy.b(this.q, aVar.q));
        }

        public a(CounterConfiguration counterConfiguration, Map<String, String> map) {
            this(counterConfiguration.e(), counterConfiguration.c(), counterConfiguration.b(), counterConfiguration.a(), counterConfiguration.p(), counterConfiguration.h(), counterConfiguration.o(), counterConfiguration.d(), counterConfiguration.m(), counterConfiguration.i(), counterConfiguration.f(), counterConfiguration.q(), counterConfiguration.n(), map, counterConfiguration.j(), counterConfiguration.k(), counterConfiguration.g());
        }

        public a() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
    }

    public Ge(Ce ce) {
        this(new C1704ns.a(ce), new a(ce.b(), ce.a().a()), ce.a().c());
    }

    public Ge(C1704ns.a aVar, a aVar2, ResultReceiver resultReceiver) {
        this.a = aVar;
        this.b = aVar2;
        this.c = resultReceiver;
    }
}

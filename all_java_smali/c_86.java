package com.bytedance.sdk.openadsdk.preload.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    private final Map<Type, com.bytedance.sdk.openadsdk.preload.a.h<?>> a;
    private final com.bytedance.sdk.openadsdk.preload.a.b.b.b b = com.bytedance.sdk.openadsdk.preload.a.b.b.b.a();

    public c(Map<Type, com.bytedance.sdk.openadsdk.preload.a.h<?>> map) {
        this.a = map;
    }

    public <T> i<T> a(com.bytedance.sdk.openadsdk.preload.a.c.a<T> aVar) {
        final Type typeB = aVar.b();
        Class<? super T> clsA = aVar.a();
        final com.bytedance.sdk.openadsdk.preload.a.h<?> hVar = this.a.get(typeB);
        if (hVar != null) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.1
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) hVar.a(typeB);
                }
            };
        }
        final com.bytedance.sdk.openadsdk.preload.a.h<?> hVar2 = this.a.get(clsA);
        if (hVar2 != null) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.7
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) hVar2.a(typeB);
                }
            };
        }
        i<T> iVarA = a(clsA);
        if (iVarA != null) {
            return iVarA;
        }
        i<T> iVarA2 = a(typeB, clsA);
        return iVarA2 != null ? iVarA2 : b(typeB, clsA);
    }

    private <T> i<T> a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.b.a(declaredConstructor);
            }
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.8
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> i<T> a(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.9
                    @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                    public T a() {
                        return (T) new TreeSet();
                    }
                };
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.10
                    @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                    public T a() {
                        Type type2 = type;
                        if (type2 instanceof ParameterizedType) {
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return (T) EnumSet.noneOf((Class) type3);
                            }
                            throw new com.bytedance.sdk.openadsdk.preload.a.m("Invalid EnumSet type: " + type.toString());
                        }
                        throw new com.bytedance.sdk.openadsdk.preload.a.m("Invalid EnumSet type: " + type.toString());
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.11
                    @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                    public T a() {
                        return (T) new LinkedHashSet();
                    }
                };
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.12
                    @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                    public T a() {
                        return (T) new ArrayDeque();
                    }
                };
            }
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.13
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) new ArrayList();
                }
            };
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.14
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) new ConcurrentSkipListMap();
                }
            };
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.2
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) new ConcurrentHashMap();
                }
            };
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.3
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) new TreeMap();
                }
            };
        }
        if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(com.bytedance.sdk.openadsdk.preload.a.c.a.a(((ParameterizedType) type).getActualTypeArguments()[0]).a())) {
            return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.4
                @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
                public T a() {
                    return (T) new LinkedHashMap();
                }
            };
        }
        return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.5
            @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
            public T a() {
                return (T) new h();
            }
        };
    }

    private <T> i<T> b(final Type type, final Class<? super T> cls) {
        return new i<T>() { // from class: com.bytedance.sdk.openadsdk.preload.a.b.c.6
            private final m d = m.a();

            @Override // com.bytedance.sdk.openadsdk.preload.a.b.i
            public T a() {
                try {
                    return (T) this.d.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
                }
            }
        };
    }

    public String toString() {
        return this.a.toString();
    }
}

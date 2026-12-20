package com.yandex.mobile.ads.impl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class km {
    public static Object a(Class<?> cls, String str, Object... objArr) {
        return a(null, cls, str, objArr);
    }

    public static Object a(Object obj, String str, Object... objArr) {
        return a(obj, obj.getClass(), str, objArr);
    }

    private static Object a(Object obj, Class<?> cls, String str, Object... objArr) {
        Object objInvoke = null;
        try {
            Method methodC = c(cls, str, objArr);
            if (methodC == null) {
                return null;
            }
            methodC.setAccessible(true);
            objInvoke = methodC.invoke(obj, objArr);
            methodC.setAccessible(false);
            return objInvoke;
        } catch (Exception unused) {
            return objInvoke;
        }
    }

    public static Object a(Object obj, String str) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            try {
                declaredField.setAccessible(false);
                return obj2;
            } catch (Exception unused) {
                return obj2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static <T> T a(Class<T> cls, Object... objArr) {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            boolean zIsAccessible = declaredConstructor.isAccessible();
            if (!zIsAccessible) {
                declaredConstructor.setAccessible(true);
            }
            T tNewInstance = declaredConstructor.newInstance(objArr);
            if (!zIsAccessible) {
                declaredConstructor.setAccessible(false);
            }
            return tNewInstance;
        } catch (Exception unused) {
            cls.getCanonicalName();
            Arrays.toString(objArr);
            return null;
        }
    }

    public static boolean b(Class<?> cls, String str, Object... objArr) {
        try {
            return c(cls, str, objArr) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Method c(Class<?> cls, String str, Object... objArr) {
        Class<?>[] clsArrA = a(objArr);
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                if (a(method, str, clsArrA)) {
                    return method;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    private static boolean a(Method method, String str, Class<?>... clsArr) {
        return str.equals(method.getName()) && a(method, clsArr);
    }

    private static boolean a(Method method, Class<?>[] clsArr) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length != clsArr.length) {
            return false;
        }
        for (int i = 0; i < parameterTypes.length; i++) {
            if (!parameterTypes[i].isAssignableFrom(clsArr[i])) {
                return false;
            }
        }
        return true;
    }

    private static Class<?>[] a(Object... objArr) {
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        return clsArr;
    }

    public static Class<?> a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}

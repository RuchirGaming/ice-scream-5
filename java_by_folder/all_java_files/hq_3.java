package com.inmobi.media;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONConverter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hq<T> {
    private static final String a = hq.class.getSimpleName();
    private static boolean b;
    private Map<hv, hu> c = new HashMap();

    public static void a(boolean z) {
        b = z;
    }

    public static void a(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        if (cls.isAssignableFrom(obj2.getClass())) {
            Object objCast = cls.cast(obj2);
            for (Field field : cls.getDeclaredFields()) {
                try {
                    field.setAccessible(true);
                    field.set(objCast, field.get(obj));
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    private static boolean b(Object obj, Object obj2) {
        if (obj.getClass() == obj2.getClass()) {
            if (obj.getClass() == Integer.TYPE) {
                return ((Integer) obj).intValue() == ((Integer) obj2).intValue();
            }
            if (obj.getClass() == Long.TYPE) {
                return ((Long) obj).longValue() == ((Long) obj2).longValue();
            }
            if (obj.getClass() == Boolean.TYPE) {
                return ((Boolean) obj).booleanValue() == ((Boolean) obj2).booleanValue();
            }
            if (obj.getClass() == Double.TYPE) {
                return ((Double) obj).doubleValue() == ((Double) obj2).doubleValue();
            }
            if (obj.getClass() == Byte.TYPE) {
                return ((Byte) obj).byteValue() == ((Byte) obj2).byteValue();
            }
            if (obj.getClass() == Short.TYPE) {
                return ((Short) obj).shortValue() == ((Short) obj2).shortValue();
            }
            return obj.equals(obj2);
        }
        if (obj.getClass() == Integer.class && obj2.getClass() == Long.class) {
            return ((Integer) obj).intValue() == ((Long) obj2).intValue();
        }
        if (obj.getClass() == Long.class && obj2.getClass() == Integer.class) {
            return ((Long) obj).intValue() == ((Integer) obj2).intValue();
        }
        return obj.equals(obj2);
    }

    private static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object obj = jSONArray.get(i);
                Object obj2 = jSONArray2.get(i);
                if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                    if (!a((JSONObject) obj, (JSONObject) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
                    if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!b(obj, obj2)) {
                    return false;
                }
            } catch (JSONException unused) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                Object obj2 = jSONObject2.get(next);
                if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                    if (!a((JSONObject) obj, (JSONObject) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
                    if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!b(obj, obj2)) {
                    return false;
                }
            } catch (JSONException unused) {
            }
        }
        return true;
    }

    public hq<T> a(hv hvVar, hu huVar) {
        this.c.put(hvVar, huVar);
        return this;
    }

    private static boolean a(Class<?> cls) {
        return Integer.TYPE == cls || Integer.class == cls || Boolean.TYPE == cls || Boolean.class == cls || Double.TYPE == cls || Double.class == cls || Float.TYPE == cls || Float.class == cls || Long.TYPE == cls || Long.class == cls || String.class == cls;
    }

    private JSONObject a(Object obj, Class<?> cls) {
        JSONObject jSONObject;
        try {
            cls.getSimpleName();
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass == null || Object.class == superclass) {
                jSONObject = null;
            } else {
                Class<? super Object> superclass2 = cls.getSuperclass();
                superclass2.getSimpleName();
                jSONObject = a(obj, (Class<?>) superclass2);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            for (Field field : cls.getDeclaredFields()) {
                boolean z = true;
                field.setAccessible(true);
                if (field.get(obj) == null) {
                    field.getName();
                } else {
                    Class<?> type = field.getType();
                    if (!Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(hp.class)) {
                        if (Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() != type) {
                            z = false;
                        }
                        if (!z) {
                            String name = field.getName();
                            if (Integer.TYPE == type || Integer.class == type) {
                                jSONObject.put(name, ((Integer) field.get(obj)).intValue());
                            } else if (Boolean.TYPE == type || Boolean.class == type) {
                                jSONObject.put(name, ((Boolean) field.get(obj)).booleanValue());
                            } else if (Double.TYPE == type || Double.class == type) {
                                jSONObject.put(name, ((Double) field.get(obj)).doubleValue());
                            } else if (Float.TYPE == type || Float.class == type) {
                                jSONObject.put(name, ((Float) field.get(obj)).floatValue());
                            } else if (Long.TYPE == type || Long.class == type) {
                                jSONObject.put(name, ((Long) field.get(obj)).longValue());
                            } else if (String.class == type || JSONObject.class == type || JSONArray.class == type) {
                                jSONObject.put(name, field.get(obj));
                            } else if (Map.class.isAssignableFrom(type)) {
                                if (this.c.get(new hv(name, cls)) instanceof ht) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    Object obj2 = field.get(obj);
                                    if (obj2 != null) {
                                        Map map = (Map) obj2;
                                        for (Object obj3 : map.keySet()) {
                                            Object objA = map.get(obj3);
                                            if (objA != null) {
                                                if (!a(objA.getClass())) {
                                                    objA = a(objA, objA.getClass());
                                                }
                                                jSONObject2.put(obj3.toString(), objA);
                                            }
                                        }
                                    }
                                    jSONObject.put(name, jSONObject2);
                                } else {
                                    type.getSimpleName();
                                }
                            } else if (List.class.isAssignableFrom(type)) {
                                if (this.c.get(new hv(name, cls)) instanceof hs) {
                                    JSONArray jSONArray = new JSONArray();
                                    Object obj4 = field.get(obj);
                                    if (obj4 != null) {
                                        for (Object obj5 : (List) obj4) {
                                            if (obj5 != null) {
                                                Object objA2 = a(obj5.getClass()) ? obj5 : a(obj5, obj5.getClass());
                                                if (objA2 == null) {
                                                    obj5.getClass();
                                                } else {
                                                    jSONArray.put(objA2);
                                                }
                                            }
                                        }
                                    }
                                    jSONObject.put(name, jSONArray);
                                } else {
                                    type.getSimpleName();
                                }
                            } else {
                                Object obj6 = field.get(obj);
                                if (obj6 != null) {
                                    jSONObject.put(name, a(obj6, obj6.getClass()));
                                } else {
                                    type.getSimpleName();
                                }
                            }
                        }
                    }
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject a(T t) {
        return a((Object) t, t.getClass());
    }

    public T a(JSONObject jSONObject, Class<T> cls) {
        return cls.cast(a(jSONObject, cls, null, null));
    }

    /* JADX WARN: Code duplicated, block: B:156:0x02d1  */
    /* JADX WARN: Multi-variable type inference failed */
    private Object a(JSONObject jSONObject, Class<?> cls, Object obj, Object obj2) {
        Object objNewInstance;
        Object objValueOf;
        Field[] fieldArr;
        int i;
        Object objValueOf2;
        Object objA;
        Field[] fieldArr2;
        int i2;
        Object objA2;
        Object objValueOf3;
        Object objValueOf4;
        Object obj3 = null;
        try {
            cls.getSimpleName();
            boolean z = true;
            if (obj2 == null) {
                try {
                    Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                    if (declaredConstructors.length == 0) {
                        objNewInstance = cls.newInstance();
                    } else {
                        Constructor<?> constructor = declaredConstructors[0];
                        constructor.setAccessible(true);
                        int length = constructor.getParameterTypes().length;
                        if (length == 0) {
                            objNewInstance = constructor.newInstance(new Object[0]);
                        } else {
                            Object[] objArr = new Object[length];
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            int length2 = parameterTypes.length;
                            int i3 = 0;
                            int i4 = 0;
                            while (i3 < length2) {
                                Class<?> cls2 = parameterTypes[i3];
                                int i5 = i4 + 1;
                                if (Integer.TYPE == cls2 || Long.TYPE == cls2) {
                                    objValueOf = 0;
                                } else if (Boolean.TYPE == cls2) {
                                    objValueOf = Boolean.FALSE;
                                } else {
                                    objValueOf = (Double.TYPE == cls2 || Float.TYPE == cls2) ? Double.valueOf(0.0d) : null;
                                }
                                objArr[i4] = objValueOf;
                                i3++;
                                i4 = i5;
                            }
                            objNewInstance = constructor.newInstance(objArr);
                        }
                    }
                } catch (Exception unused) {
                    return null;
                }
            } else {
                objNewInstance = obj2;
            }
            if (cls.getSuperclass() != null) {
                Class<? super Object> superclass = cls.getSuperclass();
                superclass.getSimpleName();
                objNewInstance = a(jSONObject, superclass, obj, objNewInstance);
            }
            Field[] declaredFields = cls.getDeclaredFields();
            int length3 = declaredFields.length;
            int i6 = 0;
            while (i6 < length3) {
                Field field = declaredFields[i6];
                field.setAccessible(z);
                String name = field.getName();
                if (!jSONObject.has(name) || field.isAnnotationPresent(hp.class)) {
                    fieldArr = declaredFields;
                    i = length3;
                } else {
                    Class<?> type = field.getType();
                    if (Modifier.isStatic(field.getModifiers())) {
                        fieldArr = declaredFields;
                        i = length3;
                    } else {
                        if (Integer.TYPE == type) {
                            field.setInt(objNewInstance, jSONObject.getInt(name));
                        } else if (Integer.class == type) {
                            field.set(objNewInstance, jSONObject.get(name));
                        } else if (Boolean.TYPE == type) {
                            field.setBoolean(objNewInstance, jSONObject.getBoolean(name));
                        } else if (Boolean.class == type) {
                            field.set(objNewInstance, Boolean.valueOf(jSONObject.getBoolean(name)));
                        } else if (Double.TYPE == type) {
                            field.setDouble(objNewInstance, jSONObject.getDouble(name));
                        } else if (Double.class == type) {
                            field.set(objNewInstance, Double.valueOf(jSONObject.getDouble(name)));
                        } else if (Float.TYPE == type) {
                            field.setFloat(objNewInstance, (float) jSONObject.getDouble(name));
                        } else if (Float.class == type) {
                            field.set(objNewInstance, Float.valueOf((float) jSONObject.getDouble(name)));
                        } else if (Long.TYPE == type) {
                            field.setLong(objNewInstance, jSONObject.getLong(name));
                        } else if (Long.class == type) {
                            field.set(objNewInstance, Long.valueOf(jSONObject.getLong(name)));
                        } else if (String.class == type) {
                            field.set(objNewInstance, jSONObject.optString(name));
                        } else if (JSONObject.class == type) {
                            field.set(objNewInstance, jSONObject.getJSONObject(name));
                        } else if (JSONArray.class == type) {
                            field.set(objNewInstance, jSONObject.getJSONArray(name));
                        } else if (Map.class.isAssignableFrom(type)) {
                            hu huVar = this.c.get(new hv(name, cls));
                            if (huVar instanceof ht) {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(name);
                                if (jSONObjectOptJSONObject != null) {
                                    ht htVar = (ht) huVar;
                                    Map map = (Map) htVar.b.construct();
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        if (!a((Class<?>) htVar.a)) {
                                            fieldArr2 = declaredFields;
                                            i2 = length3;
                                            objA2 = a(jSONObjectOptJSONObject.getJSONObject(next), (Class<Object>) htVar.a);
                                        } else {
                                            Class<V> cls3 = htVar.a;
                                            GenericDeclaration genericDeclaration = htVar.a;
                                            if (Integer.class == genericDeclaration) {
                                                try {
                                                    objValueOf3 = Integer.valueOf(jSONObjectOptJSONObject.getInt(next));
                                                } catch (Exception unused2) {
                                                    return null;
                                                }
                                            } else {
                                                if (Double.class == genericDeclaration) {
                                                    objValueOf3 = Double.valueOf(jSONObjectOptJSONObject.getDouble(next));
                                                } else if (Float.class == genericDeclaration) {
                                                    fieldArr2 = declaredFields;
                                                    i2 = length3;
                                                    objValueOf4 = Float.valueOf((float) jSONObjectOptJSONObject.getDouble(next));
                                                } else {
                                                    fieldArr2 = declaredFields;
                                                    i2 = length3;
                                                    if (Long.class == genericDeclaration) {
                                                        objValueOf4 = Long.valueOf(jSONObjectOptJSONObject.getLong(next));
                                                    } else {
                                                        objValueOf4 = jSONObjectOptJSONObject.get(next);
                                                    }
                                                }
                                                objA2 = cls3.cast(objValueOf4);
                                            }
                                            objValueOf4 = objValueOf3;
                                            fieldArr2 = declaredFields;
                                            i2 = length3;
                                            objA2 = cls3.cast(objValueOf4);
                                        }
                                        map.put(next, objA2);
                                        declaredFields = fieldArr2;
                                        length3 = i2;
                                    }
                                    fieldArr = declaredFields;
                                    i = length3;
                                    field.set(objNewInstance, map);
                                }
                            } else {
                                fieldArr = declaredFields;
                                i = length3;
                                type.getSimpleName();
                            }
                        } else {
                            fieldArr = declaredFields;
                            i = length3;
                            if (List.class.isAssignableFrom(type)) {
                                hu huVar2 = this.c.get(new hv(name, cls));
                                if (huVar2 instanceof hs) {
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(name);
                                    if (jSONArrayOptJSONArray != null) {
                                        hs hsVar = (hs) huVar2;
                                        List listA = hsVar.a();
                                        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                                            Class clsB = hsVar.b();
                                            if (Integer.class == clsB) {
                                                objValueOf2 = Integer.valueOf(jSONArrayOptJSONArray.getInt(i7));
                                            } else if (Double.class == clsB) {
                                                objValueOf2 = Double.valueOf(jSONArrayOptJSONArray.getDouble(i7));
                                            } else if (Float.class == clsB) {
                                                objValueOf2 = Float.valueOf((float) jSONArrayOptJSONArray.getDouble(i7));
                                            } else if (Long.class == clsB) {
                                                objValueOf2 = Long.valueOf(jSONArrayOptJSONArray.getLong(i7));
                                            } else {
                                                objValueOf2 = jSONArrayOptJSONArray.get(i7);
                                            }
                                            if (a(objValueOf2.getClass())) {
                                                objA = hsVar.b().cast(objValueOf2);
                                            } else {
                                                objA = a(jSONArrayOptJSONArray.getJSONObject(i7), (Class<Object>) hsVar.b());
                                            }
                                            if (objA != null) {
                                                listA.add(objA);
                                            }
                                        }
                                        field.set(objNewInstance, listA);
                                    }
                                } else {
                                    cls.getSimpleName();
                                }
                            } else {
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(name);
                                if (jSONObjectOptJSONObject2 != null) {
                                    try {
                                        field.set(objNewInstance, a(jSONObjectOptJSONObject2, type, objNewInstance, null));
                                    } catch (Exception unused3) {
                                        return null;
                                    }
                                } else {
                                    cls.getSimpleName();
                                }
                            }
                        }
                        fieldArr = declaredFields;
                        i = length3;
                    }
                }
                i6++;
                declaredFields = fieldArr;
                length3 = i;
                obj3 = null;
                z = true;
            }
            return objNewInstance;
        } catch (Exception unused4) {
            return obj3;
        }
    }
}

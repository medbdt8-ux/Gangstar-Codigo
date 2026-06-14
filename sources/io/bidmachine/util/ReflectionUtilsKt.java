package io.bidmachine.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ReflectionUtilsKt {
    @Nullable
    public static final Object findAndInvokeMethod(@NotNull Class<?> cls, @NotNull String methodName, @NotNull Class<?>[] parameterTypes, @NotNull Object[] parameterObjects, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterObjects, "parameterObjects");
        try {
            return invokeMethod(cls, methodName, parameterTypes, parameterObjects, obj);
        } catch (Throwable unused) {
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                return findAndInvokeMethod(superclass, methodName, parameterTypes, parameterObjects, obj);
            }
            return null;
        }
    }

    public static /* synthetic */ Object findAndInvokeMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, Object obj, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            obj = null;
        }
        return findAndInvokeMethod(cls, str, clsArr, objArr, obj);
    }

    public static final boolean findAndSetValue(@NotNull Class<?> cls, @NotNull String fieldName, @Nullable Object obj, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Field fieldFindField = findField(cls, fieldName);
        return fieldFindField != null && setSafely(fieldFindField, obj2, obj);
    }

    public static /* synthetic */ boolean findAndSetValue$default(Class cls, String str, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = null;
        }
        return findAndSetValue(cls, str, obj, obj2);
    }

    public static final boolean findAndSetValueByPath(@NotNull Object obj, @NotNull String[] path, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length == 0) {
            return false;
        }
        Field fieldFindField = null;
        for (String str : path) {
            fieldFindField = findField(obj, str);
            if (fieldFindField == null || (obj = getSafely(fieldFindField, obj)) == null) {
                return false;
            }
        }
        return fieldFindField != null && setSafely(fieldFindField, obj, obj2);
    }

    @Nullable
    public static final Field findField(@NotNull Class<?> cls, @NotNull String fieldName) {
        Field fieldPeekField;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        try {
            fieldPeekField = peekField(cls, fieldName);
        } catch (Throwable unused) {
            fieldPeekField = null;
        }
        if (fieldPeekField != null) {
            return fieldPeekField;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            return findField((Class<?>) superclass, fieldName);
        }
        return null;
    }

    @Nullable
    public static final Object findValue(@NotNull Class<?> cls, @NotNull String fieldName, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Field fieldFindField = findField(cls, fieldName);
        if (fieldFindField != null) {
            return getSafely(fieldFindField, obj);
        }
        return null;
    }

    public static /* synthetic */ Object findValue$default(Class cls, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return findValue(cls, str, obj);
    }

    @Nullable
    public static final Object findValueByPath(@NotNull Object obj, @NotNull String[] path) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length == 0) {
            return null;
        }
        for (String str : path) {
            obj = findValue(obj, str);
            if (obj == null) {
                return null;
            }
        }
        return obj;
    }

    @Nullable
    public static final Object getSafely(@NotNull Field field, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(field, "<this>");
        try {
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final Object getValue(@NotNull Class<?> cls, @NotNull String fieldName, @Nullable Object obj) throws NoSuchFieldException, SecurityException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return getSafely(peekField(cls, fieldName), obj);
    }

    public static /* synthetic */ Object getValue$default(Class cls, String str, Object obj, int i10, Object obj2) throws NoSuchFieldException, SecurityException {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return getValue(cls, str, obj);
    }

    @Nullable
    public static final Object invokeMethod(@NotNull Class<?> cls, @NotNull String methodName, @NotNull Class<?>[] parameterTypes, @NotNull Object[] parameterObjects, @Nullable Object obj) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterObjects, "parameterObjects");
        Method declaredMethod = cls.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, Arrays.copyOf(parameterObjects, parameterObjects.length));
    }

    public static /* synthetic */ Object invokeMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, Object obj, int i10, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if ((i10 & 8) != 0) {
            obj = null;
        }
        return invokeMethod(cls, str, clsArr, objArr, obj);
    }

    @NotNull
    public static final Field peekField(@NotNull Class<?> cls, @NotNull String fieldName) throws NoSuchFieldException, SecurityException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Field declaredField = cls.getDeclaredField(fieldName);
        declaredField.setAccessible(true);
        Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(fieldNa…isAccessible = true\n    }");
        return declaredField;
    }

    public static final boolean setSafely(@NotNull Field field, @Nullable Object obj, @Nullable Object obj2) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(field, "<this>");
        try {
            field.set(obj, obj2);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public static final boolean setValue(@NotNull Class<?> cls, @NotNull String fieldName, @Nullable Object obj, @Nullable Object obj2) throws NoSuchFieldException, SecurityException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return setSafely(peekField(cls, fieldName), obj2, obj);
    }

    public static /* synthetic */ boolean setValue$default(Class cls, String str, Object obj, Object obj2, int i10, Object obj3) throws NoSuchFieldException, SecurityException {
        if ((i10 & 4) != 0) {
            obj2 = null;
        }
        return setValue(cls, str, obj, obj2);
    }

    public static final boolean findAndSetValue(@NotNull Object obj, @NotNull String fieldName, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return findAndSetValue(obj.getClass(), fieldName, obj2, obj);
    }

    @Nullable
    public static final Object findValue(@NotNull Object obj, @NotNull String fieldName) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return findValue(obj.getClass(), fieldName, obj);
    }

    @Nullable
    public static final Object findAndInvokeMethod(@NotNull Object obj, @NotNull String methodName, @NotNull Class<?>[] parameterTypes, @NotNull Object[] parameterObjects) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterObjects, "parameterObjects");
        return findAndInvokeMethod(obj.getClass(), methodName, parameterTypes, parameterObjects, obj);
    }

    @Nullable
    public static final Field findField(@NotNull Object obj, @NotNull String fieldName) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return findField(obj.getClass(), fieldName);
    }
}

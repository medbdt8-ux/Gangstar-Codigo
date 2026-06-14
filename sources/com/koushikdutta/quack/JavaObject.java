package com.koushikdutta.quack;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaObject implements QuackObject, QuackJavaObject {
    private final QuackContext quackContext;
    private final Object target;

    public JavaObject(QuackContext quackContext, Object obj) {
        this.quackContext = quackContext;
        this.target = obj;
    }

    private Field findField(final String str, final Class cls) {
        return QuackContext.javaObjectFields.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.c
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return this.f40019a.lambda$findField$2(cls, str);
            }
        }, str, cls.getDeclaredFields());
    }

    public static Method getGetterMethod(final String str, final Method[] methodArr) {
        return QuackContext.javaObjectGetter.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.e
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return JavaObject.lambda$getGetterMethod$0(methodArr, str);
            }
        }, str, methodArr);
    }

    private Object getMap(Object obj) {
        Object obj2 = this.target;
        if (obj2 instanceof Map) {
            return this.quackContext.coerceJavaToJavaScript(((Map) obj2).get(obj));
        }
        return null;
    }

    public static Method getSetterMethod(final String str, final Method[] methodArr) {
        return QuackContext.javaObjectSetter.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.g
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return JavaObject.lambda$getSetterMethod$1(methodArr, str);
            }
        }, str, methodArr);
    }

    private static boolean hasMethod(Class cls, String str, boolean z10) {
        for (Method method : cls.getMethods()) {
            if (!z10 || Modifier.isStatic(method.getModifiers())) {
                if (method.getName().equals(str)) {
                    return true;
                }
                QuackMethodName quackMethodName = (QuackMethodName) method.getAnnotation(QuackMethodName.class);
                if (quackMethodName != null && quackMethodName.name().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Constructor lambda$construct$4(Constructor[] constructorArr, ArrayList arrayList) {
        Constructor constructor = null;
        int i10 = Integer.MAX_VALUE;
        for (Constructor constructor2 : constructorArr) {
            int iAbs = Math.abs(arrayList.size() - constructor2.getParameterTypes().length) * 1000;
            for (int i11 = 0; i11 < Math.min(constructor2.getParameterTypes().length, arrayList.size()); i11++) {
                Class<?> cls = (Class) arrayList.get(i11);
                Class<?> cls2 = constructor2.getParameterTypes()[i11];
                if (cls2 == cls) {
                    iAbs -= 4;
                }
                if (QuackContext.isNumberClass(cls2) && QuackContext.isNumberClass(cls)) {
                    iAbs -= 3;
                } else if ((cls2 == Long.class || cls2 == Long.TYPE) && cls == String.class) {
                    iAbs -= 2;
                } else if (cls == null || cls2.isAssignableFrom(cls)) {
                    iAbs--;
                }
            }
            if (iAbs < i10) {
                constructor = constructor2;
                i10 = iAbs;
            }
        }
        return constructor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Field lambda$findField$2(Class cls, String str) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.getName().equals(str) && (field.getModifiers() & 8) == 0 && (field.getModifiers() & 1) != 0) {
                return field;
            }
        }
        Object obj = this.target;
        if (!(obj instanceof Class)) {
            return null;
        }
        for (Field field2 : ((Class) obj).getDeclaredFields()) {
            if (field2.getName().equals(str) && (field2.getModifiers() & 8) != 0 && (field2.getModifiers() & 1) != 0) {
                return field2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$get$3(Class cls, String str) {
        if (hasMethod(cls, str, false)) {
            return Boolean.TRUE;
        }
        Object obj = this.target;
        return obj instanceof Class ? Boolean.valueOf(hasMethod((Class) obj, str, true)) : Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Method lambda$getGetterMethod$0(Method[] methodArr, String str) {
        QuackProperty quackProperty;
        for (Method method : methodArr) {
            if (method.getParameterTypes().length == 0 && method.getReturnType() != Void.TYPE && method.getReturnType() != Void.class && (quackProperty = (QuackProperty) method.getAnnotation(QuackProperty.class)) != null) {
                String strName = quackProperty.name();
                if (QuackContext.isEmpty(strName)) {
                    strName = method.getName();
                }
                if (strName.equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Method lambda$getSetterMethod$1(Method[] methodArr, String str) {
        QuackProperty quackProperty;
        for (Method method : methodArr) {
            if (method.getParameterTypes().length == 1 && ((method.getReturnType() == Void.TYPE || method.getReturnType() == Void.class) && (quackProperty = (QuackProperty) method.getAnnotation(QuackProperty.class)) != null)) {
                String strName = quackProperty.name();
                if (QuackContext.isEmpty(strName)) {
                    strName = method.getName();
                }
                if (strName.equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    private void noSet() {
        throw new UnsupportedOperationException("can not set value on this JavaObject");
    }

    private boolean putMap(Object obj, Object obj2) {
        Object obj3 = this.target;
        if (obj3 instanceof Map) {
            ((Map) obj3).put(obj, obj2);
            return true;
        }
        noSet();
        return false;
    }

    @Override // com.koushikdutta.quack.QuackObject
    public Object callMethod(Object obj, Object... objArr) {
        throw new UnsupportedOperationException("can not call " + this.target);
    }

    public Object callProperty(Object obj, Object... objArr) {
        obj.getClass();
        Object obj2 = get(obj);
        if (obj2 instanceof QuackObject) {
            return ((QuackObject) obj2).callMethod(this, objArr);
        }
        throw new UnsupportedOperationException("can not call " + this.target);
    }

    @Override // com.koushikdutta.quack.QuackObject
    public Object construct(Object... objArr) {
        Object obj = this.target;
        if (!(obj instanceof Class)) {
            return super.construct(objArr);
        }
        Class cls = (Class) obj;
        final Constructor<?>[] constructors = cls.getConstructors();
        if (constructors.length == 0) {
            try {
                return cls.newInstance();
            } catch (Exception e10) {
                return new IllegalArgumentException(e10);
            }
        }
        final ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Object obj2 = objArr[i11];
            arrayList.add(obj2 != null ? obj2.getClass() : null);
            i11++;
        }
        Constructor constructorMemoize = QuackContext.javaObjectConstructorCandidates.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.d
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return JavaObject.lambda$construct$4(constructors, arrayList);
            }
        }, this.target, constructors, arrayList.toArray());
        try {
            int length2 = constructorMemoize.getParameterTypes().length;
            if (constructorMemoize.isVarArgs()) {
                length2--;
            }
            ArrayList arrayList2 = new ArrayList();
            while (i10 < length2) {
                if (i10 < objArr.length) {
                    arrayList2.add(this.quackContext.coerceJavaScriptToJava(constructorMemoize.getParameterTypes()[i10], objArr[i10]));
                } else {
                    arrayList2.add(null);
                }
                i10++;
            }
            if (constructorMemoize.isVarArgs()) {
                Class<?> componentType = constructorMemoize.getParameterTypes()[length2].getComponentType();
                ArrayList arrayList3 = new ArrayList();
                while (i10 < objArr.length) {
                    arrayList3.add(this.quackContext.coerceJavaScriptToJava(componentType, objArr[i10]));
                    i10++;
                }
                arrayList2.add(JavaMethodObject.toArray(componentType, arrayList3));
            } else if (i10 < objArr.length) {
                System.err.println("dropping javascript to java arguments on the floor: " + (objArr.length - i10) + " " + constructorMemoize.toString());
            }
            return this.quackContext.coerceJavaToJavaScript(constructorMemoize.newInstance(arrayList2.toArray()));
        } catch (IllegalAccessException e11) {
            throw new IllegalArgumentException(constructorMemoize.toString(), e11);
        } catch (IllegalArgumentException e12) {
            throw new IllegalArgumentException(constructorMemoize.toString(), e12);
        } catch (InstantiationException e13) {
            throw new IllegalArgumentException(constructorMemoize.toString(), e13);
        } catch (InvocationTargetException e14) {
            if (e14.getTargetException() instanceof RuntimeException) {
                throw ((RuntimeException) e14.getTargetException());
            }
            throw new IllegalArgumentException(constructorMemoize.toString(), e14);
        }
    }

    public Object get(int i10) {
        if (this.target.getClass().isArray()) {
            return Array.get(this.target, i10);
        }
        Object obj = this.target;
        if (obj instanceof List) {
            return ((List) obj).get(i10);
        }
        return null;
    }

    @Override // com.koushikdutta.quack.QuackJavaObject
    public Object getObject() {
        return this.target;
    }

    public boolean set(int i10, Object obj) {
        Object obj2 = this.target;
        if (obj2 instanceof Array) {
            Array.set(obj2, i10, obj);
            return true;
        }
        if (obj2 instanceof List) {
            ((List) obj2).set(i10, obj);
            return true;
        }
        noSet();
        return false;
    }

    @Override // com.koushikdutta.quack.QuackObject
    public Object get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number.doubleValue() == number.intValue()) {
                return get(number.intValue());
            }
        }
        return getMap(obj);
    }

    @Override // com.koushikdutta.quack.QuackObject
    public boolean set(Object obj, Object obj2) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number.doubleValue() == number.intValue()) {
                return set(number.intValue(), obj2);
            }
        }
        return obj instanceof String ? set((String) obj, obj2) : putMap(obj, obj2);
    }

    public Object get(final String str) {
        Object map = getMap(str);
        if (map != null) {
            return map;
        }
        final Class<?> cls = this.target.getClass();
        if (!Proxy.isProxyClass(cls)) {
            if (cls.isArray() && "length".equals(str)) {
                return Integer.valueOf(Array.getLength(this.target));
            }
            Field fieldFindField = findField(str, cls);
            if (fieldFindField != null) {
                try {
                    return this.quackContext.coerceJavaToJavaScript(fieldFindField.get(this.target));
                } catch (IllegalAccessException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
        }
        Method getterMethod = getGetterMethod(str, cls.getMethods());
        if (getterMethod != null) {
            try {
                return this.quackContext.coerceJavaToJavaScript(getterMethod.invoke(this.target, null));
            } catch (Exception e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        if (QuackContext.javaObjectMethods.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.f
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return this.f40029a.lambda$get$3(cls, str);
            }
        }, str, cls.getMethods()).booleanValue()) {
            return new JavaMethodObject(this.quackContext, this.target, str);
        }
        return null;
    }

    public boolean set(String str, Object obj) {
        Class<?> cls = this.target.getClass();
        Field fieldFindField = findField(str, cls);
        if (fieldFindField != null) {
            try {
                fieldFindField.set(this.target, this.quackContext.coerceJavaScriptToJava(fieldFindField.getType(), obj));
                return true;
            } catch (IllegalAccessException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        Method setterMethod = getSetterMethod(str, cls.getMethods());
        if (setterMethod == null) {
            return putMap(str, obj);
        }
        try {
            QuackContext quackContext = this.quackContext;
            quackContext.coerceJavaToJavaScript(setterMethod.invoke(this.target, quackContext.coerceJavaScriptToJava(setterMethod.getParameterTypes()[0], obj)));
            return true;
        } catch (Exception e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}

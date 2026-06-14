package com.koushikdutta.quack;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class JavaMethodObject implements QuackMethodObject {
    Object originalThis;
    QuackContext quackContext;
    String target;

    public JavaMethodObject(QuackContext quackContext, Object obj, String str) {
        this.quackContext = quackContext;
        this.originalThis = obj;
        this.target = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Method lambda$callMethod$0(Method[] methodArr, ArrayList arrayList) {
        QuackMethodName quackMethodName;
        Method method = null;
        int i10 = Integer.MAX_VALUE;
        for (Method method2 : methodArr) {
            if (method2.getName().equals(this.target) || ((quackMethodName = (QuackMethodName) method2.getAnnotation(QuackMethodName.class)) != null && quackMethodName.name().equals(this.target))) {
                int iAbs = Math.abs(arrayList.size() - method2.getParameterTypes().length) * 1000;
                for (int i11 = 0; i11 < Math.min(method2.getParameterTypes().length, arrayList.size()); i11++) {
                    Class<?> cls = (Class) arrayList.get(i11);
                    Class<?> cls2 = method2.getParameterTypes()[i11];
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
                    method = method2;
                    i10 = iAbs;
                }
            }
        }
        return method;
    }

    public static <T> T[] toArray(Class<T> cls, ArrayList<T> arrayList) {
        return (T[]) arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, 0));
    }

    @Override // com.koushikdutta.quack.QuackObject
    public Object callMethod(Object obj, Object... objArr) {
        if (obj == null || (obj instanceof JavaScriptObject)) {
            obj = this.originalThis;
        }
        if (obj == null) {
            throw new UnsupportedOperationException("can not call " + this.target);
        }
        Object objCoerceJavaScriptToJava = this.quackContext.coerceJavaScriptToJava(Object.class, obj);
        final Method[] methods = getMethods(objCoerceJavaScriptToJava);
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
        Method methodMemoize = QuackContext.javaObjectMethodCandidates.memoize(new MemoizeFunc() { // from class: com.koushikdutta.quack.b
            @Override // com.koushikdutta.quack.MemoizeFunc
            public final Object process() {
                return this.f40014a.lambda$callMethod$0(methods, arrayList);
            }
        }, this.target, methods, arrayList.toArray());
        if (methodMemoize == null) {
            throw new UnsupportedOperationException("can not call " + this.target);
        }
        Object obj3 = getThis(objCoerceJavaScriptToJava, methodMemoize);
        try {
            Method interfaceMethod = QuackContext.getInterfaceMethod(methodMemoize);
            QuackMethodCoercion quackMethodCoercion = this.quackContext.JavaScriptToJavaMethodCoercions.get(interfaceMethod);
            if (quackMethodCoercion != null) {
                return quackMethodCoercion.invoke(interfaceMethod, obj3, objArr);
            }
            int length2 = methodMemoize.getParameterTypes().length;
            if (methodMemoize.isVarArgs()) {
                length2--;
            }
            ArrayList arrayList2 = new ArrayList();
            while (i10 < length2) {
                if (i10 < objArr.length) {
                    arrayList2.add(this.quackContext.coerceJavaScriptToJava(methodMemoize.getParameterTypes()[i10], objArr[i10]));
                } else {
                    arrayList2.add(null);
                }
                i10++;
            }
            if (methodMemoize.isVarArgs()) {
                Class<?> componentType = methodMemoize.getParameterTypes()[length2].getComponentType();
                ArrayList arrayList3 = new ArrayList();
                while (i10 < objArr.length) {
                    arrayList3.add(this.quackContext.coerceJavaScriptToJava(componentType, objArr[i10]));
                    i10++;
                }
                arrayList2.add(toArray(componentType, arrayList3));
            } else if (i10 < objArr.length) {
                System.err.println("dropping javascript to java arguments on the floor: " + (objArr.length - i10) + " " + methodMemoize.toString());
            }
            return this.quackContext.coerceJavaToJavaScript(methodMemoize.invoke(obj3, arrayList2.toArray()));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (InvocationTargetException e12) {
            if (e12.getTargetException() instanceof RuntimeException) {
                throw ((RuntimeException) e12.getTargetException());
            }
            if (e12.getTargetException() instanceof Error) {
                throw ((Error) e12.getTargetException());
            }
            throw new RuntimeException(e12.getTargetException());
        }
    }

    public Method[] getMethods(Object obj) {
        Method[] methods = obj.getClass().getMethods();
        if (!(obj instanceof Class)) {
            return methods;
        }
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, methods);
        Collections.addAll(arrayList, ((Class) obj).getMethods());
        return (Method[]) arrayList.toArray(new Method[0]);
    }

    public Object getThis(Object obj, Method method) {
        return obj;
    }
}

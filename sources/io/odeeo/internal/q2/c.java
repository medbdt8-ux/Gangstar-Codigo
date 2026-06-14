package io.odeeo.internal.q2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes10.dex */
public interface c<R, T> {

    public static abstract class a {
        public static Type a(int i10, ParameterizedType parameterizedType) {
            return w.b(i10, parameterizedType);
        }

        public abstract c<?, ?> get(Type type, Annotation[] annotationArr, s sVar);

        public static Class<?> a(Type type) {
            return w.b(type);
        }
    }

    T adapt(b<R> bVar);

    Type responseType();
}

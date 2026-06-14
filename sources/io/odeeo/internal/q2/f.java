package io.odeeo.internal.q2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public interface f<F, T> {

    public static abstract class a {
        public static Type a(int i10, ParameterizedType parameterizedType) {
            return w.b(i10, parameterizedType);
        }

        public f<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
            return null;
        }

        public f<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }

        public f<?, String> stringConverter(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }

        public static Class<?> a(Type type) {
            return w.b(type);
        }
    }

    T convert(F f10) throws IOException;
}

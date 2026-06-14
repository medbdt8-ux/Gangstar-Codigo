package io.odeeo.internal.q2;

import io.odeeo.internal.q2.f;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f.a f74104a = new m();

    public static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f<ResponseBody, T> f74105a;

        public a(f<ResponseBody, T> fVar) {
            this.f74105a = fVar;
        }

        @Override // io.odeeo.internal.q2.f
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f74105a.convert(responseBody));
        }
    }

    @Override // io.odeeo.internal.q2.f.a
    public f<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, s sVar) {
        if (f.a.a(type) != Optional.class) {
            return null;
        }
        return new a(sVar.responseBodyConverter(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}

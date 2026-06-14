package io.odeeo.internal.r2;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.odeeo.internal.q2.f;
import io.odeeo.internal.q2.s;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gson f74802a;

    public a(Gson gson) {
        this.f74802a = gson;
    }

    public static a create() {
        return create(new Gson());
    }

    @Override // io.odeeo.internal.q2.f.a
    public f<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
        return new b(this.f74802a, this.f74802a.getAdapter(TypeToken.get(type)));
    }

    @Override // io.odeeo.internal.q2.f.a
    public f<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, s sVar) {
        return new c(this.f74802a, this.f74802a.getAdapter(TypeToken.get(type)));
    }

    public static a create(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }
}

package io.odeeo.internal.x1;

import io.odeeo.internal.q2.s;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f76304c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f76305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final s f76306b;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public h(@NotNull k odeeoSDKApi, @NotNull s retrofitInitAndConfig) {
        Intrinsics.checkNotNullParameter(odeeoSDKApi, "odeeoSDKApi");
        Intrinsics.checkNotNullParameter(retrofitInitAndConfig, "retrofitInitAndConfig");
        this.f76305a = odeeoSDKApi;
        this.f76306b = retrofitInitAndConfig;
    }

    public static /* synthetic */ io.odeeo.internal.q2.f converter$default(h hVar, Class cls, Annotation[] annotationArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            annotationArr = new Annotation[0];
        }
        return hVar.converter(cls, annotationArr);
    }

    @NotNull
    public final <T> io.odeeo.internal.q2.f<ResponseBody, T> converter(@NotNull Class<T> clazz, @NotNull Annotation[] annotations) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        io.odeeo.internal.q2.f<ResponseBody, T> fVarResponseBodyConverter = this.f76306b.responseBodyConverter(clazz, annotations);
        Intrinsics.checkNotNullExpressionValue(fVarResponseBodyConverter, "retrofitInitAndConfig.re…erter(clazz, annotations)");
        return fVarResponseBodyConverter;
    }

    @NotNull
    public final k getOdeeoSDKApi() {
        return this.f76305a;
    }

    @NotNull
    public final s getRetrofitInitAndConfig() {
        return this.f76306b;
    }
}

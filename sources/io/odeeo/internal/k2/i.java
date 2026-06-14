package io.odeeo.internal.k2;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f72879a = new i();

    public static final class a extends Throwable {

        @SerializedName("error_code")
        @Expose
        @Nullable
        private final Integer code;

        @SerializedName("error")
        @Expose
        @Nullable
        private final String message;

        public a(@Nullable Integer num, @Nullable String str) {
            this.code = num;
            this.message = str;
        }

        public static /* synthetic */ a copy$default(a aVar, Integer num, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = aVar.code;
            }
            if ((i10 & 2) != 0) {
                str = aVar.getMessage();
            }
            return aVar.copy(num, str);
        }

        @Nullable
        public final Integer component1() {
            return this.code;
        }

        @Nullable
        public final String component2() {
            return getMessage();
        }

        @NotNull
        public final a copy(@Nullable Integer num, @Nullable String str) {
            return new a(num, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.code, aVar.code) && Intrinsics.areEqual(getMessage(), aVar.getMessage());
        }

        @Nullable
        public final Integer getCode() {
            return this.code;
        }

        @Override // java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            Integer num = this.code;
            return ((num == null ? 0 : num.hashCode()) * 31) + (getMessage() != null ? getMessage().hashCode() : 0);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "AppConfigError(code=" + this.code + ", message=" + ((Object) getMessage()) + ')';
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.ErrorUtils", f = "ErrorUtils.kt", i = {0, 1}, l = {TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER, 82}, m = "processError", n = {"result", "result"}, s = {"L$0", "L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72881b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72883d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72881b = obj;
            this.f72883d |= Integer.MIN_VALUE;
            return i.this.processError(null, null, null, null, this);
        }
    }

    @Nullable
    public final a parseError$odeeoSdk_release(@NotNull io.odeeo.internal.x1.h networkManager, @Nullable ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        io.odeeo.internal.q2.f fVarConverter$default = io.odeeo.internal.x1.h.converter$default(networkManager, a.class, null, 2, null);
        if (responseBody == null) {
            return null;
        }
        try {
            return (a) fVarConverter$default.convert(responseBody);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.w(e10, e10.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processError(@org.jetbrains.annotations.NotNull io.odeeo.internal.c.a<? extends io.odeeo.internal.v1.a> r8, @org.jetbrains.annotations.NotNull io.odeeo.internal.x1.n r9, @org.jetbrains.annotations.NotNull io.odeeo.internal.x1.h r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.a<? extends java.lang.Throwable>> r12) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.k2.i.processError(io.odeeo.internal.c.a, io.odeeo.internal.x1.n, io.odeeo.internal.x1.h, java.lang.String, jc.c):java.lang.Object");
    }
}

package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3489fe {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f37153c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37154d = 2070;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f37155e = 2080;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37156f = 2090;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f37157g = 2100;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f37158h = 2110;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f37160b;

    /* JADX INFO: renamed from: com.ironsource.fe$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public C3489fe(int i10, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.f37159a = i10;
        this.f37160b = errorMessage;
    }

    public final int a() {
        return this.f37159a;
    }

    @NotNull
    public final String b() {
        return this.f37160b;
    }

    public final int c() {
        return this.f37159a;
    }

    @NotNull
    public final String d() {
        return this.f37160b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3489fe)) {
            return false;
        }
        C3489fe c3489fe = (C3489fe) obj;
        return this.f37159a == c3489fe.f37159a && Intrinsics.areEqual(this.f37160b, c3489fe.f37160b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f37159a) * 31) + this.f37160b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SdkError(errorCode=" + this.f37159a + ", errorMessage=" + this.f37160b + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3489fe(@NotNull IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        int errorCode = error.getErrorCode();
        String errorMessage = error.getErrorMessage();
        Intrinsics.checkNotNullExpressionValue(errorMessage, "error.errorMessage");
        this(errorCode, errorMessage);
    }

    @NotNull
    public final C3489fe a(int i10, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new C3489fe(i10, errorMessage);
    }

    public static /* synthetic */ C3489fe a(C3489fe c3489fe, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = c3489fe.f37159a;
        }
        if ((i11 & 2) != 0) {
            str = c3489fe.f37160b;
        }
        return c3489fe.a(i10, str);
    }
}

package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3616n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Throwable f38480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f38481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38482c;

    public C3616n4(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.f38480a = throwable;
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "throwable.stackTrace");
        sb2.append(throwable.toString());
        sb2.append(System.lineSeparator());
        boolean z10 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb2.append(stackTraceElement.toString());
            sb2.append(";" + System.lineSeparator());
            String string = stackTraceElement.toString();
            Intrinsics.checkNotNullExpressionValue(string, "elem.toString()");
            String strE = C3633o4.d().e();
            Intrinsics.checkNotNullExpressionValue(strE, "getInstance().keyword");
            if (kotlin.text.j.contains$default((CharSequence) string, (CharSequence) strE, false, 2, (Object) null)) {
                z10 = true;
            }
        }
        Throwable cause = this.f38480a.getCause();
        if (cause != null) {
            sb2.append("--CAUSE");
            sb2.append(System.lineSeparator());
            sb2.append(cause.toString());
            sb2.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "cause.stackTrace");
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                sb2.append(stackTraceElement2.toString());
                sb2.append(";" + System.lineSeparator());
                String string2 = stackTraceElement2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "elem.toString()");
                String strE2 = C3633o4.d().e();
                Intrinsics.checkNotNullExpressionValue(strE2, "getInstance().keyword");
                if (kotlin.text.j.contains$default((CharSequence) string2, (CharSequence) strE2, false, 2, (Object) null)) {
                    z10 = true;
                }
            }
        }
        String string3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "builder.toString()");
        this.f38481b = string3;
        this.f38482c = z10;
    }

    @NotNull
    public final Throwable a() {
        return this.f38480a;
    }

    @NotNull
    public final String b() {
        return this.f38481b;
    }

    @NotNull
    public final Throwable c() {
        return this.f38480a;
    }

    public final boolean d() {
        return this.f38482c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3616n4) && Intrinsics.areEqual(this.f38480a, ((C3616n4) obj).f38480a);
    }

    public int hashCode() {
        return this.f38480a.hashCode();
    }

    @NotNull
    public String toString() {
        return "CrashReportWrapper(throwable=" + this.f38480a + ")";
    }

    @NotNull
    public final C3616n4 a(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return new C3616n4(throwable);
    }

    public static /* synthetic */ C3616n4 a(C3616n4 c3616n4, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = c3616n4.f38480a;
        }
        return c3616n4.a(th);
    }
}

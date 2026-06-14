package com.google.firebase.crashlytics;

import com.google.firebase.crashlytics.CustomKeysAndValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class KeyValueBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseCrashlytics f28714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CustomKeysAndValues.Builder f28715b;

    private KeyValueBuilder(FirebaseCrashlytics firebaseCrashlytics, CustomKeysAndValues.Builder builder) {
        this.f28714a = firebaseCrashlytics;
        this.f28715b = builder;
    }

    @NotNull
    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues customKeysAndValuesBuild = this.f28715b.build();
        Intrinsics.checkNotNullExpressionValue(customKeysAndValuesBuild, "builder.build()");
        return customKeysAndValuesBuild;
    }

    public final void key(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putBoolean(key, z10), "builder.putBoolean(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, z10);
            m mVar = m.f77947a;
        }
    }

    public final void key(@NotNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putDouble(key, d10), "builder.putDouble(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, d10);
            m mVar = m.f77947a;
        }
    }

    public final void key(@NotNull String key, float f10) {
        Intrinsics.checkNotNullParameter(key, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putFloat(key, f10), "builder.putFloat(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, f10);
            m mVar = m.f77947a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KeyValueBuilder(@NotNull FirebaseCrashlytics crashlytics) {
        this(crashlytics, new CustomKeysAndValues.Builder());
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
    }

    public final void key(@NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putInt(key, i10), "builder.putInt(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, i10);
            m mVar = m.f77947a;
        }
    }

    public KeyValueBuilder() {
        this(null, new CustomKeysAndValues.Builder());
    }

    public final void key(@NotNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putLong(key, j10), "builder.putLong(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, j10);
            m mVar = m.f77947a;
        }
    }

    public final void key(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        FirebaseCrashlytics firebaseCrashlytics = this.f28714a;
        if (firebaseCrashlytics == null) {
            Intrinsics.checkNotNullExpressionValue(this.f28715b.putString(key, value), "builder.putString(key, value)");
        } else {
            firebaseCrashlytics.setCustomKey(key, value);
            m mVar = m.f77947a;
        }
    }
}

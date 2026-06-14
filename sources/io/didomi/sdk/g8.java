package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import io.didomi.sdk.h8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g8 implements h8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65854b;

    public g8() {
        Log.d$default("IAB consent storage is not supported", null, 2, null);
        this.f65854b = 2;
    }

    @Override // io.didomi.sdk.h8
    @Nullable
    public String a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return null;
    }

    @Override // io.didomi.sdk.h8
    public void b(@NotNull SharedPreferences sharedPreferences) {
        h8.b.a(this, sharedPreferences);
    }

    @Override // io.didomi.sdk.h8
    public int getVersion() {
        return this.f65854b;
    }

    @Override // io.didomi.sdk.h8
    @SuppressLint({"UseKtx"})
    public void a(@NotNull n0 n0Var, @NotNull SharedPreferences sharedPreferences) {
        h8.b.a(this, n0Var, sharedPreferences);
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, boolean z10) {
        h8.b.a(this, sharedPreferences, z10);
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, @NotNull r0 parameters) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        h8.f65957a.a(parameters.a(), sharedPreferences, parameters.g());
    }
}

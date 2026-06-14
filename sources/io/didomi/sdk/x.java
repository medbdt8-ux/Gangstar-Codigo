package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import io.didomi.sdk.h8;
import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x implements h8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f68403b = 1;

    public x() {
        Log.w$default("The CCPA regulation is no longer valid. CPRA should be used instead.", null, 2, null);
    }

    @Override // io.didomi.sdk.h8
    @SuppressLint({"UseKtx"})
    public void a(@NotNull n0 n0Var, @NotNull SharedPreferences sharedPreferences) {
        h8.b.a(this, n0Var, sharedPreferences);
    }

    @Override // io.didomi.sdk.h8
    public void b(@NotNull SharedPreferences sharedPreferences) {
        h8.b.a(this, sharedPreferences);
    }

    @Override // io.didomi.sdk.h8
    public int getVersion() {
        return this.f68403b;
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, boolean z10) {
        h8.b.a(this, sharedPreferences, z10);
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, @NotNull r0 parameters) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        String str = "N";
        String str2 = f1.u(parameters.b()) ? "Y" : "N";
        String str3 = f1.t(parameters.b()) ? "Y" : "N";
        n.g.a aVarA = parameters.a().g().a();
        if (aVarA != null && aVarA.a()) {
            str = "Y";
        }
        String str4 = getVersion() + str2 + str3 + str;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("IABUSPrivacy_String", str4);
        editorEdit.apply();
        h8.f65957a.a(parameters.a(), sharedPreferences, parameters.g());
    }

    @Override // io.didomi.sdk.h8
    @Nullable
    public String a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return sharedPreferences.getString("IABUSPrivacy_String", null);
    }
}

package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3819z4 implements C4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f39976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences.Editor f39977b;

    public C3819z4(@NotNull Context context, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        this.f39976a = sharedPreferences;
        this.f39977b = sharedPreferences.edit();
    }

    @Override // com.ironsource.C4
    @Nullable
    public String a(@NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.f39976a.getString(key, str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.C4
    @NotNull
    public Map<String, ?> allData() {
        Map<String, ?> all = this.f39976a.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "sharedPreferences.all");
        return all;
    }

    @Override // com.ironsource.C4
    public void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f39977b.putString(key, value).apply();
    }

    @Override // com.ironsource.C4
    public void a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f39977b.remove(key).apply();
    }
}

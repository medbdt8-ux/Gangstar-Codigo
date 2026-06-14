package io.didomi.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f66052a;

    public i1(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f66052a = context;
    }

    @NotNull
    public final Context a() {
        return this.f66052a;
    }

    @NotNull
    public final SharedPreferences a(@NotNull pl userStorageRepository) {
        Intrinsics.checkNotNullParameter(userStorageRepository, "userStorageRepository");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f66052a);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        return new ce(userStorageRepository, defaultSharedPreferences);
    }
}

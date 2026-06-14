package io.didomi.sdk;

import android.os.Build;
import io.didomi.sdk.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z6 implements c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f68579a;

    public z6(boolean z10) {
        this.f68579a = z10;
    }

    @Override // io.didomi.sdk.c9
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super e0> cVar) {
        String str2;
        e0.a aVar = e0.f65594c;
        if (this.f68579a) {
            str2 = "JS engine doesn't support SDK version (" + Build.VERSION.SDK_INT + ").";
        } else {
            str2 = "JS engine should not be enabled.";
        }
        return aVar.a(str2);
    }

    @Override // io.didomi.sdk.c9
    public void close() {
    }
}

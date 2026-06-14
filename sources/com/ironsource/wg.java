package com.ironsource;

import com.ironsource.AbstractC3649p3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class wg<Smash extends AbstractC3649p3<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final xg<Smash> f39818a;

    public wg(@NotNull xg<Smash> smashPicker) {
        Intrinsics.checkNotNullParameter(smashPicker, "smashPicker");
        this.f39818a = smashPicker;
    }

    @NotNull
    public final List<Smash> a() {
        return this.f39818a.c();
    }

    public final boolean b() {
        return this.f39818a.c().isEmpty() && this.f39818a.a().isEmpty();
    }

    public final boolean c() {
        return this.f39818a.d() == 0;
    }
}

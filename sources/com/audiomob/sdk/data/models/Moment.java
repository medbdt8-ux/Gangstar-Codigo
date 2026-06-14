package com.audiomob.sdk.data.models;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Moment {

    @NotNull
    private final String amid;

    @Nullable
    private final String customEventName;

    public Moment(@NotNull String amid, @Nullable String str) {
        Intrinsics.checkNotNullParameter(amid, "amid");
        this.amid = amid;
        this.customEventName = str;
    }

    @NotNull
    public final String getAmid() {
        return this.amid;
    }

    @Nullable
    public final String getCustomEventName() {
        return this.customEventName;
    }

    public /* synthetic */ Moment(String str, String str2, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }
}

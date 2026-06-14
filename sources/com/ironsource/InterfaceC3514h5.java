package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3514h5<T> extends Lc {
    void b(@NotNull C3823z8 c3823z8);

    @NotNull
    String c();

    @NotNull
    Y5 d();

    @NotNull
    oc.l i();

    default boolean j() {
        return k().exists();
    }

    @NotNull
    C3823z8 k();

    @NotNull
    InterfaceC3822z7 l();

    default void m() {
        l().a(this);
        if (k().exists()) {
            IronSourceStorageUtils.deleteFile(k());
        }
        try {
            l().a(k(), d().value(), 5, 5);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            oc.l lVarI = i();
            Result.a aVar = Result.f77513a;
            lVarI.invoke(Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(e10))));
        }
    }
}

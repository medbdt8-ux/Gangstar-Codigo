package io.ktor.client.plugins;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f68978a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f68979b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68980c = true;

    public final boolean getExpectSuccess$ktor_client_core() {
        return this.f68980c;
    }

    @NotNull
    public final List<l> getResponseExceptionHandlers$ktor_client_core() {
        return this.f68979b;
    }

    @NotNull
    public final List<oc.p> getResponseValidators$ktor_client_core() {
        return this.f68978a;
    }

    public final void handleResponseException(@NotNull oc.q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68979b.add(new n0(block));
    }

    public final void handleResponseExceptionWithRequest(@NotNull oc.q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68979b.add(new n0(block));
    }

    public final void setExpectSuccess$ktor_client_core(boolean z10) {
        this.f68980c = z10;
    }

    public final void validateResponse(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68978a.add(block);
    }
}

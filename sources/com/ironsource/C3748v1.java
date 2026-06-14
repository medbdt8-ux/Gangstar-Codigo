package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3748v1 extends AbstractC3682r3 {
    public C3748v1() {
        this.H = "outcome";
        this.G = 4;
        this.I = IronSourceConstants.APP_EVENT_TYPE;
        e();
    }

    @Override // com.ironsource.AbstractC3682r3
    protected int c(@Nullable C3820z5 c3820z5) {
        return 1;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected void d() {
    }

    @Override // com.ironsource.AbstractC3682r3
    @NotNull
    protected String e(int i10) {
        return "";
    }

    @Override // com.ironsource.AbstractC3682r3
    protected void f(@Nullable C3820z5 c3820z5) {
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean h(@Nullable C3820z5 c3820z5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean j(@Nullable C3820z5 c3820z5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean d(@NotNull C3820z5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iC = event.c();
        return iC == A5.FIRST_INSTANCE.b() || iC == A5.INIT_COMPLETE.b() || iC == A5.SDK_INIT_FAILED.b() || iC == A5.SDK_INIT_SUCCESS.b();
    }
}

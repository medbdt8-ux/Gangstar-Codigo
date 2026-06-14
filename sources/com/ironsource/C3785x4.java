package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3785x4 implements P8, O8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3788x7 f39829a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3785x4() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.O8
    public void a(@NotNull Context context, @NotNull EnumC3768w4 source, @NotNull String key, @NotNull String value) {
        kotlin.m mVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C4 c4A = this.f39829a.a(context, source);
        if (c4A != null) {
            c4A.b(key, value);
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            IronLog.INTERNAL.error("Shared storage does not exist for source: " + source);
        }
    }

    public C3785x4(@NotNull InterfaceC3788x7 sharedSignalsStorageFactory) {
        Intrinsics.checkNotNullParameter(sharedSignalsStorageFactory, "sharedSignalsStorageFactory");
        this.f39829a = sharedSignalsStorageFactory;
    }

    @Override // com.ironsource.P8
    @Nullable
    public String a(@NotNull Context context, @NotNull EnumC3768w4 source, @NotNull String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        C4 c4A = this.f39829a.a(context, source);
        if (c4A != null) {
            return C4.a(c4A, key, null, 2, null);
        }
        IronLog.INTERNAL.error("Shared storage does not exist for source: " + source);
        return null;
    }

    public /* synthetic */ C3785x4(InterfaceC3788x7 interfaceC3788x7, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new A4() : interfaceC3788x7);
    }
}

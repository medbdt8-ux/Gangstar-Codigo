package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class B0 extends G5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f34429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3475f0 f34430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f34431c;

    public /* synthetic */ B0(C3612n0 c3612n0, C3475f0 c3475f0, String str, int i10, kotlin.jvm.internal.l lVar) {
        this(c3612n0, c3475f0, (i10 & 4) != 0 ? null : str);
    }

    @Override // com.ironsource.C0
    @NotNull
    public Map<String, Object> a(@Nullable A0 a02) {
        Map<String, Object> mapA = a(this.f34430b);
        mapA.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        mapA.put("sessionDepth", Integer.valueOf(this.f34429a.f()));
        String str = this.f34431c;
        if (str != null) {
            mapA.put(IronSourceConstants.EVENTS_MEDIATION_LOAD_STRATEGY, str);
        }
        return mapA;
    }

    public B0(@NotNull C3612n0 adTools, @NotNull C3475f0 adProperties, @Nullable String str) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        this.f34429a = adTools;
        this.f34430b = adProperties;
        this.f34431c = str;
    }
}

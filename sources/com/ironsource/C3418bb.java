package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3418bb implements ImpressionDataListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final LevelPlayImpressionDataListener f36792a;

    public C3418bb(@NotNull LevelPlayImpressionDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f36792a = listener;
    }

    @NotNull
    public final LevelPlayImpressionDataListener a() {
        return this.f36792a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3418bb) {
            return Intrinsics.areEqual(this.f36792a, ((C3418bb) obj).f36792a);
        }
        return false;
    }

    public int hashCode() {
        return this.f36792a.hashCode();
    }

    @Override // com.ironsource.mediationsdk.impressionData.ImpressionDataListener
    public void onImpressionSuccess(@NotNull W8 impressionData) {
        Intrinsics.checkNotNullParameter(impressionData, "impressionData");
        this.f36792a.onImpressionSuccess(new LevelPlayImpressionData(impressionData.d()));
    }
}

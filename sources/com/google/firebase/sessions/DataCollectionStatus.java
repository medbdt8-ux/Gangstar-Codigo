package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DataCollectionStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataCollectionState f30204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataCollectionState f30205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f30206c;

    public DataCollectionStatus() {
        this(null, null, 0.0d, 7, null);
    }

    public static /* synthetic */ DataCollectionStatus copy$default(DataCollectionStatus dataCollectionStatus, DataCollectionState dataCollectionState, DataCollectionState dataCollectionState2, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dataCollectionState = dataCollectionStatus.f30204a;
        }
        if ((i10 & 2) != 0) {
            dataCollectionState2 = dataCollectionStatus.f30205b;
        }
        if ((i10 & 4) != 0) {
            d10 = dataCollectionStatus.f30206c;
        }
        return dataCollectionStatus.copy(dataCollectionState, dataCollectionState2, d10);
    }

    @NotNull
    public final DataCollectionState component1() {
        return this.f30204a;
    }

    @NotNull
    public final DataCollectionState component2() {
        return this.f30205b;
    }

    public final double component3() {
        return this.f30206c;
    }

    @NotNull
    public final DataCollectionStatus copy(@NotNull DataCollectionState performance, @NotNull DataCollectionState crashlytics, double d10) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        return new DataCollectionStatus(performance, crashlytics, d10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataCollectionStatus)) {
            return false;
        }
        DataCollectionStatus dataCollectionStatus = (DataCollectionStatus) obj;
        return this.f30204a == dataCollectionStatus.f30204a && this.f30205b == dataCollectionStatus.f30205b && Double.compare(this.f30206c, dataCollectionStatus.f30206c) == 0;
    }

    @NotNull
    public final DataCollectionState getCrashlytics() {
        return this.f30205b;
    }

    @NotNull
    public final DataCollectionState getPerformance() {
        return this.f30204a;
    }

    public final double getSessionSamplingRate() {
        return this.f30206c;
    }

    public int hashCode() {
        return (((this.f30204a.hashCode() * 31) + this.f30205b.hashCode()) * 31) + Double.hashCode(this.f30206c);
    }

    @NotNull
    public String toString() {
        return "DataCollectionStatus(performance=" + this.f30204a + ", crashlytics=" + this.f30205b + ", sessionSamplingRate=" + this.f30206c + ')';
    }

    public DataCollectionStatus(@NotNull DataCollectionState performance, @NotNull DataCollectionState crashlytics, double d10) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f30204a = performance;
        this.f30205b = crashlytics;
        this.f30206c = d10;
    }

    public /* synthetic */ DataCollectionStatus(DataCollectionState dataCollectionState, DataCollectionState dataCollectionState2, double d10, int i10, l lVar) {
        this((i10 & 1) != 0 ? DataCollectionState.COLLECTION_SDK_NOT_INSTALLED : dataCollectionState, (i10 & 2) != 0 ? DataCollectionState.COLLECTION_SDK_NOT_INSTALLED : dataCollectionState2, (i10 & 4) != 0 ? 1.0d : d10);
    }
}

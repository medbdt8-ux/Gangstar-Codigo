package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ProcessDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f30227d;

    public ProcessDetails(@NotNull String processName, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f30224a = processName;
        this.f30225b = i10;
        this.f30226c = i11;
        this.f30227d = z10;
    }

    public static /* synthetic */ ProcessDetails copy$default(ProcessDetails processDetails, String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = processDetails.f30224a;
        }
        if ((i12 & 2) != 0) {
            i10 = processDetails.f30225b;
        }
        if ((i12 & 4) != 0) {
            i11 = processDetails.f30226c;
        }
        if ((i12 & 8) != 0) {
            z10 = processDetails.f30227d;
        }
        return processDetails.copy(str, i10, i11, z10);
    }

    @NotNull
    public final String component1() {
        return this.f30224a;
    }

    public final int component2() {
        return this.f30225b;
    }

    public final int component3() {
        return this.f30226c;
    }

    public final boolean component4() {
        return this.f30227d;
    }

    @NotNull
    public final ProcessDetails copy(@NotNull String processName, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        return new ProcessDetails(processName, i10, i11, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessDetails)) {
            return false;
        }
        ProcessDetails processDetails = (ProcessDetails) obj;
        return Intrinsics.areEqual(this.f30224a, processDetails.f30224a) && this.f30225b == processDetails.f30225b && this.f30226c == processDetails.f30226c && this.f30227d == processDetails.f30227d;
    }

    public final int getImportance() {
        return this.f30226c;
    }

    public final int getPid() {
        return this.f30225b;
    }

    @NotNull
    public final String getProcessName() {
        return this.f30224a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.f30224a.hashCode() * 31) + Integer.hashCode(this.f30225b)) * 31) + Integer.hashCode(this.f30226c)) * 31;
        boolean z10 = this.f30227d;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final boolean isDefaultProcess() {
        return this.f30227d;
    }

    @NotNull
    public String toString() {
        return "ProcessDetails(processName=" + this.f30224a + ", pid=" + this.f30225b + ", importance=" + this.f30226c + ", isDefaultProcess=" + this.f30227d + ')';
    }
}

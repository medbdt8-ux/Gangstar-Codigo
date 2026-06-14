package com.hyprmx.android.sdk.utility;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32277b;

    public s0(boolean z10, String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.f32276a = permission;
        this.f32277b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Intrinsics.areEqual(this.f32276a, s0Var.f32276a) && this.f32277b == s0Var.f32277b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f32276a.hashCode() * 31;
        boolean z10 = this.f32277b;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final String toString() {
        return "PermissionResult(permission=" + this.f32276a + ", granted=" + this.f32277b + ')';
    }
}

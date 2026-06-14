package com.google.firebase.crashlytics.internal.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseInstallationId {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28885b;

    public FirebaseInstallationId(@Nullable String str, @Nullable String str2) {
        this.f28884a = str;
        this.f28885b = str2;
    }

    public static /* synthetic */ FirebaseInstallationId copy$default(FirebaseInstallationId firebaseInstallationId, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = firebaseInstallationId.f28884a;
        }
        if ((i10 & 2) != 0) {
            str2 = firebaseInstallationId.f28885b;
        }
        return firebaseInstallationId.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.f28884a;
    }

    @Nullable
    public final String component2() {
        return this.f28885b;
    }

    @NotNull
    public final FirebaseInstallationId copy(@Nullable String str, @Nullable String str2) {
        return new FirebaseInstallationId(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirebaseInstallationId)) {
            return false;
        }
        FirebaseInstallationId firebaseInstallationId = (FirebaseInstallationId) obj;
        return Intrinsics.areEqual(this.f28884a, firebaseInstallationId.f28884a) && Intrinsics.areEqual(this.f28885b, firebaseInstallationId.f28885b);
    }

    @Nullable
    public final String getAuthToken() {
        return this.f28885b;
    }

    @Nullable
    public final String getFid() {
        return this.f28884a;
    }

    public int hashCode() {
        String str = this.f28884a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28885b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FirebaseInstallationId(fid=" + this.f28884a + ", authToken=" + this.f28885b + ')';
    }
}

package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseSessionsData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30215a;

    public FirebaseSessionsData(@Nullable String str) {
        this.f30215a = str;
    }

    public static /* synthetic */ FirebaseSessionsData copy$default(FirebaseSessionsData firebaseSessionsData, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = firebaseSessionsData.f30215a;
        }
        return firebaseSessionsData.copy(str);
    }

    @Nullable
    public final String component1() {
        return this.f30215a;
    }

    @NotNull
    public final FirebaseSessionsData copy(@Nullable String str) {
        return new FirebaseSessionsData(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FirebaseSessionsData) && Intrinsics.areEqual(this.f30215a, ((FirebaseSessionsData) obj).f30215a);
    }

    @Nullable
    public final String getSessionId() {
        return this.f30215a;
    }

    public int hashCode() {
        String str = this.f30215a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "FirebaseSessionsData(sessionId=" + this.f30215a + ')';
    }
}

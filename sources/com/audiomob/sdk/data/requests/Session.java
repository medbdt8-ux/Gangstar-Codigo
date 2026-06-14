package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Session {

    @SerializedName("frequency_cap")
    @NotNull
    private final FrequencyCount frequencyCap;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private String f10346id;

    public Session(@NotNull String id2, @NotNull FrequencyCount frequencyCap) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        this.f10346id = id2;
        this.frequencyCap = frequencyCap;
    }

    public static /* synthetic */ Session copy$default(Session session, String str, FrequencyCount frequencyCount, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = session.f10346id;
        }
        if ((i10 & 2) != 0) {
            frequencyCount = session.frequencyCap;
        }
        return session.copy(str, frequencyCount);
    }

    @NotNull
    public final String component1() {
        return this.f10346id;
    }

    @NotNull
    public final FrequencyCount component2() {
        return this.frequencyCap;
    }

    @NotNull
    public final Session copy(@NotNull String id2, @NotNull FrequencyCount frequencyCap) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        return new Session(id2, frequencyCap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Session)) {
            return false;
        }
        Session session = (Session) obj;
        return Intrinsics.areEqual(this.f10346id, session.f10346id) && Intrinsics.areEqual(this.frequencyCap, session.frequencyCap);
    }

    @NotNull
    public final FrequencyCount getFrequencyCap() {
        return this.frequencyCap;
    }

    @NotNull
    public final String getId() {
        return this.f10346id;
    }

    public int hashCode() {
        return (this.f10346id.hashCode() * 31) + this.frequencyCap.hashCode();
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f10346id = str;
    }

    @NotNull
    public String toString() {
        return "Session(id=" + this.f10346id + ", frequencyCap=" + this.frequencyCap + ')';
    }
}

package com.moloco.sdk.acm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class EventTag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47691b;

    public EventTag(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f47690a = key;
        this.f47691b = value;
    }

    public static /* synthetic */ EventTag copy$default(EventTag eventTag, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eventTag.f47690a;
        }
        if ((i10 & 2) != 0) {
            str2 = eventTag.f47691b;
        }
        return eventTag.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f47690a;
    }

    @NotNull
    public final String component2() {
        return this.f47691b;
    }

    @NotNull
    public final EventTag copy(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new EventTag(key, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventTag)) {
            return false;
        }
        EventTag eventTag = (EventTag) obj;
        return Intrinsics.areEqual(this.f47690a, eventTag.f47690a) && Intrinsics.areEqual(this.f47691b, eventTag.f47691b);
    }

    @NotNull
    public final String getKey() {
        return this.f47690a;
    }

    @NotNull
    public final String getValue() {
        return this.f47691b;
    }

    public int hashCode() {
        return (this.f47690a.hashCode() * 31) + this.f47691b.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventTag(key=" + this.f47690a + ", value=" + this.f47691b + ')';
    }
}

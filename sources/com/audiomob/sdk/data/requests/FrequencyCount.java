package com.audiomob.sdk.data.requests;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FrequencyCount {
    private final int counter;

    public FrequencyCount(int i10) {
        this.counter = i10;
    }

    public static /* synthetic */ FrequencyCount copy$default(FrequencyCount frequencyCount, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = frequencyCount.counter;
        }
        return frequencyCount.copy(i10);
    }

    public final int component1() {
        return this.counter;
    }

    @NotNull
    public final FrequencyCount copy(int i10) {
        return new FrequencyCount(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FrequencyCount) && this.counter == ((FrequencyCount) obj).counter;
    }

    public final int getCounter() {
        return this.counter;
    }

    public int hashCode() {
        return Integer.hashCode(this.counter);
    }

    @NotNull
    public String toString() {
        return "FrequencyCount(counter=" + this.counter + ')';
    }
}

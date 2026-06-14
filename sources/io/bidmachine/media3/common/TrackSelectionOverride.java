package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class TrackSelectionOverride {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57692c = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57693d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackGroup f57694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList f57695b;

    public TrackSelectionOverride(TrackGroup trackGroup, int i10) {
        this(trackGroup, ImmutableList.of(Integer.valueOf(i10)));
    }

    public static TrackSelectionOverride fromBundle(Bundle bundle) {
        return new TrackSelectionOverride(TrackGroup.fromBundle((Bundle) Assertions.checkNotNull(bundle.getBundle(f57692c))), Ints.asList((int[]) Assertions.checkNotNull(bundle.getIntArray(f57693d))));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionOverride.class != obj.getClass()) {
            return false;
        }
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) obj;
        return this.f57694a.equals(trackSelectionOverride.f57694a) && this.f57695b.equals(trackSelectionOverride.f57695b);
    }

    public int getType() {
        return this.f57694a.f57689c;
    }

    public int hashCode() {
        return this.f57694a.hashCode() + (this.f57695b.hashCode() * 31);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f57692c, this.f57694a.toBundle());
        bundle.putIntArray(f57693d, Ints.toArray(this.f57695b));
        return bundle;
    }

    public TrackSelectionOverride(TrackGroup trackGroup, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= trackGroup.f57687a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f57694a = trackGroup;
        this.f57695b = ImmutableList.copyOf((Collection) list);
    }
}

package io.bidmachine.media3.exoplayer.source;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes9.dex */
public final class TrackGroupArray {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TrackGroupArray f60508d = new TrackGroupArray(new TrackGroup[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f60509e = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImmutableList f60511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60512c;

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f60511b = ImmutableList.copyOf(trackGroupArr);
        this.f60510a = trackGroupArr.length;
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer b(TrackGroup trackGroup) {
        return Integer.valueOf(trackGroup.f57689c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c() {
        int i10 = 0;
        while (i10 < this.f60511b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f60511b.size(); i12++) {
                if (((TrackGroup) this.f60511b.get(i10)).equals(this.f60511b.get(i12))) {
                    Log.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public static TrackGroupArray fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f60509e);
        return parcelableArrayList == null ? new TrackGroupArray(new TrackGroup[0]) : new TrackGroupArray((TrackGroup[]) BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.source.h1
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return TrackGroup.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList).toArray(new TrackGroup[0]));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroupArray.class != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f60510a == trackGroupArray.f60510a && this.f60511b.equals(trackGroupArray.f60511b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TrackGroup get(int i10) {
        return (TrackGroup) this.f60511b.get(i10);
    }

    public ImmutableList<Integer> getTrackTypes() {
        return ImmutableList.copyOf((Collection) Lists.transform(this.f60511b, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.source.j1
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return TrackGroupArray.b((TrackGroup) obj);
            }
        }));
    }

    public int hashCode() {
        if (this.f60512c == 0) {
            this.f60512c = this.f60511b.hashCode();
        }
        return this.f60512c;
    }

    public int indexOf(TrackGroup trackGroup) {
        int iIndexOf = this.f60511b.indexOf(trackGroup);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.f60510a == 0;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f60509e, BundleCollectionUtil.toBundleArrayList(this.f60511b, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.source.i1
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ((TrackGroup) obj).toBundle();
            }
        }));
        return bundle;
    }

    public String toString() {
        return this.f60511b.toString();
    }
}

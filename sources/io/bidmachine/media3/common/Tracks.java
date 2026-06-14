package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class Tracks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Tracks f57773b = new Tracks(ImmutableList.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57774c = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f57775a;

    public static final class Group {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f57776f = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f57777g = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f57778h = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f57779i = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TrackGroup f57781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f57782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f57783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f57784e;

        public Group(TrackGroup trackGroup, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = trackGroup.f57687a;
            this.f57780a = i10;
            boolean z11 = false;
            Assertions.checkArgument(i10 == iArr.length && i10 == zArr.length);
            this.f57781b = trackGroup;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f57782c = z11;
            this.f57783d = (int[]) iArr.clone();
            this.f57784e = (boolean[]) zArr.clone();
        }

        public static Group fromBundle(Bundle bundle) {
            TrackGroup trackGroupFromBundle = TrackGroup.fromBundle((Bundle) Assertions.checkNotNull(bundle.getBundle(f57776f)));
            return new Group(trackGroupFromBundle, bundle.getBoolean(f57779i, false), (int[]) MoreObjects.firstNonNull(bundle.getIntArray(f57777g), new int[trackGroupFromBundle.f57687a]), (boolean[]) MoreObjects.firstNonNull(bundle.getBooleanArray(f57778h), new boolean[trackGroupFromBundle.f57687a]));
        }

        public Group copyWithId(String str) {
            return new Group(this.f57781b.copyWithId(str), this.f57782c, this.f57783d, this.f57784e);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Group.class != obj.getClass()) {
                return false;
            }
            Group group = (Group) obj;
            return this.f57782c == group.f57782c && this.f57781b.equals(group.f57781b) && Arrays.equals(this.f57783d, group.f57783d) && Arrays.equals(this.f57784e, group.f57784e);
        }

        public TrackGroup getMediaTrackGroup() {
            return this.f57781b;
        }

        public Format getTrackFormat(int i10) {
            return this.f57781b.getFormat(i10);
        }

        public int getTrackSupport(int i10) {
            return this.f57783d[i10];
        }

        public int getType() {
            return this.f57781b.f57689c;
        }

        public int hashCode() {
            return (((((this.f57781b.hashCode() * 31) + (this.f57782c ? 1 : 0)) * 31) + Arrays.hashCode(this.f57783d)) * 31) + Arrays.hashCode(this.f57784e);
        }

        public boolean isAdaptiveSupported() {
            return this.f57782c;
        }

        public boolean isSelected() {
            return Booleans.contains(this.f57784e, true);
        }

        public boolean isSupported() {
            return isSupported(false);
        }

        public boolean isTrackSelected(int i10) {
            return this.f57784e[i10];
        }

        public boolean isTrackSupported(int i10) {
            return isTrackSupported(i10, false);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f57776f, this.f57781b.toBundle());
            bundle.putIntArray(f57777g, this.f57783d);
            bundle.putBooleanArray(f57778h, this.f57784e);
            bundle.putBoolean(f57779i, this.f57782c);
            return bundle;
        }

        public boolean isSupported(boolean z10) {
            for (int i10 = 0; i10 < this.f57783d.length; i10++) {
                if (isTrackSupported(i10, z10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isTrackSupported(int i10, boolean z10) {
            int i11 = this.f57783d[i10];
            return i11 == 4 || (z10 && i11 == 3);
        }
    }

    public Tracks(List<Group> list) {
        this.f57775a = ImmutableList.copyOf((Collection) list);
    }

    public static Tracks fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57774c);
        return new Tracks(parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.c0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Tracks.Group.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean containsType(int i10) {
        for (int i11 = 0; i11 < this.f57775a.size(); i11++) {
            if (((Group) this.f57775a.get(i11)).getType() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Tracks.class != obj.getClass()) {
            return false;
        }
        return this.f57775a.equals(((Tracks) obj).f57775a);
    }

    public ImmutableList<Group> getGroups() {
        return this.f57775a;
    }

    public int hashCode() {
        return this.f57775a.hashCode();
    }

    public boolean isEmpty() {
        return this.f57775a.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isTypeSelected(int i10) {
        for (int i11 = 0; i11 < this.f57775a.size(); i11++) {
            Group group = (Group) this.f57775a.get(i11);
            if (group.isSelected() && group.getType() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean isTypeSupported(int i10) {
        return isTypeSupported(i10, false);
    }

    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i10) {
        return isTypeSupportedOrEmpty(i10, false);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f57774c, BundleCollectionUtil.toBundleArrayList(this.f57775a, new com.google.common.base.d() { // from class: io.bidmachine.media3.common.b0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ((Tracks.Group) obj).toBundle();
            }
        }));
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isTypeSupported(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f57775a.size(); i11++) {
            if (((Group) this.f57775a.get(i11)).getType() == i10 && ((Group) this.f57775a.get(i11)).isSupported(z10)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i10, boolean z10) {
        return !containsType(i10) || isTypeSupported(i10, z10);
    }
}

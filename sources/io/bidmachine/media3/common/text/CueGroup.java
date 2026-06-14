package io.bidmachine.media3.common.text;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class CueGroup {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CueGroup f57952c = new CueGroup(ImmutableList.of(), 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57953d = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57954e = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f57955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57956b;

    public CueGroup(List<Cue> list, long j10) {
        this.f57955a = ImmutableList.copyOf((Collection) list);
        this.f57956b = j10;
    }

    private static ImmutableList a(List list) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((Cue) list.get(i10)).f57921d == null) {
                aVarBuilder.add(list.get(i10));
            }
        }
        return aVarBuilder.build();
    }

    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57953d);
        return new CueGroup(parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new a(), parcelableArrayList), bundle.getLong(f57954e));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f57953d, BundleCollectionUtil.toBundleArrayList(a(this.f57955a), new com.google.common.base.d() { // from class: io.bidmachine.media3.common.text.b
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ((Cue) obj).toBinderBasedBundle();
            }
        }));
        bundle.putLong(f57954e, this.f57956b);
        return bundle;
    }
}

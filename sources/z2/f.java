package z2;

import android.os.Bundle;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f83496c = new f(ImmutableList.of(), 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a f83497e = new g.a() { // from class: z2.e
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return f.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f83498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f83499b;

    public f(List<b> list, long j10) {
        this.f83498a = ImmutableList.copyOf((Collection) list);
        this.f83499b = j10;
    }

    private static ImmutableList b(List list) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((b) list.get(i10)).f83465e == null) {
                aVarBuilder.add(list.get(i10));
            }
        }
        return aVarBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d(0));
        return new f(parcelableArrayList == null ? ImmutableList.of() : BundleableUtil.fromBundleList(b.f83461t, parcelableArrayList), bundle.getLong(d(1)));
    }

    private static String d(int i10) {
        return Integer.toString(i10, 36);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(d(0), BundleableUtil.toBundleArrayList(b(this.f83498a)));
        bundle.putLong(d(1), this.f83499b);
        return bundle;
    }
}

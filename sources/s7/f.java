package s7;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f82476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f82478e;

    public f(@Nullable String str, long j10, List<a> list) {
        this(str, j10, list, Collections.emptyList(), null);
    }

    public int getAdaptationSetIndex(int i10) {
        int size = this.f82476c.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((a) this.f82476c.get(i11)).f82444b == i10) {
                return i11;
            }
        }
        return -1;
    }

    public f(@Nullable String str, long j10, List<a> list, List<e> list2) {
        this(str, j10, list, list2, null);
    }

    public f(@Nullable String str, long j10, List<a> list, List<e> list2, @Nullable d dVar) {
        this.f82474a = str;
        this.f82475b = j10;
        this.f82476c = Collections.unmodifiableList(list);
        this.f82477d = Collections.unmodifiableList(list2);
        this.f82478e = dVar;
    }
}

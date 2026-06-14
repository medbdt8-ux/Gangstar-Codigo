package v7;

import io.bidmachine.media3.exoplayer.offline.u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f82866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82867c;

    protected d(String str, List list, boolean z10) {
        this.f82865a = str;
        this.f82866b = Collections.unmodifiableList(list);
        this.f82867c = z10;
    }

    @Override // io.bidmachine.media3.exoplayer.offline.u
    public abstract /* synthetic */ Object copy(List list);
}

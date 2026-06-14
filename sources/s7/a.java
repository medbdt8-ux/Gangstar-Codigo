package s7;

import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f82445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f82447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f82448f;

    public a(long j10, int i10, List<Representation> list, List<d> list2, List<d> list3, List<d> list4) {
        this.f82443a = j10;
        this.f82444b = i10;
        this.f82445c = Collections.unmodifiableList(list);
        this.f82446d = Collections.unmodifiableList(list2);
        this.f82447e = Collections.unmodifiableList(list3);
        this.f82448f = Collections.unmodifiableList(list4);
    }
}

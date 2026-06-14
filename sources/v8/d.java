package v8;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.Cue;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f82868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f82870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82871d;

    public d(List<Cue> list, long j10, long j11) {
        this.f82868a = ImmutableList.copyOf((Collection) list);
        this.f82869b = j10;
        this.f82870c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f82871d = j12;
    }
}

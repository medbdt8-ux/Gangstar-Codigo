package s7;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.offline.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f82455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f82456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f82459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f82460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f82461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f82462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f82463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f82464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f82465m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, @Nullable g gVar, @Nullable j jVar, @Nullable i iVar, @Nullable Uri uri, List<f> list) {
        this.f82453a = j10;
        this.f82454b = j11;
        this.f82455c = j12;
        this.f82456d = z10;
        this.f82457e = j13;
        this.f82458f = j14;
        this.f82459g = j15;
        this.f82460h = j16;
        this.f82464l = gVar;
        this.f82461i = jVar;
        this.f82463k = uri;
        this.f82462j = iVar;
        this.f82465m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList a(List list, LinkedList linkedList) {
        StreamKey streamKey = (StreamKey) linkedList.poll();
        int i10 = streamKey.f57632a;
        ArrayList arrayList = new ArrayList();
        do {
            int i11 = streamKey.f57633b;
            a aVar = (a) list.get(i11);
            List list2 = aVar.f82445c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((Representation) list2.get(streamKey.f57634c));
                streamKey = (StreamKey) linkedList.poll();
                if (streamKey.f57632a != i10) {
                    break;
                }
            } while (streamKey.f57633b == i11);
            arrayList.add(new a(aVar.f82443a, aVar.f82444b, arrayList2, aVar.f82446d, aVar.f82447e, aVar.f82448f));
        } while (streamKey.f57632a == i10);
        linkedList.addFirst(streamKey);
        return arrayList;
    }

    @Override // io.bidmachine.media3.exoplayer.offline.u
    public /* bridge */ /* synthetic */ Object copy(List list) {
        return copy((List<StreamKey>) list);
    }

    public final f getPeriod(int i10) {
        return (f) this.f82465m.get(i10);
    }

    public final int getPeriodCount() {
        return this.f82465m.size();
    }

    public final long getPeriodDurationMs(int i10) {
        long j10;
        long j11;
        if (i10 == this.f82465m.size() - 1) {
            j10 = this.f82454b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = ((f) this.f82465m.get(i10)).f82475b;
        } else {
            j10 = ((f) this.f82465m.get(i10 + 1)).f82475b;
            j11 = ((f) this.f82465m.get(i10)).f82475b;
        }
        return j10 - j11;
    }

    public final long getPeriodDurationUs(int i10) {
        return Util.msToUs(getPeriodDurationMs(i10));
    }

    @Override // io.bidmachine.media3.exoplayer.offline.u
    public final c copy(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= getPeriodCount()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f57632a != i10) {
                long periodDurationMs = getPeriodDurationMs(i10);
                if (periodDurationMs != -9223372036854775807L) {
                    j10 += periodDurationMs;
                }
            } else {
                f period = getPeriod(i10);
                arrayList.add(new f(period.f82474a, period.f82475b - j10, a(period.f82476c, linkedList), period.f82477d));
            }
            i10++;
        }
        long j11 = this.f82454b;
        return new c(this.f82453a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f82455c, this.f82456d, this.f82457e, this.f82458f, this.f82459g, this.f82460h, this.f82464l, this.f82461i, this.f82462j, this.f82463k, arrayList);
    }
}

package n7;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f80010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f80011b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f80012c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityQueue f80013d = new PriorityQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80014e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f80015f;

    private static final class a implements Comparable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f80017b = -9223372036854775807L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f80016a = new ArrayList();

        public void init(long j10, v vVar) {
            Assertions.checkArgument(j10 != -9223372036854775807L);
            Assertions.checkState(this.f80016a.isEmpty());
            this.f80017b = j10;
            this.f80016a.add(vVar);
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Long.compare(this.f80017b, aVar.f80017b);
        }
    }

    public interface b {
        void consume(long j10, v vVar);
    }

    public e(b bVar) {
        this.f80010a = bVar;
    }

    private v a(v vVar) {
        v vVar2 = this.f80011b.isEmpty() ? new v() : (v) this.f80011b.pop();
        vVar2.reset(vVar.bytesLeft());
        System.arraycopy(vVar.getData(), vVar.getPosition(), vVar2.getData(), 0, vVar2.bytesLeft());
        return vVar2;
    }

    private void b(int i10) {
        while (this.f80013d.size() > i10) {
            a aVar = (a) Util.castNonNull((a) this.f80013d.poll());
            for (int i11 = 0; i11 < aVar.f80016a.size(); i11++) {
                this.f80010a.consume(aVar.f80017b, (v) aVar.f80016a.get(i11));
                this.f80011b.push((v) aVar.f80016a.get(i11));
            }
            aVar.f80016a.clear();
            a aVar2 = this.f80015f;
            if (aVar2 != null && aVar2.f80017b == aVar.f80017b) {
                this.f80015f = null;
            }
            this.f80012c.push(aVar);
        }
    }

    public void add(long j10, v vVar) {
        int i10 = this.f80014e;
        if (i10 == 0 || (i10 != -1 && this.f80013d.size() >= this.f80014e && j10 < ((a) Util.castNonNull((a) this.f80013d.peek())).f80017b)) {
            this.f80010a.consume(j10, vVar);
            return;
        }
        v vVarA = a(vVar);
        a aVar = this.f80015f;
        if (aVar != null && j10 == aVar.f80017b) {
            aVar.f80016a.add(vVarA);
            return;
        }
        a aVar2 = this.f80012c.isEmpty() ? new a() : (a) this.f80012c.pop();
        aVar2.init(j10, vVarA);
        this.f80013d.add(aVar2);
        this.f80015f = aVar2;
        int i11 = this.f80014e;
        if (i11 != -1) {
            b(i11);
        }
    }

    public void clear() {
        this.f80013d.clear();
    }

    public void flush() {
        b(0);
    }

    public int getMaxSize() {
        return this.f80014e;
    }

    public void setMaxSize(int i10) {
        Assertions.checkState(i10 >= 0);
        this.f80014e = i10;
        b(i10);
    }
}

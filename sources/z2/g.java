package z2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f83500a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f83501b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque f83502c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f83504e;

    class a extends n {
        a() {
        }

        @Override // k2.f
        public void release() {
            g.this.b(this);
        }
    }

    private static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f83506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList f83507b;

        public b(long j10, ImmutableList<z2.b> immutableList) {
            this.f83506a = j10;
            this.f83507b = immutableList;
        }

        @Override // z2.i
        public List<z2.b> getCues(long j10) {
            return j10 >= this.f83506a ? this.f83507b : ImmutableList.of();
        }

        @Override // z2.i
        public long getEventTime(int i10) {
            Assertions.checkArgument(i10 == 0);
            return this.f83506a;
        }

        @Override // z2.i
        public int getEventTimeCount() {
            return 1;
        }

        @Override // z2.i
        public int getNextEventTimeIndex(long j10) {
            return this.f83506a > j10 ? 0 : -1;
        }
    }

    public g() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f83502c.addFirst(new a());
        }
        this.f83503d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(n nVar) {
        Assertions.checkState(this.f83502c.size() < 2);
        Assertions.checkArgument(!this.f83502c.contains(nVar));
        nVar.clear();
        this.f83502c.addFirst(nVar);
    }

    @Override // z2.j, k2.d
    public void flush() {
        Assertions.checkState(!this.f83504e);
        this.f83501b.clear();
        this.f83503d = 0;
    }

    @Override // z2.j, k2.d
    public String getName() {
        return "ExoplayerCuesDecoder";
    }

    @Override // z2.j, k2.d
    public void release() {
        this.f83504e = true;
    }

    @Override // z2.j, k2.d
    @Nullable
    public m dequeueInputBuffer() throws SubtitleDecoderException {
        Assertions.checkState(!this.f83504e);
        if (this.f83503d != 0) {
            return null;
        }
        this.f83503d = 1;
        return this.f83501b;
    }

    @Override // z2.j, k2.d
    @Nullable
    public n dequeueOutputBuffer() throws SubtitleDecoderException {
        Assertions.checkState(!this.f83504e);
        if (this.f83503d != 2 || this.f83502c.isEmpty()) {
            return null;
        }
        n nVar = (n) this.f83502c.removeFirst();
        if (this.f83501b.isEndOfStream()) {
            nVar.addFlag(4);
        } else {
            m mVar = this.f83501b;
            nVar.setContent(this.f83501b.f21780f, new b(mVar.f21780f, this.f83500a.decode(((ByteBuffer) Assertions.checkNotNull(mVar.f21778c)).array())), 0L);
        }
        this.f83501b.clear();
        this.f83503d = 0;
        return nVar;
    }

    @Override // z2.j, k2.d
    public void queueInputBuffer(m mVar) throws SubtitleDecoderException {
        Assertions.checkState(!this.f83504e);
        Assertions.checkState(this.f83503d == 1);
        Assertions.checkArgument(this.f83501b == mVar);
        this.f83503d = 2;
    }

    @Override // z2.j
    public void setPositionUs(long j10) {
    }
}

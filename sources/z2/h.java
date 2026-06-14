package z2;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends k2.h implements j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f83508n;

    class a extends n {
        a() {
        }

        @Override // k2.f
        public void release() {
            h.this.k(this);
        }
    }

    protected h(String str) {
        super(new m[2], new n[2]);
        this.f83508n = str;
        n(1024);
    }

    @Override // k2.h, k2.d
    public final String getName() {
        return this.f83508n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k2.h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final m c() {
        return new m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k2.h
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final n d() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k2.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException e(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k2.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException f(m mVar, n nVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(mVar.f21778c);
            nVar.setContent(mVar.f21780f, t(byteBuffer.array(), byteBuffer.limit(), z10), mVar.f83522j);
            nVar.clearFlag(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    protected abstract i t(byte[] bArr, int i10, boolean z10);

    @Override // z2.j
    public void setPositionUs(long j10) {
    }
}

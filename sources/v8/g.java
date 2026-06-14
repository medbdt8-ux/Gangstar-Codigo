package v8;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g extends q7.f implements i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f82875o;

    class a extends l {
        a() {
        }

        @Override // q7.e
        public void release() {
            g.this.l(this);
        }
    }

    protected g(String str) {
        super(new k[2], new l[2]);
        this.f82875o = str;
        o(1024);
    }

    @Override // q7.f, q7.d
    public final String getName() {
        return this.f82875o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final k c() {
        return new k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final l d() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException e(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException f(k kVar, l lVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(kVar.f58454e);
            lVar.setContent(kVar.f58456g, u(byteBuffer.array(), byteBuffer.limit(), z10), kVar.f82878k);
            lVar.f81931e = false;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    protected abstract h u(byte[] bArr, int i10, boolean z10);

    @Override // v8.i
    public void setPositionUs(long j10) {
    }
}

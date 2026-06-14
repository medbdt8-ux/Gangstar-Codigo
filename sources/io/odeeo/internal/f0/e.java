package io.odeeo.internal.f0;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e extends io.odeeo.internal.g.j<k, l, h> implements g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f71919n;

    public class a extends l {
        public a() {
        }

        @Override // io.odeeo.internal.g.h
        public void release() {
            e.this.a(this);
        }
    }

    public e(String str) {
        super(new k[2], new l[2]);
        this.f71919n = str;
        a(1024);
    }

    public abstract f a(byte[] bArr, int i10, boolean z10) throws h;

    @Override // io.odeeo.internal.g.j, io.odeeo.internal.g.d
    public final String getName() {
        return this.f71919n;
    }

    @Override // io.odeeo.internal.g.j
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final k b() {
        return new k();
    }

    @Override // io.odeeo.internal.g.j
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final l c() {
        return new a();
    }

    @Override // io.odeeo.internal.f0.g
    public void setPositionUs(long j10) {
    }

    @Override // io.odeeo.internal.g.j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h a(Throwable th) {
        return new h("Unexpected decode error", th);
    }

    @Override // io.odeeo.internal.g.j
    @Nullable
    public final h a(k kVar, l lVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(kVar.f72046c);
            lVar.setContent(kVar.f72048e, a(byteBuffer.array(), byteBuffer.limit(), z10), kVar.f71933i);
            lVar.clearFlag(Integer.MIN_VALUE);
            return null;
        } catch (h e10) {
            return e10;
        }
    }
}

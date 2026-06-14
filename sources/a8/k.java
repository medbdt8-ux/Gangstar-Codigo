package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f3402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f3403k;

    public k(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, int i10, Format format, int i11, @Nullable Object obj, @Nullable byte[] bArr) {
        k kVar;
        byte[] bArr2;
        super(aVar, dataSpec, i10, format, i11, obj, -9223372036854775807L, -9223372036854775807L);
        if (bArr == null) {
            bArr2 = Util.f58031f;
            kVar = this;
        } else {
            kVar = this;
            bArr2 = bArr;
        }
        kVar.f3402j = bArr2;
    }

    private void b(int i10) {
        byte[] bArr = this.f3402j;
        if (bArr.length < i10 + 16384) {
            this.f3402j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    protected abstract void a(byte[] bArr, int i10);

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void cancelLoad() {
        this.f3403k = true;
    }

    public byte[] getDataHolder() {
        return this.f3402j;
    }

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void load() throws IOException {
        try {
            this.f3363i.open(this.f3356b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f3403k) {
                b(i11);
                i10 = this.f3363i.read(this.f3402j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f3403k) {
                a(this.f3402j, i11);
            }
            DataSourceUtil.closeQuietly(this.f3363i);
        } catch (Throwable th) {
            DataSourceUtil.closeQuietly(this.f3363i);
            throw th;
        }
    }
}

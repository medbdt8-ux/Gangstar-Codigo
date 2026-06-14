package okio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class r extends FileHandle {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileChannel f81221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z10, @NotNull FileChannel fileChannel) {
        super(z10);
        Intrinsics.checkNotNullParameter(fileChannel, "fileChannel");
        this.f81221f = fileChannel;
    }

    @Override // okio.FileHandle
    protected synchronized void d() {
        this.f81221f.close();
    }

    @Override // okio.FileHandle
    protected synchronized void h() {
        this.f81221f.force(true);
    }

    @Override // okio.FileHandle
    protected synchronized int i(long j10, byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f81221f.position(j10);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(array, i10, i11);
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i13 = this.f81221f.read(byteBufferWrap);
            if (i13 != -1) {
                i12 += i13;
            } else if (i12 == 0) {
                return -1;
            }
        }
        return i12;
    }

    @Override // okio.FileHandle
    protected synchronized void j(long j10) {
        try {
            long size = size();
            long j11 = j10 - size;
            if (j11 > 0) {
                int i10 = (int) j11;
                l(size, new byte[i10], 0, i10);
            } else {
                this.f81221f.truncate(j10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okio.FileHandle
    protected synchronized long k() {
        return this.f81221f.size();
    }

    @Override // okio.FileHandle
    protected synchronized void l(long j10, byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f81221f.position(j10);
        this.f81221f.write(ByteBuffer.wrap(array, i10, i11));
    }
}

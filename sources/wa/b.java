package wa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.ktor.utils.io.pool.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f83169h;

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    public final int getBufferSize() {
        return this.f83169h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ByteBuffer clearInstance(ByteBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        instance.clear();
        instance.order(ByteOrder.BIG_ENDIAN);
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ByteBuffer produceInstance() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f83169h);
        Intrinsics.checkNotNull(byteBufferAllocateDirect);
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void validateInstance(ByteBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (instance.capacity() != this.f83169h) {
            throw new IllegalStateException("Check failed.");
        }
        if (!instance.isDirect()) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public /* synthetic */ b(int i10, int i11, int i12, l lVar) {
        this((i12 & 1) != 0 ? 2000 : i10, (i12 & 2) != 0 ? 4096 : i11);
    }

    public b(int i10, int i11) {
        super(i10);
        this.f83169h = i11;
    }
}

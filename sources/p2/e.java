package p2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements a {
    protected abstract Metadata a(c cVar, ByteBuffer byteBuffer);

    @Override // p2.a
    @Nullable
    public final Metadata decode(c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(cVar.f21778c);
        Assertions.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (cVar.isDecodeOnly()) {
            return null;
        }
        return a(cVar, byteBuffer);
    }
}

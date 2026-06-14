package l8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c implements a {
    protected abstract r a(b bVar, ByteBuffer byteBuffer);

    @Override // l8.a
    @Nullable
    public final r decode(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(bVar.f58454e);
        Assertions.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return a(bVar, byteBuffer);
    }
}

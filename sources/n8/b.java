package n8;

import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends l8.c {
    @Override // l8.c
    protected r a(l8.b bVar, ByteBuffer byteBuffer) {
        return new r(decode(new v(byteBuffer.array(), byteBuffer.limit())));
    }

    public a decode(v vVar) {
        return new a((String) Assertions.checkNotNull(vVar.readNullTerminatedString()), (String) Assertions.checkNotNull(vVar.readNullTerminatedString()), vVar.readLong(), vVar.readLong(), Arrays.copyOfRange(vVar.getData(), vVar.getPosition(), vVar.limit()));
    }
}

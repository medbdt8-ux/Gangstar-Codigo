package r2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p2.c;
import p2.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends e {
    @Override // p2.e
    protected Metadata a(c cVar, ByteBuffer byteBuffer) {
        return new Metadata(decode(new q(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage decode(q qVar) {
        return new EventMessage((String) Assertions.checkNotNull(qVar.readNullTerminatedString()), (String) Assertions.checkNotNull(qVar.readNullTerminatedString()), qVar.readLong(), qVar.readLong(), Arrays.copyOfRange(qVar.getData(), qVar.getPosition(), qVar.limit()));
    }
}

package l2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;
import t2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f79714a = new q(10);

    @Nullable
    public Metadata peekId3Data(g gVar, @Nullable b.a aVar) throws IOException {
        Metadata metadataDecode = null;
        int i10 = 0;
        while (true) {
            try {
                gVar.peekFully(this.f79714a.getData(), 0, 10);
                this.f79714a.setPosition(0);
                if (this.f79714a.readUnsignedInt24() != 4801587) {
                    break;
                }
                this.f79714a.skipBytes(3);
                int synchSafeInt = this.f79714a.readSynchSafeInt();
                int i11 = synchSafeInt + 10;
                if (metadataDecode == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f79714a.getData(), 0, bArr, 0, 10);
                    gVar.peekFully(bArr, 10, synchSafeInt);
                    metadataDecode = new t2.b(aVar).decode(bArr, i11);
                } else {
                    gVar.advancePeekPosition(synchSafeInt);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        gVar.resetPeekPosition();
        gVar.advancePeekPosition(i10);
        return metadataDecode;
    }
}

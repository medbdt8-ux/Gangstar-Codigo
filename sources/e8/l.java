package e8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.v;
import java.io.EOFException;
import java.io.IOException;
import q8.h;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f54616a = new v(10);

    @Nullable
    public r peekId3Data(f fVar, @Nullable h.a aVar) throws IOException {
        r rVarDecode = null;
        int i10 = 0;
        while (true) {
            try {
                fVar.peekFully(this.f54616a.getData(), 0, 10);
                this.f54616a.setPosition(0);
                if (this.f54616a.readUnsignedInt24() != 4801587) {
                    break;
                }
                this.f54616a.skipBytes(3);
                int synchSafeInt = this.f54616a.readSynchSafeInt();
                int i11 = synchSafeInt + 10;
                if (rVarDecode == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f54616a.getData(), 0, bArr, 0, 10);
                    fVar.peekFully(bArr, 10, synchSafeInt);
                    rVarDecode = new q8.h(aVar).decode(bArr, i11);
                } else {
                    fVar.advancePeekPosition(synchSafeInt);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        fVar.resetPeekPosition();
        fVar.advancePeekPosition(i10);
        return rVarDecode;
    }
}

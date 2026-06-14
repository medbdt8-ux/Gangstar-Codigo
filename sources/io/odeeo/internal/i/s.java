package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import io.odeeo.internal.z.g;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f72560a = new io.odeeo.internal.s0.x(10);

    @Nullable
    public io.odeeo.internal.u.a peekId3Data(i iVar, @Nullable g.a aVar) throws IOException {
        io.odeeo.internal.u.a aVarDecode = null;
        int i10 = 0;
        while (true) {
            try {
                iVar.peekFully(this.f72560a.getData(), 0, 10);
                this.f72560a.setPosition(0);
                if (this.f72560a.readUnsignedInt24() != 4801587) {
                    break;
                }
                this.f72560a.skipBytes(3);
                int synchSafeInt = this.f72560a.readSynchSafeInt();
                int i11 = synchSafeInt + 10;
                if (aVarDecode == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f72560a.getData(), 0, bArr, 0, 10);
                    iVar.peekFully(bArr, 10, synchSafeInt);
                    aVarDecode = new io.odeeo.internal.z.g(aVar).decode(bArr, i11);
                } else {
                    iVar.advancePeekPosition(synchSafeInt);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        iVar.resetPeekPosition();
        iVar.advancePeekPosition(i10);
        return aVarDecode;
    }
}

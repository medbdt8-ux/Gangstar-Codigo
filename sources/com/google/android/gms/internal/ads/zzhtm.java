package com.google.android.gms.internal.ads;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzhtm extends zzhtn {
    final /* synthetic */ zzhtn zza;

    /* synthetic */ zzhtm(zzhtn zzhtnVar, byte[] bArr) {
        Objects.requireNonNull(zzhtnVar);
        this.zza = zzhtnVar;
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 21);
        sb2.append("NullSafeTypeAdapter[");
        sb2.append(string);
        sb2.append(C3411b4.j.f36702e);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhtn
    public final void zza(zzhun zzhunVar, Object obj) throws IOException {
        throw null;
    }
}

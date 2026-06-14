package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhtn {
    public abstract void zza(zzhun zzhunVar, Object obj) throws IOException;

    public final zzhtn zzc() {
        return !(this instanceof zzhtm) ? new zzhtm(this, null) : this;
    }
}

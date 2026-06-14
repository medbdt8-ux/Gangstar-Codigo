package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
final class zzrb implements Iterator<zzqw<?>> {
    final /* synthetic */ zzrd zza;
    private int zzb = 0;

    zzrb(zzrd zzrdVar) {
        this.zza = zzrdVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        for (int i10 = this.zzb; i10 < this.zza.zzc.size(); i10++) {
            if (this.zza.zzc.get(i10) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzqw<?> next() {
        if (this.zzb >= this.zza.zzc.size()) {
            throw new NoSuchElementException();
        }
        for (int i10 = this.zzb; i10 < this.zza.zzc.size(); i10++) {
            if (this.zza.zzc.get(i10) != null) {
                this.zzb = i10;
                this.zzb = i10 + 1;
                return new zzqy(Double.valueOf(i10));
            }
        }
        throw new NoSuchElementException();
    }
}

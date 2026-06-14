package com.google.android.play.core.review.internal;

/* JADX INFO: loaded from: classes5.dex */
final class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzt f25890b;

    e(zzt zztVar) {
        this.f25890b = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.b
    public final void zza() {
        zzt zztVar = this.f25890b;
        if (zztVar.f25909m != null) {
            zztVar.f25898b.zzd("Unbind from service.", new Object[0]);
            zzt zztVar2 = this.f25890b;
            zztVar2.f25897a.unbindService(zztVar2.f25908l);
            this.f25890b.f25903g = false;
            this.f25890b.f25909m = null;
            this.f25890b.f25908l = null;
        }
        this.f25890b.o();
    }
}

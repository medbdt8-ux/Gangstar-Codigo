package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzvu extends zzvy {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ zzvu(zzvt zzvtVar) {
        super(null);
    }

    private static <L> List<L> zzf(Object obj, long j10, int i10) {
        Object obj2;
        List<L> list = (List) zzxy.zzf(obj, j10);
        if (list.isEmpty()) {
            List<L> zzvrVar = list instanceof zzvs ? new zzvr(i10) : ((list instanceof zzws) && (list instanceof zzvh)) ? ((zzvh) list).zzd(i10) : new ArrayList<>(i10);
            zzxy.zzs(obj, j10, zzvrVar);
            return zzvrVar;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i10);
            arrayList.addAll(list);
            zzxy.zzs(obj, j10, arrayList);
            obj2 = arrayList;
        } else {
            if (!(list instanceof zzxt)) {
                if (!(list instanceof zzws) || !(list instanceof zzvh)) {
                    return list;
                }
                zzvh zzvhVar = (zzvh) list;
                if (zzvhVar.zzc()) {
                    return list;
                }
                zzvh zzvhVarZzd = zzvhVar.zzd(list.size() + i10);
                zzxy.zzs(obj, j10, zzvhVarZzd);
                return zzvhVarZzd;
            }
            zzvr zzvrVar2 = new zzvr(list.size() + i10);
            zzvrVar2.addAll(zzvrVar2.size(), (zzxt) list);
            zzxy.zzs(obj, j10, zzvrVar2);
            obj2 = zzvrVar2;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    final <L> List<L> zza(Object obj, long j10) {
        return zzf(obj, j10, 10);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    final void zzb(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) zzxy.zzf(obj, j10);
        if (list instanceof zzvs) {
            objUnmodifiableList = ((zzvs) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzws) && (list instanceof zzvh)) {
                zzvh zzvhVar = (zzvh) list;
                if (zzvhVar.zzc()) {
                    zzvhVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzxy.zzs(obj, j10, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    final <E> void zzc(Object obj, Object obj2, long j10) {
        List list = (List) zzxy.zzf(obj2, j10);
        List listZzf = zzf(obj, j10, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzxy.zzs(obj, j10, list);
    }

    private zzvu() {
        super(null);
    }
}

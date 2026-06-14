package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;
import com.google.common.collect.ImmutableSetMultimap;

/* JADX INFO: loaded from: classes6.dex */
public final class zzia {
    public static final k zza = Suppliers.memoize(new k() { // from class: com.google.android.gms.internal.measurement.zzhz
        @Override // com.google.common.base.k
        public final Object get() {
            return new ImmutableSetMultimap.a().build();
        }
    });
}

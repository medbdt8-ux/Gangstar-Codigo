package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class w implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f11048a;

    public w(p pVar) {
        this.f11048a = pVar;
    }

    private boolean a(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // s.e
    @Nullable
    public com.bumptech.glide.load.engine.s decode(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @NonNull s.d dVar) throws IOException {
        return this.f11048a.decode(parcelFileDescriptor, i10, i11, dVar);
    }

    @Override // s.e
    public boolean handles(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull s.d dVar) {
        return a(parcelFileDescriptor) && this.f11048a.handles(parcelFileDescriptor);
    }
}

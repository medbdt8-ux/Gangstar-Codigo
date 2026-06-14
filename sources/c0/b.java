package c0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import r.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC1110a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f4998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f4999b;

    public b(t.d dVar) {
        this(dVar, null);
    }

    @Override // r.a.InterfaceC1110a
    @NonNull
    public Bitmap obtain(int i10, int i11, @NonNull Bitmap.Config config) {
        return this.f4998a.getDirty(i10, i11, config);
    }

    @Override // r.a.InterfaceC1110a
    @NonNull
    public byte[] obtainByteArray(int i10) {
        t.b bVar = this.f4999b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.get(i10, byte[].class);
    }

    @Override // r.a.InterfaceC1110a
    @NonNull
    public int[] obtainIntArray(int i10) {
        t.b bVar = this.f4999b;
        return bVar == null ? new int[i10] : (int[]) bVar.get(i10, int[].class);
    }

    @Override // r.a.InterfaceC1110a
    public void release(@NonNull Bitmap bitmap) {
        this.f4998a.put(bitmap);
    }

    public b(t.d dVar, @Nullable t.b bVar) {
        this.f4998a = dVar;
        this.f4999b = bVar;
    }

    @Override // r.a.InterfaceC1110a
    public void release(@NonNull byte[] bArr) {
        t.b bVar = this.f4999b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // r.a.InterfaceC1110a
    public void release(@NonNull int[] iArr) {
        t.b bVar = this.f4999b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}

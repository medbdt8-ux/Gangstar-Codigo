package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.collections.m f79572a = new kotlin.collections.m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79573b;

    protected final void a(byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            try {
                if (this.f79573b + array.length < ArrayPoolsKt.f79516a) {
                    this.f79573b += array.length / 2;
                    this.f79572a.addLast(array);
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final byte[] b(int i10) {
        byte[] bArr;
        synchronized (this) {
            bArr = (byte[]) this.f79572a.removeLastOrNull();
            if (bArr != null) {
                this.f79573b -= bArr.length / 2;
            } else {
                bArr = null;
            }
        }
        return bArr == null ? new byte[i10] : bArr;
    }
}

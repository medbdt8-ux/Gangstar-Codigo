package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.collections.m f79577a = new kotlin.collections.m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79578b;

    protected final void a(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            try {
                if (this.f79578b + array.length < ArrayPoolsKt.f79516a) {
                    this.f79578b += array.length;
                    this.f79577a.addLast(array);
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f79577a.removeLastOrNull();
            if (cArr != null) {
                this.f79578b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f79560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79561b;

    public f(@NotNull char[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f79560a = buffer;
        this.f79561b = buffer.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public char get(int i10) {
        return this.f79560a[i10];
    }

    @NotNull
    public final char[] getBuffer$kotlinx_serialization_json() {
        return this.f79560a;
    }

    public int getLength() {
        return this.f79561b;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public void setLength(int i10) {
        this.f79561b = i10;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int i10, int i11) {
        return kotlin.text.j.concatToString(this.f79560a, i10, Math.min(i11, length()));
    }

    @NotNull
    public final String substring(int i10, int i11) {
        return kotlin.text.j.concatToString(this.f79560a, i10, Math.min(i11, length()));
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        return substring(0, length());
    }

    public final void trim(int i10) {
        setLength(Math.min(this.f79560a.length, i10));
    }
}

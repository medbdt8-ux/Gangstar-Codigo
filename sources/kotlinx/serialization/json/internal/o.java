package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f79602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79603b;

    public o(@NotNull a0 writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f79602a = writer;
        this.f79603b = true;
    }

    protected final void a(boolean z10) {
        this.f79603b = z10;
    }

    public final boolean getWritingFirst() {
        return this.f79603b;
    }

    public void indent() {
        this.f79603b = true;
    }

    public void nextItem() {
        this.f79603b = false;
    }

    public void nextItemIfNotFirst() {
        this.f79603b = false;
    }

    public final void print(char c10) {
        this.f79602a.writeChar(c10);
    }

    public void printQuoted(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f79602a.writeQuoted(value);
    }

    public void space() {
    }

    public void unIndent() {
    }

    public final void print(@NotNull String v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        this.f79602a.write(v10);
    }

    public void print(float f10) {
        this.f79602a.write(String.valueOf(f10));
    }

    public void print(double d10) {
        this.f79602a.write(String.valueOf(d10));
    }

    public void print(byte b10) {
        this.f79602a.writeLong(b10);
    }

    public void print(short s10) {
        this.f79602a.writeLong(s10);
    }

    public void print(int i10) {
        this.f79602a.writeLong(i10);
    }

    public void print(long j10) {
        this.f79602a.writeLong(j10);
    }

    public void print(boolean z10) {
        this.f79602a.write(String.valueOf(z10));
    }
}

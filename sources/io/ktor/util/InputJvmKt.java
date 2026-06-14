package io.ktor.util;

import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.InputKt;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class InputJvmKt {
    @NotNull
    public static final InputStream asStream(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return new a(source);
    }

    public static final class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Source f69819a;

        a(Source source) {
            this.f69819a = source;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f69819a.close();
        }

        @Override // java.io.InputStream
        public int read() {
            if (InputKt.getEndOfInput(this.f69819a)) {
                return -1;
            }
            return this.f69819a.readByte();
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            return ByteReadPacketKt.discard(this.f69819a, j10);
        }

        @Override // java.io.InputStream
        public int read(byte[] buffer, int i10, int i11) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            if (InputKt.getEndOfInput(this.f69819a)) {
                return -1;
            }
            return InputKt.readAvailable(this.f69819a, buffer, i10, i11);
        }
    }
}

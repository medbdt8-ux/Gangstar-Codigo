package io.ktor.http.cio;

import io.ktor.http.HttpMethod;
import io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class RequestResponseBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Sink f69548a = BytePacketBuilderKt.BytePacketBuilder();

    public static /* synthetic */ void bytes$default(RequestResponseBuilder requestResponseBuilder, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        requestResponseBuilder.bytes(bArr, i10, i11);
    }

    @NotNull
    public final Source build() {
        return BytePacketBuilderKt.build(this.f69548a);
    }

    public final void bytes(@NotNull byte[] content, int i10, int i11) {
        Intrinsics.checkNotNullParameter(content, "content");
        BytePacketBuilderKt.writeFully(this.f69548a, content, i10, i11);
    }

    public final void emptyLine() {
        this.f69548a.writeByte((byte) 13);
        this.f69548a.writeByte((byte) 10);
    }

    public final void headerLine(@NotNull CharSequence name, @NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        BytePacketBuilderKt.append$default(this.f69548a, name, 0, 0, 6, null);
        BytePacketBuilderKt.append$default(this.f69548a, ": ", 0, 0, 6, null);
        BytePacketBuilderKt.append$default(this.f69548a, value, 0, 0, 6, null);
        this.f69548a.writeByte((byte) 13);
        this.f69548a.writeByte((byte) 10);
    }

    public final void line(@NotNull CharSequence line) {
        Intrinsics.checkNotNullParameter(line, "line");
        BytePacketBuilderKt.append$default(this.f69548a, line, 0, 0, 6, null);
        this.f69548a.writeByte((byte) 13);
        this.f69548a.writeByte((byte) 10);
    }

    public final void release() {
        this.f69548a.close();
    }

    public final void requestLine(@NotNull HttpMethod method, @NotNull CharSequence uri, @NotNull CharSequence version) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(version, "version");
        StringsKt.writeText$default(this.f69548a, method.getValue(), 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 32);
        StringsKt.writeText$default(this.f69548a, uri, 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 32);
        StringsKt.writeText$default(this.f69548a, version, 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 13);
        this.f69548a.writeByte((byte) 10);
    }

    public final void responseLine(@NotNull CharSequence version, int i10, @NotNull CharSequence statusText) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        StringsKt.writeText$default(this.f69548a, version, 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 32);
        StringsKt.writeText$default(this.f69548a, String.valueOf(i10), 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 32);
        StringsKt.writeText$default(this.f69548a, statusText, 0, 0, (Charset) null, 14, (Object) null);
        this.f69548a.writeByte((byte) 13);
        this.f69548a.writeByte((byte) 10);
    }

    public final void bytes(@NotNull ByteBuffer content) {
        Intrinsics.checkNotNullParameter(content, "content");
        BytePacketBuilderExtensions_jvmKt.writeFully(this.f69548a, content);
    }
}

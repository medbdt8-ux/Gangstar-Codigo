package io.ktor.websocket;

import io.ktor.util.NIOKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Frame {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f70134i = new c(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f70135j = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f70136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameType f70137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f70138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z f70139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f70140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f70141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f70142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ByteBuffer f70143h;

    public static final class a extends Frame {
        public /* synthetic */ a(boolean z10, byte[] bArr, boolean z11, boolean z12, boolean z13, int i10, kotlin.jvm.internal.l lVar) {
            this(z10, bArr, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, @NotNull byte[] data, boolean z11, boolean z12, boolean z13) {
            super(z10, FrameType.f70165f, data, io.ktor.websocket.a.f70236a, z11, z12, z13, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, @NotNull ByteBuffer buffer) {
            this(z10, NIOKt.moveToByteArray(buffer));
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, @NotNull byte[] data) {
            this(z10, data, false, false, false);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, @NotNull Source packet) {
            this(z10, SourcesKt.readByteArray(packet));
            Intrinsics.checkNotNullParameter(packet, "packet");
        }
    }

    public static final class b extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull byte[] data) {
            super(true, FrameType.f70166g, data, io.ktor.websocket.a.f70236a, false, false, false, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Source packet) {
            this(SourcesKt.readByteArray(packet));
            Intrinsics.checkNotNullParameter(packet, "packet");
        }

        public b() {
            this(Frame.f70135j);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@NotNull ByteBuffer buffer) {
            this(NIOKt.moveToByteArray(buffer));
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }

        public b(@NotNull CloseReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Buffer buffer = new Buffer();
            buffer.writeShort(reason.getCode());
            StringsKt.writeText$default(buffer, reason.getMessage(), 0, 0, (Charset) null, 14, (Object) null);
            this(buffer);
        }
    }

    public static final class c {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FrameType.values().length];
                try {
                    iArr[FrameType.f70165f.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FrameType.f70164e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FrameType.f70166g.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FrameType.f70167h.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FrameType.f70168i.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ c(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Frame byType(boolean z10, @NotNull FrameType frameType, @NotNull byte[] data, boolean z11, boolean z12, boolean z13) {
            Frame aVar;
            Intrinsics.checkNotNullParameter(frameType, "frameType");
            Intrinsics.checkNotNullParameter(data, "data");
            int i10 = a.$EnumSwitchMapping$0[frameType.ordinal()];
            if (i10 == 1) {
                aVar = new a(z10, data, z11, z12, z13);
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return new b(data);
                    }
                    if (i10 == 4) {
                        return new d(data);
                    }
                    if (i10 == 5) {
                        return new e(data, io.ktor.websocket.a.f70236a);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                aVar = new f(z10, data, z11, z12, z13);
            }
            return aVar;
        }

        private c() {
        }
    }

    public static final class d extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull byte[] data) {
            super(true, FrameType.f70167h, data, io.ktor.websocket.a.f70236a, false, false, false, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Source packet) {
            this(SourcesKt.readByteArray(packet));
            Intrinsics.checkNotNullParameter(packet, "packet");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public d(@NotNull ByteBuffer buffer) {
            this(NIOKt.moveToByteArray(buffer));
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }
    }

    public static final class f extends Frame {
        public /* synthetic */ f(boolean z10, byte[] bArr, boolean z11, boolean z12, boolean z13, int i10, kotlin.jvm.internal.l lVar) {
            this(z10, bArr, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull byte[] data, boolean z11, boolean z12, boolean z13) {
            super(z10, FrameType.f70164e, data, io.ktor.websocket.a.f70236a, z11, z12, z13, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull byte[] data) {
            this(z10, data, false, false, false);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String text) {
            this(true, StringsKt.toByteArray$default(text, null, 1, null));
            Intrinsics.checkNotNullParameter(text, "text");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull Source packet) {
            this(z10, SourcesKt.readByteArray(packet));
            Intrinsics.checkNotNullParameter(packet, "packet");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull ByteBuffer buffer) {
            this(z10, NIOKt.moveToByteArray(buffer));
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }
    }

    public /* synthetic */ Frame(boolean z10, FrameType frameType, byte[] bArr, z zVar, boolean z11, boolean z12, boolean z13, kotlin.jvm.internal.l lVar) {
        this(z10, frameType, bArr, zVar, z11, z12, z13);
    }

    @NotNull
    public final Frame copy() {
        c cVar = f70134i;
        boolean z10 = this.f70136a;
        FrameType frameType = this.f70137b;
        byte[] bArr = this.f70138c;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return cVar.byType(z10, frameType, bArrCopyOf, this.f70140e, this.f70141f, this.f70142g);
    }

    @NotNull
    public final ByteBuffer getBuffer() {
        return this.f70143h;
    }

    @NotNull
    public final byte[] getData() {
        return this.f70138c;
    }

    @NotNull
    public final z getDisposableHandle() {
        return this.f70139d;
    }

    public final boolean getFin() {
        return this.f70136a;
    }

    @NotNull
    public final FrameType getFrameType() {
        return this.f70137b;
    }

    public final boolean getRsv1() {
        return this.f70140e;
    }

    public final boolean getRsv2() {
        return this.f70141f;
    }

    public final boolean getRsv3() {
        return this.f70142g;
    }

    @NotNull
    public String toString() {
        return "Frame " + this.f70137b + " (fin=" + this.f70136a + ", buffer len = " + this.f70138c.length + ')';
    }

    public static final class e extends Frame {
        public /* synthetic */ e(byte[] bArr, z zVar, int i10, kotlin.jvm.internal.l lVar) {
            this(bArr, (i10 & 2) != 0 ? io.ktor.websocket.a.f70236a : zVar);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull byte[] data, @NotNull z disposableHandle) {
            super(true, FrameType.f70168i, data, disposableHandle, false, false, false, null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(disposableHandle, "disposableHandle");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public e(@NotNull Source packet) {
            this(SourcesKt.readByteArray(packet), io.ktor.websocket.a.f70236a);
            Intrinsics.checkNotNullParameter(packet, "packet");
        }

        public /* synthetic */ e(ByteBuffer byteBuffer, z zVar, int i10, kotlin.jvm.internal.l lVar) {
            this(byteBuffer, (i10 & 2) != 0 ? io.ktor.websocket.a.f70236a : zVar);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public e(@NotNull ByteBuffer buffer, @NotNull z disposableHandle) {
            this(NIOKt.moveToByteArray(buffer), disposableHandle);
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            Intrinsics.checkNotNullParameter(disposableHandle, "disposableHandle");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public e(@NotNull ByteBuffer buffer) {
            this(NIOKt.moveToByteArray(buffer), io.ktor.websocket.a.f70236a);
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }
    }

    private Frame(boolean z10, FrameType frameType, byte[] bArr, z zVar, boolean z11, boolean z12, boolean z13) {
        this.f70136a = z10;
        this.f70137b = frameType;
        this.f70138c = bArr;
        this.f70139d = zVar;
        this.f70140e = z11;
        this.f70141f = z12;
        this.f70142g = z13;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        this.f70143h = byteBufferWrap;
    }

    public /* synthetic */ Frame(boolean z10, FrameType frameType, byte[] bArr, z zVar, boolean z11, boolean z12, boolean z13, int i10, kotlin.jvm.internal.l lVar) {
        this(z10, frameType, bArr, (i10 & 8) != 0 ? io.ktor.websocket.a.f70236a : zVar, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12, (i10 & 64) != 0 ? false : z13, null);
    }
}

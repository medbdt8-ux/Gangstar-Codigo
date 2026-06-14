package io.ktor.websocket;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FrameParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f70144a = new AtomicReference(State.f70155a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f70145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f70147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f70149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f70150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f70151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f70152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f70153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f70154k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f70155a = new State("HEADER0", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f70156b = new State("LENGTH", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f70157c = new State("MASK_KEY", 2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final State f70158e = new State("BODY", 3);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ State[] f70159f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ kc.a f70160g;

        static {
            State[] stateArrD = d();
            f70159f = stateArrD;
            f70160g = EnumEntriesKt.enumEntries(stateArrD);
        }

        private State(String str, int i10) {
        }

        private static final /* synthetic */ State[] d() {
            return new State[]{f70155a, f70156b, f70157c, f70158e};
        }

        @NotNull
        public static kc.a getEntries() {
            return f70160g;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) f70159f.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.f70155a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.f70156b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.f70157c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.f70158e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean a(ByteBuffer byteBuffer) {
        Object obj = this.f70144a.get();
        Intrinsics.checkNotNull(obj);
        int i10 = a.$EnumSwitchMapping$0[((State) obj).ordinal()];
        if (i10 == 1) {
            return b(byteBuffer);
        }
        if (i10 == 2) {
            return c(byteBuffer);
        }
        if (i10 == 3) {
            return d(byteBuffer);
        }
        if (i10 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean b(ByteBuffer byteBuffer) throws ProtocolViolationException {
        int i10 = 0;
        if (byteBuffer.remaining() < 2) {
            return false;
        }
        byte b10 = byteBuffer.get();
        byte b11 = byteBuffer.get();
        this.f70145b = (b10 & 128) != 0;
        this.f70146c = (b10 & 64) != 0;
        this.f70147d = (b10 & 32) != 0;
        this.f70148e = (b10 & 16) != 0;
        int i11 = b10 & 15;
        this.f70150g = i11;
        if (i11 == 0 && this.f70151h == 0) {
            throw new ProtocolViolationException("Can't continue finished frames");
        }
        if (i11 == 0) {
            this.f70150g = this.f70151h;
        } else if (this.f70151h != 0 && !getFrameType().getControlFrame()) {
            throw new ProtocolViolationException("Can't start new data frame before finishing previous one");
        }
        if (!getFrameType().getControlFrame()) {
            this.f70151h = this.f70145b ? 0 : this.f70150g;
        } else if (!this.f70145b) {
            throw new ProtocolViolationException("control frames can't be fragmented");
        }
        this.f70149f = (b11 & 128) != 0;
        int i12 = b11 & 127;
        if (getFrameType().getControlFrame() && i12 > 125) {
            throw new ProtocolViolationException("control frames can't be larger than 125 bytes");
        }
        if (i12 == 126) {
            i10 = 2;
        } else if (i12 == 127) {
            i10 = 8;
        }
        this.f70152i = i10;
        this.f70153j = i10 == 0 ? i12 : 0L;
        if (i10 > 0) {
            this.f70144a.set(State.f70156b);
        } else if (this.f70149f) {
            this.f70144a.set(State.f70157c);
        } else {
            this.f70144a.set(State.f70158e);
        }
        return true;
    }

    private final boolean c(ByteBuffer byteBuffer) {
        long j10;
        int iRemaining = byteBuffer.remaining();
        int i10 = this.f70152i;
        if (iRemaining < i10) {
            return false;
        }
        if (i10 == 2) {
            j10 = ((long) byteBuffer.getShort()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        } else {
            if (i10 != 8) {
                throw new IllegalStateException();
            }
            j10 = byteBuffer.getLong();
        }
        this.f70153j = j10;
        this.f70144a.set(this.f70149f ? State.f70157c : State.f70158e);
        return true;
    }

    private final boolean d(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < 4) {
            return false;
        }
        this.f70154k = Integer.valueOf(byteBuffer.getInt());
        this.f70144a.set(State.f70158e);
        return true;
    }

    public final void bodyComplete() {
        if (!androidx.compose.animation.core.a.a(this.f70144a, State.f70158e, State.f70155a)) {
            throw new IllegalStateException("It should be state BODY but it is " + this.f70144a.get());
        }
        this.f70150g = 0;
        this.f70153j = 0L;
        this.f70152i = 0;
        this.f70154k = null;
    }

    public final void frame(@NotNull ByteBuffer bb2) {
        Intrinsics.checkNotNullParameter(bb2, "bb");
        if (Intrinsics.areEqual(bb2.order(), ByteOrder.BIG_ENDIAN)) {
            while (a(bb2)) {
            }
            return;
        }
        throw new IllegalArgumentException(("Buffer order should be BIG_ENDIAN but it is " + bb2.order()).toString());
    }

    public final boolean getBodyReady() {
        return this.f70144a.get() == State.f70158e;
    }

    public final boolean getFin() {
        return this.f70145b;
    }

    @NotNull
    public final FrameType getFrameType() throws ProtocolViolationException {
        FrameType frameType = FrameType.f70161a.get(this.f70150g);
        if (frameType != null) {
            return frameType;
        }
        throw new ProtocolViolationException("Unsupported opcode " + Integer.toHexString(this.f70150g));
    }

    public final long getLength() {
        return this.f70153j;
    }

    public final boolean getMask() {
        return this.f70149f;
    }

    @Nullable
    public final Integer getMaskKey() {
        return this.f70154k;
    }

    public final boolean getRsv1() {
        return this.f70146c;
    }

    public final boolean getRsv2() {
        return this.f70147d;
    }

    public final boolean getRsv3() {
        return this.f70148e;
    }
}

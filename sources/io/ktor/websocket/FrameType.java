package io.ktor.websocket;

import java.util.Iterator;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class FrameType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f70161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f70162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FrameType[] f70163c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FrameType f70164e = new FrameType("TEXT", 0, false, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FrameType f70165f = new FrameType("BINARY", 1, false, 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FrameType f70166g = new FrameType("CLOSE", 2, true, 8);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FrameType f70167h = new FrameType("PING", 3, true, 9);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FrameType f70168i = new FrameType("PONG", 4, true, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ FrameType[] f70169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ kc.a f70170k;
    private final boolean controlFrame;
    private final int opcode;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public final FrameType get(int i10) {
            if (i10 < 0 || i10 > FrameType.f70162b) {
                return null;
            }
            return FrameType.f70163c[i10];
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        FrameType[] frameTypeArrD = d();
        f70169j = frameTypeArrD;
        f70170k = EnumEntriesKt.enumEntries(frameTypeArrD);
        f70161a = new a(null);
        Iterator<E> it = getEntries().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i10 = ((FrameType) next).opcode;
                do {
                    Object next2 = it.next();
                    int i11 = ((FrameType) next2).opcode;
                    if (i10 < i11) {
                        next = next2;
                        i10 = i11;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Intrinsics.checkNotNull(next);
        int i12 = ((FrameType) next).opcode;
        f70162b = i12;
        int i13 = i12 + 1;
        FrameType[] frameTypeArr = new FrameType[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            Iterator<E> it2 = getEntries().iterator();
            Object obj = null;
            boolean z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    if (!z10) {
                        break;
                    }
                } else {
                    Object next3 = it2.next();
                    if (((FrameType) next3).opcode == i14) {
                        if (z10) {
                            break;
                        }
                        z10 = true;
                        obj = next3;
                    }
                }
            }
            obj = null;
            frameTypeArr[i14] = obj;
        }
        f70163c = frameTypeArr;
    }

    private FrameType(String str, int i10, boolean z10, int i11) {
        this.controlFrame = z10;
        this.opcode = i11;
    }

    private static final /* synthetic */ FrameType[] d() {
        return new FrameType[]{f70164e, f70165f, f70166g, f70167h, f70168i};
    }

    @NotNull
    public static kc.a getEntries() {
        return f70170k;
    }

    public static FrameType valueOf(String str) {
        return (FrameType) Enum.valueOf(FrameType.class, str);
    }

    public static FrameType[] values() {
        return (FrameType[]) f70169j.clone();
    }

    public final boolean getControlFrame() {
        return this.controlFrame;
    }

    public final int getOpcode() {
        return this.opcode;
    }
}

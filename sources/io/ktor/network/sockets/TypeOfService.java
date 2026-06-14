package io.ktor.network.sockets;

import kotlin.UByte;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeOfService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69731b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte f69732c = m8117constructorimpl((byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte f69733d = m8117constructorimpl((byte) 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f69734e = m8117constructorimpl((byte) 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f69735f = m8117constructorimpl((byte) 8);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f69736g = m8117constructorimpl((byte) 16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f69737a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getIPTOS_LOWCOST-zieKYfw, reason: not valid java name */
        public final byte m8126getIPTOS_LOWCOSTzieKYfw() {
            return TypeOfService.f69733d;
        }

        /* JADX INFO: renamed from: getIPTOS_LOWDELAY-zieKYfw, reason: not valid java name */
        public final byte m8127getIPTOS_LOWDELAYzieKYfw() {
            return TypeOfService.f69736g;
        }

        /* JADX INFO: renamed from: getIPTOS_RELIABILITY-zieKYfw, reason: not valid java name */
        public final byte m8128getIPTOS_RELIABILITYzieKYfw() {
            return TypeOfService.f69734e;
        }

        /* JADX INFO: renamed from: getIPTOS_THROUGHPUT-zieKYfw, reason: not valid java name */
        public final byte m8129getIPTOS_THROUGHPUTzieKYfw() {
            return TypeOfService.f69735f;
        }

        /* JADX INFO: renamed from: getUNDEFINED-zieKYfw, reason: not valid java name */
        public final byte m8130getUNDEFINEDzieKYfw() {
            return TypeOfService.f69732c;
        }

        private a() {
        }
    }

    private /* synthetic */ TypeOfService(byte b10) {
        this.f69737a = b10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TypeOfService m8116boximpl(byte b10) {
        return new TypeOfService(b10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m8117constructorimpl(byte b10) {
        return b10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8119equalsimpl(byte b10, Object obj) {
        return (obj instanceof TypeOfService) && b10 == ((TypeOfService) obj).m8125unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8120equalsimpl0(byte b10, byte b11) {
        return UByte.m8243equalsimpl0(b10, b11);
    }

    /* JADX INFO: renamed from: getIntValue-impl, reason: not valid java name */
    public static final int m8121getIntValueimpl(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8122hashCodeimpl(byte b10) {
        return UByte.m8244hashCodeimpl(b10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8123toStringimpl(byte b10) {
        return "TypeOfService(value=" + ((Object) UByte.m8245toStringimpl(b10)) + ')';
    }

    public boolean equals(Object obj) {
        return m8119equalsimpl(this.f69737a, obj);
    }

    /* JADX INFO: renamed from: getValue-w2LRezQ, reason: not valid java name */
    public final byte m8124getValuew2LRezQ() {
        return this.f69737a;
    }

    public int hashCode() {
        return m8122hashCodeimpl(this.f69737a);
    }

    public String toString() {
        return m8123toStringimpl(this.f69737a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte m8125unboximpl() {
        return this.f69737a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m8118constructorimpl(int i10) {
        return m8117constructorimpl(UByte.m8241constructorimpl((byte) i10));
    }
}

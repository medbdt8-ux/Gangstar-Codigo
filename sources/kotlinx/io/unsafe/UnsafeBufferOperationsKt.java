package kotlinx.io.unsafe;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Segment;
import oc.q;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsafeBufferOperationsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bd.b f79208a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final bd.c f79209b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final bd.a f79210c = new a();

    public static final class a implements bd.a {
        a() {
        }

        @Override // bd.a, bd.b
        public byte getUnchecked(Segment segment, int i10) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return UnsafeBufferOperationsKt.f79208a.getUnchecked(segment, i10);
        }

        @Override // bd.a
        public Segment next(Segment segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return segment.getNext();
        }
    }

    public static final class b implements bd.b {
        b() {
        }

        @Override // bd.b
        public byte getUnchecked(Segment segment, int i10) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return segment.getUnchecked$kotlinx_io_core(i10);
        }
    }

    public static final class c implements bd.c {
        c() {
        }

        @Override // bd.c
        public void setUnchecked(Segment segment, int i10, byte b10) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            segment.setUnchecked$kotlinx_io_core(i10, b10);
        }

        @Override // bd.c
        public void setUnchecked(Segment segment, int i10, byte b10, byte b11) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            segment.setUnchecked$kotlinx_io_core(i10, b10, b11);
        }

        @Override // bd.c
        public void setUnchecked(Segment segment, int i10, byte b10, byte b11, byte b12) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            segment.setUnchecked$kotlinx_io_core(i10, b10, b11, b12);
        }

        @Override // bd.c
        public void setUnchecked(Segment segment, int i10, byte b10, byte b11, byte b12, byte b13) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            segment.setUnchecked$kotlinx_io_core(i10, b10, b11, b12, b13);
        }
    }

    public static /* synthetic */ void getBufferIterationContextImpl$annotations() {
    }

    public static /* synthetic */ void getSegmentReadContextImpl$annotations() {
    }

    public static /* synthetic */ void getSegmentWriteContextImpl$annotations() {
    }

    public static final /* synthetic */ void withData(bd.b bVar, Segment segment, q readAction) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        readAction.invoke(segment.dataAsByteArray(true), Integer.valueOf(segment.getPos()), Integer.valueOf(segment.getLimit()));
    }
}

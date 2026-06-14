package coil.util;

import coil.size.Size;
import coil.size.a;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5860a = new a(null);

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public f(@Nullable g gVar) {
        super(null);
    }

    @Override // coil.util.d
    public boolean allowHardwareMainThread(@NotNull Size size) {
        coil.size.a width = size.getWidth();
        if ((width instanceof a.C0125a ? ((a.C0125a) width).f5820a : Integer.MAX_VALUE) > 100) {
            coil.size.a height = size.getHeight();
            if ((height instanceof a.C0125a ? ((a.C0125a) height).f5820a : Integer.MAX_VALUE) > 100) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.util.d
    public boolean allowHardwareWorkerThread() {
        return c.f5854a.hasAvailableFileDescriptors(null);
    }
}

package coil.decode;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5467c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f5468d = new e(false, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5470b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public e(boolean z10, int i10) {
        this.f5469a = z10;
        this.f5470b = i10;
    }

    public final int getRotationDegrees() {
        return this.f5470b;
    }

    public final boolean isFlipped() {
        return this.f5469a;
    }
}

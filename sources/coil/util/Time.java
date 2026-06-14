package coil.util;

import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class Time {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Time f5847a = new Time();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static oc.a f5848b = Time$provider$1.f5849e;

    /* JADX INFO: renamed from: coil.util.Time$reset$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f5850e = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // oc.a
        @NotNull
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    private Time() {
    }

    public final long currentMillis() {
        return ((Number) f5848b.invoke()).longValue();
    }

    public final void reset() {
        f5848b = AnonymousClass1.f5850e;
    }

    public final void setCurrentMillis(final long j10) {
        f5848b = new oc.a() { // from class: coil.util.Time.setCurrentMillis.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final Long invoke() {
                return Long.valueOf(j10);
            }
        };
    }
}

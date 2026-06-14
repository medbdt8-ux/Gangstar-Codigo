package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionGenerator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f30268f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeProvider f30269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f30270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SessionDetails f30273e;

    /* JADX INFO: renamed from: com.google.firebase.sessions.SessionGenerator$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f30274e = new AnonymousClass1();

        AnonymousClass1() {
            super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        @Override // oc.a
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final SessionGenerator getInstance() {
            Object obj = FirebaseKt.getApp(Firebase.f28461a).get(SessionGenerator.class);
            Intrinsics.checkNotNullExpressionValue(obj, "Firebase.app[SessionGenerator::class.java]");
            return (SessionGenerator) obj;
        }

        private Companion() {
        }
    }

    public SessionGenerator(@NotNull TimeProvider timeProvider, @NotNull oc.a uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f30269a = timeProvider;
        this.f30270b = uuidGenerator;
        this.f30271c = a();
        this.f30272d = -1;
    }

    private final String a() {
        String string = ((UUID) this.f30270b.invoke()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "uuidGenerator().toString()");
        String lowerCase = j.replace$default(string, "-", "", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @NotNull
    public final SessionDetails generateNewSession() {
        int i10 = this.f30272d + 1;
        this.f30272d = i10;
        this.f30273e = new SessionDetails(i10 == 0 ? this.f30271c : a(), this.f30271c, this.f30272d, this.f30269a.currentTimeUs());
        return getCurrentSession();
    }

    @NotNull
    public final SessionDetails getCurrentSession() {
        SessionDetails sessionDetails = this.f30273e;
        if (sessionDetails != null) {
            return sessionDetails;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentSession");
        return null;
    }

    public final boolean getHasGenerateSession() {
        return this.f30273e != null;
    }

    public /* synthetic */ SessionGenerator(TimeProvider timeProvider, oc.a aVar, int i10, l lVar) {
        this(timeProvider, (i10 & 2) != 0 ? AnonymousClass1.f30274e : aVar);
    }
}

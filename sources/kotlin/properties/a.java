package kotlin.properties;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f77955a = new a();

    /* JADX INFO: renamed from: kotlin.properties.a$a, reason: collision with other inner class name */
    public static final class C1067a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f77956b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1067a(T t10, q qVar) {
            super(t10);
            this.f77956b = qVar;
        }

        @Override // kotlin.properties.c
        protected void afterChange(KProperty property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f77956b.invoke(property, obj, obj2);
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f77957b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T t10, q qVar) {
            super(t10);
            this.f77957b = qVar;
        }

        @Override // kotlin.properties.c
        protected boolean beforeChange(KProperty property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            return ((Boolean) this.f77957b.invoke(property, obj, obj2)).booleanValue();
        }
    }

    private a() {
    }

    @NotNull
    public final <T> e notNull() {
        return new kotlin.properties.b();
    }

    @NotNull
    public final <T> e observable(T t10, @NotNull q onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new C1067a(t10, onChange);
    }

    @NotNull
    public final <T> e vetoable(T t10, @NotNull q onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new b(t10, onChange);
    }
}

package io.bidmachine.analytics.internal.o;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.e;
import io.bidmachine.analytics.internal.n.a;
import io.bidmachine.util.ReflectionUtilsKt;
import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc.c;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.n.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0806a f56071j = new C0806a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f56072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f56073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f56074i = "aapp";

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$a, reason: collision with other inner class name */
    public static final class C0806a {
        public /* synthetic */ C0806a(l lVar) {
            this();
        }

        private C0806a() {
        }
    }

    public a(b bVar) {
        this.f56072g = bVar;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56074i;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
        this.f56073h = context;
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a */
    public void b(a.C0805a c0805a) {
        super.b(c0805a);
        if (c0805a.c().size() != 1) {
            throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + c0805a.c().size()).toString());
        }
        ReaderConfig.Rule rule = (ReaderConfig.Rule) b0.first(c0805a.c());
        if (!(rule instanceof ReaderConfig.Rule.GeneralRule)) {
            throw new IllegalStateException("Check failed.");
        }
        b bVar = this.f56072g;
        Integer intOrDefault$default = UtilsKt.toIntOrDefault$default(e.b(((ReaderConfig.Rule.GeneralRule) rule).getPath()), null, 1, null);
        bVar.a(intOrDefault$default != null ? intOrDefault$default.intValue() : 0);
    }

    @Override // io.bidmachine.analytics.internal.n.a
    public Object a(ReaderConfig.Rule rule, c cVar) {
        Context context = this.f56073h;
        if (context != null) {
            Object objFindAndInvokeMethod = ReflectionUtilsKt.findAndInvokeMethod(context.getPackageManager(), e.a("cXVlcnlJbnRlbnRBY3Rpdml0aWVz"), new Class[]{Intent.class, Integer.TYPE}, new Object[]{new Intent(e.a("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLk1BSU4=")), Boxing.boxInt(0)});
            Intrinsics.checkNotNull(objFindAndInvokeMethod, "null cannot be cast to non-null type kotlin.collections.List<android.content.pm.ResolveInfo>");
            List list = (List) objFindAndInvokeMethod;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            ArrayList arrayList2 = new ArrayList(b0.distinct(arrayList));
            this.f56072g.a(arrayList2);
            return String.valueOf(arrayList2.hashCode());
        }
        throw new IllegalArgumentException("Context is null");
    }
}

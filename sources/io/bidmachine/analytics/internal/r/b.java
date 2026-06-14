package io.bidmachine.analytics.internal.r;

import io.bidmachine.analytics.internal.q.a;
import io.bidmachine.analytics.internal.r.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import oc.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f56263a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.f f56264b = kotlin.g.lazy(C0815b.f56269a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kotlin.f f56265c = kotlin.g.lazy(c.f56270a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final kotlin.f f56266d = kotlin.g.lazy(d.f56271a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kotlin.f f56267e = kotlin.g.lazy(a.f56268a);

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f56268a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("YXV0b1JlbmV3aW5n");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.r.b$b, reason: collision with other inner class name */
    static final class C0815b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0815b f56269a = new C0815b();

        C0815b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("cHJvZHVjdElk");
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56270a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("cHVyY2hhc2VUaW1l");
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f56271a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("cXVhbnRpdHk=");
        }
    }

    public static final class e implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(((io.bidmachine.analytics.internal.r.a) obj2).a(), ((io.bidmachine.analytics.internal.r.a) obj).a());
        }
    }

    static final class f extends Lambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f56272a = new f();

        f() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z10) {
            return b.f56263a.a(jSONObject, z10);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    static final class g extends Lambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f56273a = new g();

        g() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z10) {
            return b.f56263a.b(jSONObject, z10);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    private b() {
    }

    public final String c() {
        return (String) f56265c.getValue();
    }

    public final String d() {
        return (String) f56266d.getValue();
    }

    public final String a() {
        return (String) f56267e.getValue();
    }

    public final String b() {
        return (String) f56264b.getValue();
    }

    private final List b(a.C0809a c0809a) {
        return a(c0809a, g.f56273a);
    }

    public final List a(io.bidmachine.analytics.internal.q.a aVar) {
        return b0.sortedWith(b0.plus((Collection) b(aVar.e()), (Iterable) a(aVar.c())), new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List b(JSONObject jSONObject, boolean z10) throws JSONException {
        a.EnumC0814a enumC0814a;
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        if (jSONObject.optBoolean(a(), false)) {
            enumC0814a = a.EnumC0814a.SUBS_AUTO_RENEWABLE;
        } else {
            enumC0814a = a.EnumC0814a.SUBS_NON_AUTO_RENEWABLE;
        }
        io.bidmachine.analytics.internal.r.a aVar = new io.bidmachine.analytics.internal.r.a(string, enumC0814a, date, z10);
        IntRange intRangeUntil = m.until(0, iOptInt);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            ((k0) it).nextInt();
            arrayList.add(io.bidmachine.analytics.internal.r.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }

    private final List a(a.C0809a c0809a) {
        return a(c0809a, f.f56272a);
    }

    private final List a(a.C0809a c0809a, p pVar) {
        Object objM8231constructorimpl;
        Object objM8231constructorimpl2;
        Object objM8231constructorimpl3;
        Object objM8231constructorimpl4;
        List listA = c0809a.a();
        ArrayList<JSONObject> arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            try {
                Result.a aVar = Result.f77513a;
                objM8231constructorimpl4 = Result.m8231constructorimpl(new JSONObject(str));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl4 = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            JSONObject jSONObject = (JSONObject) (Result.m8236isFailureimpl(objM8231constructorimpl4) ? null : objM8231constructorimpl4);
            if (jSONObject != null) {
                arrayList.add(jSONObject);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (JSONObject jSONObject2 : arrayList) {
            try {
                Result.a aVar3 = Result.f77513a;
                objM8231constructorimpl3 = Result.m8231constructorimpl((List) pVar.invoke(jSONObject2, Boolean.TRUE));
            } catch (Throwable th2) {
                Result.a aVar4 = Result.f77513a;
                objM8231constructorimpl3 = Result.m8231constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m8236isFailureimpl(objM8231constructorimpl3)) {
                objM8231constructorimpl3 = null;
            }
            List list = (List) objM8231constructorimpl3;
            if (list != null) {
                arrayList2.add(list);
            }
        }
        List<String> listC = c0809a.c();
        ArrayList<JSONObject> arrayList3 = new ArrayList();
        for (String str2 : listC) {
            try {
                Result.a aVar5 = Result.f77513a;
                objM8231constructorimpl2 = Result.m8231constructorimpl(new JSONObject(str2));
            } catch (Throwable th3) {
                Result.a aVar6 = Result.f77513a;
                objM8231constructorimpl2 = Result.m8231constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m8236isFailureimpl(objM8231constructorimpl2)) {
                objM8231constructorimpl2 = null;
            }
            JSONObject jSONObject3 = (JSONObject) objM8231constructorimpl2;
            if (jSONObject3 != null) {
                arrayList3.add(jSONObject3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (JSONObject jSONObject4 : arrayList3) {
            try {
                Result.a aVar7 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl((List) pVar.invoke(jSONObject4, Boolean.FALSE));
            } catch (Throwable th4) {
                Result.a aVar8 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
                objM8231constructorimpl = null;
            }
            List list2 = (List) objM8231constructorimpl;
            if (list2 != null) {
                arrayList4.add(list2);
            }
        }
        return b0.plus((Collection) b0.flatten(arrayList2), (Iterable) b0.flatten(arrayList4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List a(JSONObject jSONObject, boolean z10) throws JSONException {
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        io.bidmachine.analytics.internal.r.a aVar = new io.bidmachine.analytics.internal.r.a(string, a.EnumC0814a.INAPP_CONSUMABLE, date, z10);
        IntRange intRangeUntil = m.until(0, iOptInt);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            ((k0) it).nextInt();
            arrayList.add(io.bidmachine.analytics.internal.r.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }
}

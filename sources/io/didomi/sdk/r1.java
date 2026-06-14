package io.didomi.sdk;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import io.didomi.sdk.consent.model.DcsBatchSignatureResponse;
import io.didomi.sdk.consent.model.DcsBatchSignatureResponseItem;
import io.didomi.sdk.consent.model.DcsSignatureRequest;
import io.didomi.sdk.consent.model.DcsSignatureResponse;
import io.didomi.sdk.consent.model.DcsUser;
import io.didomi.sdk.events.DcsSignatureErrorEvent;
import io.didomi.sdk.events.DcsSignatureReadyEvent;
import io.didomi.sdk.n;
import io.didomi.sdk.te;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f67447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ja f67448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final rk f67449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final il f67450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final p1 f67451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f67452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final g1 f67453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final z7 f67454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final Gson f67458m;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return r1.this.f67446a.h().getDcsKey();
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            n.a.C0905a c0905aD = r1.this.f67446a.b().a().d();
            return Integer.valueOf(c0905aD != null ? c0905aD.a() : 0);
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
        @Override // oc.a
        @org.jetbrains.annotations.NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke() {
            /*
                r2 = this;
                io.didomi.sdk.r1 r0 = io.didomi.sdk.r1.this
                io.didomi.sdk.n0 r0 = io.didomi.sdk.r1.a(r0)
                io.didomi.sdk.n r0 = r0.b()
                io.didomi.sdk.n$a r0 = r0.a()
                io.didomi.sdk.n$a$a r0 = r0.d()
                if (r0 == 0) goto L1c
                boolean r0 = r0.b()
                r1 = 1
                if (r0 != r1) goto L1c
                goto L1d
            L1c:
                r1 = 0
            L1d:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.r1.c.invoke():java.lang.Boolean");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.dcs.DCSRepository", f = "DCSRepository.kt", i = {0}, l = {88}, m = "save", n = {"this"}, s = {"L$0"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f67468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67469b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f67471d;

        f(jc.c<? super f> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f67469b = obj;
            this.f67471d |= Integer.MIN_VALUE;
            return r1.this.a(this);
        }
    }

    public r1(@NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull ja organizationUserRepository, @NotNull rk tokenRepository, @NotNull il userRepository, @NotNull p1 dcsEncoder, @NotNull SharedPreferences sharedPreferences, @NotNull g1 contextHelper, @NotNull z7 httpRequestHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(dcsEncoder, "dcsEncoder");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        this.f67446a = configurationRepository;
        this.f67447b = eventsRepository;
        this.f67448c = organizationUserRepository;
        this.f67449d = tokenRepository;
        this.f67450e = userRepository;
        this.f67451f = dcsEncoder;
        this.f67452g = sharedPreferences;
        this.f67453h = contextHelper;
        this.f67454i = httpRequestHelper;
        this.f67455j = kotlin.g.lazy(new a());
        this.f67456k = kotlin.g.lazy(new b());
        this.f67457l = kotlin.g.lazy(new c());
        this.f67458m = new Gson();
    }

    private final String b() {
        return (String) this.f67455j.getValue();
    }

    private final int c() {
        return ((Number) this.f67456k.getValue()).intValue();
    }

    @Nullable
    public final String d() {
        String string = this.f67452g.getString(b(), null);
        if (string != null) {
            return kotlin.text.j.trim(string).toString();
        }
        return null;
    }

    public final void e() {
        h();
        this.f67447b.c(new DcsSignatureErrorEvent());
    }

    public final boolean f() {
        return ((Boolean) this.f67457l.getValue()).booleanValue();
    }

    public final boolean g() {
        if (!f()) {
            return false;
        }
        String strD = d();
        return strD == null || !fd.f65735a.b().matches(strD);
    }

    public final void h() {
        this.f67449d.g();
        String strD = d();
        if (strD == null || !fd.f65735a.b().matches(strD)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f67452g.edit();
            String strB = b();
            String strD2 = d();
            editorEdit.putString(strB, strD2 != null ? kotlin.text.j.substringBefore$default(strD2, ".", (String) null, 2, (Object) null) : null);
            editorEdit.apply();
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error while removing DCS signature";
            }
            Log.e(message, e10);
            a();
        }
    }

    public static final class d implements a8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DidomiUserParameters[] f67463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<String, te.a> f67464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ jc.c<e0<? extends Map<String, ? extends te.a>>> f67465d;

        /* JADX WARN: Multi-variable type inference failed */
        d(DidomiUserParameters[] didomiUserParametersArr, Map<String, te.a> map, jc.c<? super e0<? extends Map<String, ? extends te.a>>> cVar) {
            this.f67463b = didomiUserParametersArr;
            this.f67464c = map;
            this.f67465d = cVar;
        }

        @Override // io.didomi.sdk.a8
        public void a(@NotNull JSONObject... jsonObjects) {
            Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
            r1.this.a(this.f67463b, this.f67464c, jsonObjects);
            jc.c<e0<? extends Map<String, ? extends te.a>>> cVar = this.f67465d;
            Result.a aVar = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(this.f67464c)));
        }

        @Override // io.didomi.sdk.a8
        public void a(@Nullable JSONObject jSONObject) {
            Log.e$default("DCS signature error: " + (jSONObject != null ? jSONObject.toString() : null), null, 2, null);
            jc.c<e0<? extends Map<String, ? extends te.a>>> cVar = this.f67465d;
            Result.a aVar = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(this.f67464c)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.didomi.sdk.r1.f
            if (r0 == 0) goto L13
            r0 = r6
            io.didomi.sdk.r1$f r0 = (io.didomi.sdk.r1.f) r0
            int r1 = r0.f67471d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67471d = r1
            goto L18
        L13:
            io.didomi.sdk.r1$f r0 = new io.didomi.sdk.r1$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f67469b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f67471d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f67468a
            io.didomi.sdk.r1 r0 = (io.didomi.sdk.r1) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L71
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            int r6 = r5.c()
            if (r6 != 0) goto L41
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L41:
            io.didomi.sdk.rk r6 = r5.f67449d
            io.didomi.sdk.consent.model.ConsentToken r6 = r6.a()
            io.didomi.sdk.il r2 = r5.f67450e
            java.lang.String r2 = r2.b()
            io.didomi.sdk.consent.model.DidomiConsentToken r6 = io.didomi.sdk.e1.a(r6, r2)
            io.didomi.sdk.p1 r2 = r5.f67451f
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r6 = r4.toJson(r6)
            java.lang.String r4 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            int r4 = r5.c()
            r0.f67468a = r5
            r0.f67471d = r3
            java.lang.Object r6 = r2.a(r6, r4, r0)
            if (r6 != r1) goto L70
            return r1
        L70:
            r0 = r5
        L71:
            io.didomi.sdk.e0 r6 = (io.didomi.sdk.e0) r6
            boolean r1 = r6.c()
            if (r1 == 0) goto L8f
            java.lang.Throwable r0 = r6.a()
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L85
            java.lang.String r0 = "Unknown error from DCS encoder"
        L85:
            java.lang.Throwable r6 = r6.a()
            io.didomi.sdk.Log.e(r0, r6)
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L8f:
            android.content.SharedPreferences r1 = r0.f67452g     // Catch: java.lang.Exception -> La6
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = r0.b()     // Catch: java.lang.Exception -> La6
            java.lang.Object r6 = r6.b()     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> La6
            r1.putString(r2, r6)     // Catch: java.lang.Exception -> La6
            r1.apply()     // Catch: java.lang.Exception -> La6
            goto Lb5
        La6:
            r6 = move-exception
            java.lang.String r1 = r6.getMessage()
            if (r1 != 0) goto Laf
            java.lang.String r1 = "Unknown error while saving DCS"
        Laf:
            io.didomi.sdk.Log.e(r1, r6)
            r0.a()
        Lb5:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.r1.a(jc.c):java.lang.Object");
    }

    public static final class e implements a8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<te.a> f67466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r1 f67467b;

        e(Ref$ObjectRef<te.a> ref$ObjectRef, r1 r1Var) {
            this.f67466a = ref$ObjectRef;
            this.f67467b = r1Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.didomi.sdk.a8
        public void a(@NotNull JSONObject... jsonObjects) {
            Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
            this.f67466a.element = this.f67467b.a((JSONObject[]) Arrays.copyOf(jsonObjects, jsonObjects.length)) ? te.a.f67868f : te.a.f67865c;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, io.didomi.sdk.te$a] */
        @Override // io.didomi.sdk.a8
        public void a(@Nullable JSONObject jSONObject) {
            Log.e$default("DCS signature error: " + (jSONObject != null ? jSONObject.toString() : null), null, 2, null);
            this.f67467b.e();
            this.f67466a.element = te.a.f67864b;
        }
    }

    public final boolean a(@NotNull JSONObject... jsonObjects) {
        JSONObject jSONObject;
        DcsSignatureResponse dcsSignatureResponse;
        Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
        int length = jsonObjects.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                jSONObject = null;
                break;
            }
            jSONObject = jsonObjects[i10];
            if (!Intrinsics.areEqual(jSONObject.optString("dcs"), d())) {
                i10++;
            }
        }
        try {
            dcsSignatureResponse = (DcsSignatureResponse) new Gson().fromJson(String.valueOf(jSONObject), DcsSignatureResponse.class);
        } catch (Exception e10) {
            Log.e("Error parsing DCS response from " + kotlin.collections.n.joinToString$default(jsonObjects, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (oc.l) null, 62, (Object) null), e10);
            dcsSignatureResponse = null;
        }
        if (dcsSignatureResponse != null && dcsSignatureResponse.isValid()) {
            try {
                SharedPreferences.Editor editorEdit = this.f67452g.edit();
                editorEdit.putString(b(), dcsSignatureResponse.getString() + "." + dcsSignatureResponse.getUser() + "~" + dcsSignatureResponse.getSignature());
                editorEdit.apply();
                UserAuthParams userAuthParamsC = this.f67448c.c();
                if (userAuthParamsC != null) {
                    this.f67449d.b(userAuthParamsC);
                } else {
                    Log.e$default("No DCS user found while updating DCS with " + dcsSignatureResponse, null, 2, null);
                }
                this.f67447b.c(new DcsSignatureReadyEvent());
                return true;
            } catch (Exception e11) {
                String message = e11.getMessage();
                if (message == null) {
                    message = "Unknown error while updating DCS with " + dcsSignatureResponse;
                }
                Log.e(message, e11);
                a();
                e();
                return false;
            }
        }
        Log.e$default("Invalid DCS response from " + kotlin.collections.n.joinToString$default(jsonObjects, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (oc.l) null, 62, (Object) null), null, 2, null);
        e();
        return false;
    }

    private final void a() {
        try {
            SharedPreferences.Editor editorEdit = this.f67452g.edit();
            editorEdit.remove(b());
            editorEdit.apply();
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error while clearing DCS";
            }
            Log.e(message, e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.didomi.sdk.te$a] */
    @NotNull
    public final te.a a(@NotNull String dcsValue, @NotNull DcsUser user) {
        Intrinsics.checkNotNullParameter(dcsValue, "dcsValue");
        Intrinsics.checkNotNullParameter(user, "user");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = te.a.f67867e;
        DcsSignatureRequest dcsSignatureRequest = new DcsSignatureRequest(dcsValue, user, new DcsSignatureRequest.a(this.f67453h.b(), this.f67446a.a(), this.f67453h.d()));
        e eVar = new e(ref$ObjectRef, this);
        z7 z7Var = this.f67454i;
        String str = this.f67453h.a() + "sign";
        String json = this.f67458m.toJson(dcsSignatureRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        z7.a(z7Var, str, json, eVar, 0, 8, null);
        return (te.a) ref$ObjectRef.element;
    }

    @Nullable
    public final String a(@NotNull UserAuth user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String strA = yk.a(user);
        return this.f67452g.getString(b() + strA, null);
    }

    @Nullable
    public final Object a(@NotNull DidomiUserParameters[] didomiUserParametersArr, @NotNull jc.c<? super e0<? extends Map<String, ? extends te.a>>> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        io.didomi.sdk.consent.model.a aVar = new io.didomi.sdk.consent.model.a(new DcsSignatureRequest.a(this.f67453h.b(), this.f67446a.a(), this.f67453h.d()), a(didomiUserParametersArr, linkedHashMap));
        d dVar = new d(didomiUserParametersArr, linkedHashMap, eVar);
        z7 z7Var = this.f67454i;
        String str = this.f67453h.a() + "batch-sign";
        String json = this.f67458m.toJson(aVar);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        z7.a(z7Var, str, json, dVar, 0, 8, null);
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    public final void a(@NotNull DidomiUserParameters[] users, @NotNull Map<String, te.a> statuses, @NotNull JSONObject[] jsonObjects) {
        JSONObject jSONObject;
        DcsBatchSignatureResponse dcsBatchSignatureResponse;
        DidomiUserParameters didomiUserParameters;
        UserAuth userAuth;
        te.a aVar;
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(statuses, "statuses");
        Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
        int length = jsonObjects.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                jSONObject = null;
                break;
            } else {
                jSONObject = jsonObjects[i10];
                if (!jSONObject.has("data")) {
                    i10++;
                }
            }
        }
        try {
            dcsBatchSignatureResponse = (DcsBatchSignatureResponse) new Gson().fromJson(String.valueOf(jSONObject), DcsBatchSignatureResponse.class);
        } catch (Exception e10) {
            Log.e("Error parsing DCS response from " + jSONObject, e10);
            Iterator<T> it = statuses.keySet().iterator();
            while (it.hasNext()) {
                statuses.put((String) it.next(), te.a.f67864b);
            }
            dcsBatchSignatureResponse = null;
        }
        if (dcsBatchSignatureResponse != null && dcsBatchSignatureResponse.isValid()) {
            List<DcsBatchSignatureResponseItem> data = dcsBatchSignatureResponse.getData();
            if (data != null) {
                for (DcsBatchSignatureResponseItem dcsBatchSignatureResponseItem : data) {
                    int length2 = users.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            didomiUserParameters = null;
                            break;
                        }
                        didomiUserParameters = users[i11];
                        UserAuthParams dcsUserAuth = didomiUserParameters.getDcsUserAuth();
                        if (Intrinsics.areEqual(dcsUserAuth != null ? dcsUserAuth.getId() : null, dcsBatchSignatureResponseItem.getRequestUserId())) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (didomiUserParameters != null && (userAuth = didomiUserParameters.getUserAuth()) != null) {
                        String str = b() + yk.a(userAuth);
                        String id2 = userAuth.getId();
                        if (!Intrinsics.areEqual(this.f67452g.getString(str, null), dcsBatchSignatureResponseItem.getString())) {
                            Log.e$default("Invalid DCS value for user " + userAuth.getId(), null, 2, null);
                            aVar = te.a.f67865c;
                        } else {
                            SharedPreferences.Editor editorEdit = this.f67452g.edit();
                            editorEdit.putString(str, dcsBatchSignatureResponseItem.getString() + "." + dcsBatchSignatureResponseItem.getUser() + "~" + dcsBatchSignatureResponseItem.getSignature());
                            editorEdit.apply();
                            aVar = te.a.f67868f;
                        }
                        statuses.put(id2, aVar);
                    }
                }
                return;
            }
            return;
        }
        Log.e$default("Invalid DCS response from " + jSONObject, null, 2, null);
        Iterator<T> it2 = statuses.keySet().iterator();
        while (it2.hasNext()) {
            statuses.put((String) it2.next(), te.a.f67864b);
        }
    }

    private final List<e2> a(DidomiUserParameters[] didomiUserParametersArr, Map<String, te.a> map) {
        ArrayList arrayList = new ArrayList();
        for (DidomiUserParameters didomiUserParameters : didomiUserParametersArr) {
            UserAuthParams dcsUserAuth = didomiUserParameters.getDcsUserAuth();
            e2 e2Var = null;
            if (dcsUserAuth == null) {
                map.put(didomiUserParameters.getUserAuth().getId(), te.a.f67866d);
            } else {
                String strA = a(didomiUserParameters.getUserAuth());
                if (strA != null && !fd.f65735a.b().matches(strA)) {
                    map.put(didomiUserParameters.getUserAuth().getId(), te.a.f67864b);
                    e2Var = new e2(strA, zk.a(dcsUserAuth));
                } else {
                    map.put(didomiUserParameters.getUserAuth().getId(), te.a.f67867e);
                }
            }
            if (e2Var != null) {
                arrayList.add(e2Var);
            }
        }
        return arrayList;
    }
}

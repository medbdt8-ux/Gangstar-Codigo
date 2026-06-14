package io.odeeo.internal.a2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.singular.sdk.internal.Constants;
import io.odeeo.internal.a2.d;
import io.odeeo.internal.k2.t;
import io.odeeo.sdk.OdeeoSDK;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f70338d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.a2.a f70339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final WeakReference<Context> f70340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f70341c;

    public static final class a {
        public a() {
        }

        public final synchronized void a(Context context, io.odeeo.internal.a2.a aVar) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("io.sdk.settings.identifier", 0).edit();
            editorEdit.putBoolean("privacy.limit.ad.tracking", aVar.isDoNotTrack());
            editorEdit.putString("privacy.identifier.ifa", aVar.getAdvertiserIdentifier());
            editorEdit.putString("privacy.identifier.odeeo.sdk", aVar.getOdeeoSDKIdentifier());
            editorEdit.apply();
        }

        public final synchronized void clearStorage(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("io.sdk.settings.identifier", 0).edit();
            editorEdit.remove("privacy.limit.ad.tracking");
            editorEdit.remove("privacy.identifier.ifa");
            editorEdit.remove("privacy.identifier.odeeo.sdk");
            editorEdit.remove("privacy.identifier.time");
            editorEdit.apply();
        }

        @Nullable
        public final synchronized io.odeeo.internal.a2.a readIdFromStorage(@NotNull Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences("io.sdk.settings.identifier", 0);
                String string = sharedPreferences.getString("privacy.identifier.ifa", "");
                String string2 = sharedPreferences.getString("privacy.identifier.odeeo.sdk", "");
                boolean z10 = sharedPreferences.getBoolean("privacy.limit.ad.tracking", false);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    Intrinsics.checkNotNull(string);
                    Intrinsics.checkNotNull(string2);
                    return new io.odeeo.internal.a2.a(string, string2, z10);
                }
            } catch (ClassCastException unused) {
                io.odeeo.internal.w1.b.f76269a.d("Cannot read identifier from shared preferences");
            }
            return null;
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.privacy.OdeeoSDKIdentifier$performRefreshAdvertisingInfo$2", f = "OdeeoSDKIdentifier.kt", i = {0}, l = {TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER}, m = "invokeSuspend", n = {"oldInfo"}, s = {"L$0"})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f70342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f70343b;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return e.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            io.odeeo.internal.a2.a aVar;
            io.odeeo.internal.a2.a aVarA;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f70343b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.odeeo.internal.a2.a aVar2 = e.this.f70339a;
                d dVar = d.f70333a;
                Context context = (Context) e.this.f70340b.get();
                this.f70342a = aVar2;
                this.f70343b = 1;
                Object objFetchAdvertisingInfoSync = dVar.fetchAdvertisingInfoSync(context, this);
                if (objFetchAdvertisingInfoSync == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
                obj = objFetchAdvertisingInfoSync;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (io.odeeo.internal.a2.a) this.f70342a;
                ResultKt.throwOnFailure(obj);
            }
            d.a aVar3 = (d.a) obj;
            if (aVar3 == null || TextUtils.isEmpty(aVar3.getAdvertisingId())) {
                e eVar = e.this;
                aVarA = eVar.a((Context) eVar.f70340b.get());
            } else {
                aVarA = new io.odeeo.internal.a2.a(aVar3.getAdvertisingId(), aVar.getOdeeoSDKIdentifier(), aVar3.getLimitAdTracking());
            }
            if (aVarA != null) {
                e.this.a(aVarA.getAdvertiserIdentifier(), aVar.getOdeeoSDKIdentifier(), aVarA.isDoNotTrack());
            } else {
                e eVar2 = e.this;
                eVar2.setAdvertisingInfo(eVar2.f70339a);
            }
            e.this.f70341c = false;
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.privacy.OdeeoSDKIdentifier$refreshAdvertisingInfo$1", f = "OdeeoSDKIdentifier.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70345a;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return e.this.new c(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f70345a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = e.this;
                this.f70345a = 1;
                if (eVar.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public e(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        t.f72922a.checkNotNull(appContext);
        WeakReference<Context> weakReference = new WeakReference<>(appContext);
        this.f70340b = weakReference;
        a aVar = f70338d;
        Context context = weakReference.get();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullExpressionValue(context, "mAppContext.get()!!");
        io.odeeo.internal.a2.a idFromStorage = aVar.readIdFromStorage(context);
        this.f70339a = idFromStorage == null ? io.odeeo.internal.a2.a.f70297d.generateFreshAdvertisingId() : idFromStorage;
        a();
    }

    public final void a() {
        if (this.f70341c) {
            return;
        }
        this.f70341c = true;
        BuildersKt__Builders_commonKt.launch$default(OdeeoSDK.INSTANCE.getScope$odeeoSdk_release(), null, null, new c(null), 3, null);
    }

    @NotNull
    public final io.odeeo.internal.a2.a getAdvertisingInfo() {
        io.odeeo.internal.a2.a aVar = this.f70339a;
        a();
        return aVar;
    }

    public final void setAdvertisingInfo(@NotNull io.odeeo.internal.a2.a newId) {
        Intrinsics.checkNotNullParameter(newId, "newId");
        this.f70339a = newId;
        a aVar = f70338d;
        Context context = this.f70340b.get();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullExpressionValue(context, "mAppContext.get()!!");
        aVar.a(context, this.f70339a);
    }

    public final void a(String str, String str2, boolean z10) {
        setAdvertisingInfo(new io.odeeo.internal.a2.a(str, str2, z10));
    }

    public final io.odeeo.internal.a2.a a(Context context) {
        Intrinsics.checkNotNull(context);
        ContentResolver contentResolver = context.getContentResolver();
        int i10 = Settings.Secure.getInt(contentResolver, Constants.AMAZON_LIMIT_AD_TRACKING, -1);
        String advertisingId = Settings.Secure.getString(contentResolver, Constants.AMAZON_ADVERTISING_ID);
        if (i10 == -1 || TextUtils.isEmpty(advertisingId)) {
            return null;
        }
        boolean z10 = i10 != 0;
        io.odeeo.internal.a2.a aVar = this.f70339a;
        Intrinsics.checkNotNullExpressionValue(advertisingId, "advertisingId");
        return new io.odeeo.internal.a2.a(advertisingId, aVar.getOdeeoSDKIdentifier(), z10);
    }

    public final Object a(jc.c<? super m> cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new b(null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }
}

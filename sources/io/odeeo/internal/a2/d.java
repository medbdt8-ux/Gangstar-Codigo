package io.odeeo.internal.a2;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.C3411b4;
import java.lang.reflect.Method;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f70333a = new d();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f70334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f70335b;

        public a(@NotNull String advertisingId, boolean z10) {
            Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
            this.f70334a = advertisingId;
            this.f70335b = z10;
        }

        @NotNull
        public final String getAdvertisingId() {
            return this.f70334a;
        }

        public final boolean getLimitAdTracking() {
            return this.f70335b;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.privacy.GoogleAdIdHelper$fetchAdvertisingInfoSync$2", f = "GoogleAdIdHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f70337b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f70337b = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new b(this.f70337b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f70336a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.f70337b == null) {
                return null;
            }
            try {
                Object objInvoke = d.f70333a.getAdInfoDeclaredMethod$odeeoSdk_release().invoke(null, this.f70337b);
                Object objInvoke2 = objInvoke.getClass().getDeclaredMethod("getId", null).invoke(objInvoke, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                String str = (String) objInvoke2;
                Object objInvoke3 = objInvoke.getClass().getDeclaredMethod(C3411b4.j.M, null).invoke(objInvoke, null);
                if (objInvoke3 != null) {
                    return new a(str, ((Boolean) objInvoke3).booleanValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            } catch (Exception e10) {
                io.odeeo.internal.w1.b.f76269a.d("Unable to obtain Google AdvertisingIdClient.Info via reflection.", e10);
                return null;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super a> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @Nullable
    public final Object fetchAdvertisingInfoSync(@Nullable Context context, @NotNull jc.c<? super a> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new b(context, null), cVar);
    }

    public final Method getAdInfoDeclaredMethod$odeeoSdk_release() {
        int i10 = AdvertisingIdClient.f25664a;
        return AdvertisingIdClient.class.getDeclaredMethod("getAdvertisingIdInfo", Context.class);
    }
}

package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.ads.UnityAds;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Vf implements Tf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Vf f35926a = new Vf();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final kotlin.f f35927b = kotlin.g.lazy(a.f35928a);

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35928a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            try {
                UnityAds unityAds = UnityAds.INSTANCE;
                Object objInvoke = UnityAds.class.getMethod("getVersion", null).invoke(null, null);
                if (objInvoke instanceof String) {
                    return (String) objInvoke;
                }
                return null;
            } catch (Throwable th) {
                C3633o4.d().a(th);
                IronLog.INTERNAL.warning(th.getMessage());
                return null;
            }
        }
    }

    private Vf() {
    }

    @Override // com.ironsource.Tf
    @Nullable
    public String a() {
        return (String) f35927b.getValue();
    }
}

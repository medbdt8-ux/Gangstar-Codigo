package com.ironsource;

import com.ironsource.C3695s;
import com.ironsource.InterfaceC3670q7;
import com.unity3d.mediation.LevelPlay;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3713t0 implements K3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3724tb f39459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Map<LevelPlay.AdFormat, C3695s> f39460b;

    public C3713t0(@NotNull C3724tb tools, @NotNull Map<LevelPlay.AdFormat, C3695s> adFormatsConfigurations) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(adFormatsConfigurations, "adFormatsConfigurations");
        this.f39459a = tools;
        this.f39460b = adFormatsConfigurations;
    }

    private final void b(InterfaceC3670q7.a aVar, String str, C3695s.d dVar) throws JSONException {
        Xc xcE = dVar.e();
        if (xcE != null) {
            N3 n32 = N3.Pacing;
            a(aVar.a(str, n32, new E3(xcE.a(), xcE.b(), xcE.c())), str, n32);
        }
    }

    @Override // com.ironsource.K3
    public void a(@NotNull InterfaceC3670q7.a cappingService) {
        Intrinsics.checkNotNullParameter(cappingService, "cappingService");
        Iterator<Map.Entry<LevelPlay.AdFormat, C3695s>> it = this.f39460b.entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, C3695s.d> entry : it.next().getValue().a().entrySet()) {
                String key = entry.getKey();
                C3695s.d value = entry.getValue();
                a(cappingService, key, value);
                b(cappingService, key, value);
            }
        }
    }

    private final void a(InterfaceC3670q7.a aVar, String str, C3695s.d dVar) throws JSONException {
        H3 h3B = dVar.b();
        if (h3B != null) {
            N3 n32 = N3.ShowCount;
            a(aVar.a(str, n32, new E3(h3B.a(), h3B.b(), h3B.c())), str, n32);
        }
    }

    private final void a(Object obj, String str, N3 n32) throws JSONException {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        if (thM8234exceptionOrNullimpl != null) {
            this.f39459a.a(str, new I3().a(n32), thM8234exceptionOrNullimpl.getMessage());
        }
    }
}

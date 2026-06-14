package com.ironsource;

import com.ironsource.C3695s;
import com.ironsource.P7;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class Bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3724tb f34464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Map<String, C3695s.d> f34465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Map<String, C3695s.d> f34466c;

    public Bd(@NotNull C3724tb tools, @Nullable Map<String, C3695s.d> map, @Nullable Map<String, C3695s.d> map2) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.f34464a = tools;
        this.f34465b = map;
        this.f34466c = map2;
    }

    private final void b(P7.a aVar, String str, String str2, Integer num) throws JSONException {
        Object objA = a(str2, num);
        if (Result.m8237isSuccessimpl(objA)) {
            Intrinsics.checkNotNull(str2);
            Intrinsics.checkNotNull(num);
            aVar.a(str, str2, num.intValue());
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
        if (thM8234exceptionOrNullimpl != null) {
            this.f34464a.b(str, 3004, thM8234exceptionOrNullimpl.getMessage());
        }
    }

    public final void a(@NotNull P7.a rewardService) {
        Intrinsics.checkNotNullParameter(rewardService, "rewardService");
        Map<String, C3695s.d> map = this.f34466c;
        if (map != null && (r0 = map.entrySet().iterator()) != null) {
            for (Map.Entry<String, C3695s.d> entry : map.entrySet()) {
                String key = entry.getKey();
                C3828zd c3828zdF = entry.getValue().f();
                if (c3828zdF != null) {
                    b(rewardService, key, c3828zdF.b(), c3828zdF.a());
                }
            }
        }
        Map<String, C3695s.d> map2 = this.f34465b;
        if (map2 == null || (r0 = map2.entrySet().iterator()) == null) {
            return;
        }
        for (Map.Entry<String, C3695s.d> entry2 : map2.entrySet()) {
            String key2 = entry2.getKey();
            C3828zd c3828zdA = entry2.getValue().a();
            if (c3828zdA != null) {
                a(rewardService, key2, c3828zdA.b(), c3828zdA.a());
            }
        }
    }

    private final void a(P7.a aVar, String str, String str2, Integer num) throws JSONException {
        Object objA = a(str2, num);
        if (Result.m8237isSuccessimpl(objA)) {
            Intrinsics.checkNotNull(str2);
            Intrinsics.checkNotNull(num);
            aVar.b(str, str2, num.intValue());
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
        if (thM8234exceptionOrNullimpl != null) {
            this.f34464a.b(str, 3004, thM8234exceptionOrNullimpl.getMessage());
        }
    }

    private final Object a(String str, Integer num) {
        if (str != null && num != null) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(kotlin.m.f77947a);
        }
        Result.a aVar2 = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("name - " + str + " or amount - " + num + " is not provided or invalid")));
    }
}

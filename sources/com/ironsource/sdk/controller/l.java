package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3671q8;
import com.ironsource.InterfaceC3717t4;
import com.ironsource.InterfaceC3734u4;
import com.ironsource.InterfaceC3751v4;
import com.ironsource.Kb;
import com.ironsource.V4;
import com.ironsource.sdk.controller.f;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface l {

    public interface a {
        void a(@NotNull f.a aVar);
    }

    public interface b {
        void a(@NotNull Kb kb2);
    }

    void a();

    void a(Activity activity);

    void a(Context context);

    void a(V4 v42);

    void a(V4 v42, Map<String, String> map, InterfaceC3717t4 interfaceC3717t4);

    void a(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4);

    void a(f.c cVar, @Nullable a aVar);

    void a(String str, InterfaceC3734u4 interfaceC3734u4);

    void a(String str, String str2, V4 v42, InterfaceC3717t4 interfaceC3717t4);

    void a(String str, String str2, V4 v42, InterfaceC3734u4 interfaceC3734u4);

    void a(String str, String str2, V4 v42, InterfaceC3751v4 interfaceC3751v4);

    void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, InterfaceC3717t4 interfaceC3717t4);

    void a(JSONObject jSONObject, InterfaceC3734u4 interfaceC3734u4);

    void a(JSONObject jSONObject, InterfaceC3751v4 interfaceC3751v4);

    boolean a(String str);

    void b();

    void b(Context context);

    void b(V4 v42);

    void b(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4);

    void b(JSONObject jSONObject);

    void e();

    @Deprecated
    void f();

    void g();

    C3671q8.c h();
}

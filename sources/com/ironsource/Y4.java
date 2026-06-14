package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f36156a = "Y4";

    public static JSONObject a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.i(f36156a, "add AID");
                jSONObject.put("deviceIds" + C3411b4.j.f36700d + C3411b4.j.L + C3411b4.j.f36702e, SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.i(f36156a, "add LAT");
                jSONObject.put(C3411b4.j.M, Boolean.parseBoolean(limitAdTracking));
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject);
        d(context, jSONObject);
        c(jSONObject);
        b(context, jSONObject);
        g(context, jSONObject);
        e(context, jSONObject);
        b(jSONObject);
        f(context, jSONObject);
        c(context, jSONObject);
        a(context, jSONObject);
        h(context, jSONObject);
        return jSONObject;
    }

    private static void c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36737y), SDKUtils.encodeString(String.valueOf(Ib.U().i().h())));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void d(Context context, JSONObject jSONObject) {
        try {
            String strB = Y3.b(context);
            String strD = Y3.d(context);
            if (!TextUtils.isEmpty(strD)) {
                jSONObject.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(strD));
            }
            if (!TextUtils.isEmpty(strB) && !strB.equals("none")) {
                jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(strB));
            }
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36734v), Y3.e(context));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.P), Z4.b(context).a(context));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void f(Context context, JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            if (a(C3411b4.j.f36715k0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36715k0), interfaceC3805y7I.C(context));
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(N6.Z0), Ib.U().i().J(context));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void h(Context context, JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            if (a(C3411b4.j.f36721n0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36721n0), interfaceC3805y7I.h(context));
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void c(Context context, JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            if (a(C3411b4.j.f36717l0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36717l0), interfaceC3805y7I.D(context));
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.Y), Ib.U().i().k(context));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public static JSONObject c(Context context) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        Z4 z4B = Z4.b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            String strD = z4B.d();
            if (strD != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(strD));
            }
            String strC = z4B.c();
            if (strC != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(strC));
            }
            String strE = z4B.e();
            if (strE != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36718m), SDKUtils.encodeString(strE));
            }
            String strF = z4B.f();
            if (strF != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36720n), strF.replaceAll("[^0-9/.]", ""));
            }
            String strF2 = z4B.f();
            if (strF2 != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36722o), SDKUtils.encodeString(strF2));
            }
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36724p), String.valueOf(z4B.a()));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36726q), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (z4B.b() != null && z4B.b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36728r), SDKUtils.encodeString(z4B.b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36736x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            if (a(C3411b4.j.f36713j0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36713j0), SDKUtils.encodeString(String.valueOf(interfaceC3805y7I.q(context))));
            }
            String strG = B1.g(context);
            if (!TextUtils.isEmpty(strG)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strG));
            }
            String strValueOf = String.valueOf(interfaceC3805y7I.r());
            if (!TextUtils.isEmpty(strValueOf)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.K), SDKUtils.encodeString(strValueOf));
            }
            String strValueOf2 = String.valueOf(interfaceC3805y7I.p());
            if (!TextUtils.isEmpty(strValueOf2)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.O), SDKUtils.encodeString(strValueOf2));
            }
            jSONObject.put(SDKUtils.encodeString("gpi"), Yc.e(context));
            jSONObject.put("mcc", X3.b(context));
            jSONObject.put("mnc", X3.c(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.S), X3.f(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.R), SDKUtils.encodeString(X3.g(context)));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.V), B1.f(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.X), B1.d(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.W), SDKUtils.encodeString(B1.b(context)));
            jSONObject.put(SDKUtils.encodeString("stid"), Yc.d(context));
            String strE2 = B1.e(context);
            if (!TextUtils.isEmpty(strE2)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36699c0), SDKUtils.encodeString(strE2));
            }
            jSONObject.put(C3411b4.j.f36701d0, SDKUtils.encodeString(String.valueOf(interfaceC3805y7I.a())));
            jSONObject.put(C3411b4.j.f36703e0, SDKUtils.encodeString(String.valueOf(interfaceC3805y7I.m())));
            String strG2 = interfaceC3805y7I.G(context);
            if (!TextUtils.isEmpty(strG2)) {
                jSONObject.put("icc", strG2);
            }
            String strD2 = interfaceC3805y7I.d();
            if (!TextUtils.isEmpty(strD2)) {
                jSONObject.put("tz", SDKUtils.encodeString(strD2));
            }
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            jSONObject.put(str, SDKUtils.encodeString(str2));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void b(JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            if (a(C3411b4.j.f36711i0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36711i0), interfaceC3805y7I.j());
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static boolean a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }

    private static void a(JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            a(jSONObject, C3411b4.j.H, String.valueOf(interfaceC3805y7I.k()));
            a(jSONObject, C3411b4.j.I, String.valueOf(interfaceC3805y7I.c()));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private static void a(Context context, JSONObject jSONObject) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        try {
            if (a(C3411b4.j.f36719m0)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36719m0), interfaceC3805y7I.e(context));
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }
}

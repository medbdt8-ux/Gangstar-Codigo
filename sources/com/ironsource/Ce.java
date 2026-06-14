package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.internal.AnalyticsEvents;
import com.ironsource.Ee;
import com.ironsource.InterfaceC3516h7;
import com.ironsource.InterfaceC3677qe;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Ce {
    private final InterfaceC3677qe b(Context context, C3761ve c3761ve, C3590le c3590le) throws Throwable {
        InterfaceC3677qe interfaceC3677qeA = a(context, c3761ve, c3590le);
        if (!(interfaceC3677qeA instanceof InterfaceC3677qe.a)) {
            return interfaceC3677qeA;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
        Ee eeA = c3761ve.a(context, c3590le.d());
        if (eeA == null || !eeA.q()) {
            return interfaceC3677qeA;
        }
        InterfaceC3677qe.b bVar = new InterfaceC3677qe.b(new C3607me(eeA));
        IronSourceError ironSourceErrorBuildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(c3590le.d(), c3590le.f());
        IronSourceLoggerManager.getLogger().log(ironSourceTag, ironSourceErrorBuildUsingCachedConfigurationError + ": " + bVar.b(), 1);
        c3761ve.g();
        return bVar;
    }

    public final void a(@NotNull Context context, @NotNull C3590le request, @NotNull C3761ve tools, @NotNull InterfaceC3556je listener) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strF = request.f();
        if (strF == null) {
            strF = "";
        }
        tools.a("userId", strF);
        tools.a("appKey", request.d());
        tools.c().i(request.f());
        tools.a();
        InterfaceC3677qe interfaceC3677qeB = b(context, tools, request);
        if (interfaceC3677qeB instanceof InterfaceC3677qe.b) {
            listener.a(new C3455de(((InterfaceC3677qe.b) interfaceC3677qeB).b()));
        } else if (interfaceC3677qeB instanceof InterfaceC3677qe.a) {
            InterfaceC3677qe.a aVar = (InterfaceC3677qe.a) interfaceC3677qeB;
            tools.a(aVar.d(), aVar.f(), aVar.e());
            listener.a(aVar.d());
        }
    }

    private final InterfaceC3677qe a(Context context, C3761ve c3761ve, C3590le c3590le) throws Throwable {
        C3489fe c3489fe;
        try {
            String strA = c3761ve.a(context);
            if (TextUtils.isEmpty(strA)) {
                strA = c3761ve.b(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = strA;
            C3417ba c3417baD = c3761ve.d();
            String strA2 = Ge.a(context, c3590le.d(), c3590le.f(), str, null, true, c3417baD != null ? c3417baD.f() : null, false);
            String string = C3450d9.a().toString();
            Intrinsics.checkNotNullExpressionValue(string, "createRequestData().toString()");
            InterfaceC3516h7 serverResponse = C3482f7.a(strA2, string);
            if (serverResponse instanceof InterfaceC3516h7.a) {
                IronLog.INTERNAL.warning("HTTP init request failed: " + ((InterfaceC3516h7.a) serverResponse).a());
                Intrinsics.checkNotNullExpressionValue(serverResponse, "serverResponse");
                return new InterfaceC3677qe.a(a((InterfaceC3516h7.a) serverResponse), strA2, string);
            }
            if (serverResponse instanceof InterfaceC3516h7.b) {
                String strD = ((InterfaceC3516h7.b) serverResponse).d();
                if (c3761ve.e()) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("encrypt");
                    JSONObject jSONObject = new JSONObject(strD);
                    String encryptedResponse = jSONObject.optString(Ee.f34789n);
                    if (TextUtils.isEmpty(encryptedResponse)) {
                        ironLog.warning("encryptedResponse is empty - return null");
                        return new InterfaceC3677qe.a(new C3489fe(2100, C3540ie.f37411h), strA2, string);
                    }
                    boolean zOptBoolean = jSONObject.optBoolean("compression", false);
                    Intrinsics.checkNotNullExpressionValue(encryptedResponse, "encryptedResponse");
                    strD = a(encryptedResponse, zOptBoolean);
                    if (TextUtils.isEmpty(strD)) {
                        ironLog.warning("encoded response invalid - return null");
                        c3761ve.f();
                        return new InterfaceC3677qe.a(new C3489fe(C3489fe.f37156f, C3540ie.f37410g), strA2, string);
                    }
                }
                Ee ee = new Ee(context, c3590le.d(), c3590le.f(), strD);
                ee.a(Ee.a.SERVER);
                if (!ee.q()) {
                    IronLog.INTERNAL.warning("response invalid - return null");
                    String strE = ee.e();
                    if (strE == null) {
                        strE = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                    }
                    return new InterfaceC3677qe.a(new C3489fe(C3489fe.f37155e, strE), strA2, string);
                }
                return new InterfaceC3677qe.b(new C3607me(ee));
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.warning("exception = " + e10);
            if (e10 instanceof JSONException) {
                c3489fe = new C3489fe(C3489fe.f37155e, "serverResponseIsNotValid");
            } else {
                c3489fe = new C3489fe(510, "internal error");
            }
            return new InterfaceC3677qe.a(c3489fe, null, null, 6, null);
        }
    }

    private final String a(String str, boolean z10) {
        if (z10) {
            String strD = K9.d(C3598m5.b().c(), str);
            Intrinsics.checkNotNullExpressionValue(strD, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
            return strD;
        }
        String strB = K9.b(C3598m5.b().c(), str);
        Intrinsics.checkNotNullExpressionValue(strB, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
        return strB;
    }

    private final C3489fe a(InterfaceC3516h7.a aVar) {
        return new C3489fe(aVar.b() ? C3489fe.f37154d : C3489fe.f37158h, aVar.a());
    }
}

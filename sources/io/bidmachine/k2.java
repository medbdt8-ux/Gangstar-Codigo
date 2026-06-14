package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.N6;
import io.bidmachine.core.UtilsKt;
import io.bidmachine.internal.InstallInfo;
import io.bidmachine.internal.version.VersionMilestone;
import io.bidmachine.protobuf.Extras;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.util.SharedPreferenceUtilsKt;
import io.bidmachine.utils.DeviceUtils;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
abstract class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l7.e f57108a = new l7.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f57109b;

    static Boolean A(Context context) {
        return UtilsKt.convertToBooleanOrNull(Integer.valueOf(SharedPreferenceUtilsKt.optInt(E(context), "is_google_play_instant", -1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kotlin.m B(InstallInfo installInfo, SharedPreferences.Editor editor) {
        SharedPreferenceUtilsKt.putStringOrRemove(editor, "install_referrer_url", installInfo.getInstallReferrerUrl());
        SharedPreferenceUtilsKt.putStringOrRemove(editor, "install_version", installInfo.getInstallVersion());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_referrer_click_sec", installInfo.getInstallReferrerClickSec());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_begin_sec", installInfo.getInstallBeginSec());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_referrer_click_server_sec", installInfo.getInstallReferrerClickServerSec());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_begin_server_sec", installInfo.getInstallBeginServerSec());
        SharedPreferenceUtilsKt.putIntOrRemove(editor, "is_google_play_instant", UtilsKt.convertToIntOrNull(installInfo.isGooglePlayInstant()));
        return kotlin.m.f77947a;
    }

    static String C(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferencesE, "bid_machine_ifv", null);
        if (!TextUtils.isEmpty(strOptStringOrNull)) {
            return strOptStringOrNull;
        }
        String string = UUID.randomUUID().toString();
        SharedPreferenceUtilsKt.putStringOrRemove(sharedPreferencesE, "bid_machine_ifv", string);
        return string;
    }

    static long D(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        long jOptLong = SharedPreferenceUtilsKt.optLong(sharedPreferencesE, "first_app_launch_ms", 0L);
        if (jOptLong != 0) {
            return jOptLong;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferenceUtilsKt.putLongOrRemove(sharedPreferencesE, "first_app_launch_ms", Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }

    static SharedPreferences E(Context context) {
        if (f57109b == null) {
            f57109b = context.getSharedPreferences("BidMachinePref", 0);
        }
        return f57109b;
    }

    private static Long F(SharedPreferences sharedPreferences, String str) {
        long jOptLong = SharedPreferenceUtilsKt.optLong(sharedPreferences, str, -1L);
        if (jOptLong != -1) {
            return Long.valueOf(jOptLong);
        }
        return null;
    }

    static void G(Context context, VersionMilestone versionMilestone) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "current_version_milestone", versionMilestone != null ? f57108a.serialize(versionMilestone).toString() : null);
    }

    static void H(Context context, List list) {
        if (list.isEmpty()) {
            SharedPreferenceUtilsKt.remove(E(context), "history_version_milestone_list");
        } else {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "history_version_milestone_list", f57108a.serialize((List<VersionMilestone>) list).toString());
        }
    }

    static void I(Context context, String str, String str2) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "hw_info_" + str, str2);
    }

    static void J(Context context, final InstallInfo installInfo) {
        SharedPreferenceUtilsKt.edit(E(context), new oc.l() { // from class: io.bidmachine.j2
            @Override // oc.l
            public final Object invoke(Object obj) {
                return k2.B(installInfo, (SharedPreferences.Editor) obj);
            }
        });
    }

    static void K(Context context, long j10) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "sdk_install_time", Long.valueOf(j10));
    }

    static void L(Context context, String str) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), N6.f35389d0, str);
    }

    static void M(Context context, String str) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "ua_device_os", str);
    }

    static void N(Context context, long j10) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "ua_exp", Long.valueOf(j10));
    }

    static void O(Context context, String str, long j10) {
        L(context, str);
        M(context, DeviceUtils.getOsVersion());
        N(context, j10);
    }

    static void P(Context context, long j10) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "current_session_duration", Long.valueOf(j10));
    }

    static void Q(Context context, Extras extras) {
        try {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "init_extras", Base64.encodeToString(extras.toByteArray(), 0));
        } catch (Exception unused) {
        }
    }

    static void R(Context context, InitResponse initResponse, String str) {
        try {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "initData", Base64.encodeToString(initResponse.toByteArray(), 0));
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "init_data_session_id", str);
        } catch (Exception unused) {
        }
    }

    static void S(Context context, long j10) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "last_session_duration", Long.valueOf(j10));
    }

    static void T(Context context, int i10) {
        SharedPreferenceUtilsKt.putIntOrRemove(E(context), "session_count", Integer.valueOf(i10));
    }

    static void b(Context context) {
        S(context, e(context));
    }

    static void c(Context context) {
        SharedPreferenceUtilsKt.clear(E(context));
    }

    static void d(Context context) {
        SharedPreferenceUtilsKt.remove(E(context), "init_extras");
    }

    static long e(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "current_session_duration", 0L);
    }

    static VersionMilestone f(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "current_version_milestone", null);
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            return null;
        }
        try {
            return f57108a.deserialize(new JSONObject(strOptStringOrNull));
        } catch (Throwable unused) {
            return null;
        }
    }

    static List g(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "history_version_milestone_list", null);
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            return Collections.emptyList();
        }
        try {
            return f57108a.deserialize(new JSONArray(strOptStringOrNull));
        } catch (Throwable unused) {
            return Collections.emptyList();
        }
    }

    static String h(Context context, String str) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "hw_info_" + str, null);
    }

    static Extras i(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        try {
            return Extras.parseFrom(Base64.decode(SharedPreferenceUtilsKt.optStringOrNull(sharedPreferencesE, "init_extras", null), 0));
        } catch (Exception unused) {
            SharedPreferenceUtilsKt.remove(sharedPreferencesE, "init_extras");
            return null;
        }
    }

    static InitResponse j(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        try {
            return InitResponse.parseFrom(Base64.decode(sharedPreferencesE.getString("initData", null), 0));
        } catch (Exception unused) {
            SharedPreferenceUtilsKt.remove(sharedPreferencesE, "initData");
            return null;
        }
    }

    static String k(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "init_data_session_id", null);
        return strOptStringOrNull != null ? strOptStringOrNull : "";
    }

    static Long l(Context context) {
        return F(E(context), "install_begin_sec");
    }

    static Long m(Context context) {
        return F(E(context), "install_begin_server_sec");
    }

    static Long n(Context context) {
        return F(E(context), "install_referrer_click_sec");
    }

    static Long o(Context context) {
        return F(E(context), "install_referrer_click_server_sec");
    }

    static String p(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "install_referrer_url", null);
    }

    static String q(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "install_version", null);
    }

    static long r(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "last_session_duration", 0L);
    }

    static long s(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "sdk_install_time", 0L);
    }

    static int t(Context context) {
        return SharedPreferenceUtilsKt.optInt(E(context), "session_count", 0);
    }

    static String u(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), N6.f35389d0, null);
    }

    static String v(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "ua_device_os", null);
    }

    static long w(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "ua_exp", -1L);
    }

    static String x(Context context) {
        String strU = u(context);
        if (TextUtils.isEmpty(strU) || !DeviceUtils.getOsVersion().equals(v(context)) || w(context) <= System.currentTimeMillis()) {
            return null;
        }
        return strU;
    }

    static boolean y(Context context) {
        return E(context).contains("bid_machine_ifv");
    }

    static void z(Context context) {
        T(context, t(context) + 1);
    }
}

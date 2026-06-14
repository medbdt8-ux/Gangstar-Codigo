package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.tapjoy.TJUser;
import com.tapjoy.internal.d2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes8.dex */
public final class TJUser {

    @NotNull
    public static final TJUser INSTANCE = new TJUser();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53149a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f53150b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f53151c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f53152d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static TJSegment f53153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashSet f53154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TJKeyValueStorage f53155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final kotlin.f f53156h;

    static {
        TJKeyValueStorage tJKeyValueStorage;
        TJKeyValueStorage tJKeyValueStorage2;
        TJKeyValueStorage tJKeyValueStorage3;
        String string;
        HashSet hashSet = new HashSet();
        f53154f = hashSet;
        f53156h = kotlin.g.lazy(new oc.a() { // from class: q5.a0
            @Override // oc.a
            public final Object invoke() {
                return TJUser.b();
            }
        });
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage4 = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            f53155g = tJKeyValueStorage4;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            new TJPreferencesMigration(tJKeyValueStorage4, sharedPreferences, kotlin.collections.o0.mapOf(TuplesKt.to("ui", "pref_user_id"), TuplesKt.to("ul", "pref_user_level"), TuplesKt.to("utags", "pref_user_tags")), kotlin.collections.b0.emptyList()).migrateAllKeysIfExists();
            if (f53151c < 0 && tJKeyValueStorage4.contains("pref_max_level")) {
                f53151c = tJKeyValueStorage4.getInt("pref_max_level", -1);
            }
            if (f53153e == null && tJKeyValueStorage4.contains("pref_user_segment")) {
                f53153e = TJSegment.valueOf(tJKeyValueStorage4.getInt("pref_user_segment", TJSegment.UNKNOWN.getValue()));
            }
            String str = f53149a;
            if ((str == null || str.length() == 0) && tJKeyValueStorage4.contains("pref_user_id")) {
                f53149a = tJKeyValueStorage4.getString("pref_user_id", null);
            }
            if (tJKeyValueStorage4.contains("pref_user_level")) {
                f53150b = tJKeyValueStorage4.getInt("pref_user_level", -1);
            }
            if (hashSet.isEmpty() && tJKeyValueStorage4.contains("pref_user_tags") && (string = tJKeyValueStorage4.getString("pref_user_tags", null)) != null && string.length() != 0) {
                try {
                    byte[] bArrDecode = Base64.decode(string, 2);
                    Intrinsics.checkNotNull(bArrDecode);
                    JSONArray jSONArray = new JSONArray(new String(bArrDecode, kotlin.text.c.f78271b));
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        String string2 = jSONArray.getString(i10);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        arrayList.add(string2);
                    }
                    HashSet hashSet2 = f53154f;
                    hashSet2.clear();
                    hashSet2.addAll(kotlin.collections.b0.toList(arrayList));
                } catch (IOException unused) {
                    tJKeyValueStorage4.remove("pref_user_tags");
                } catch (IllegalArgumentException unused2) {
                    tJKeyValueStorage4.remove("pref_user_tags");
                } catch (JSONException unused3) {
                }
            }
            INSTANCE.getClass();
            int i11 = f53151c;
            if (i11 >= -1 && (tJKeyValueStorage3 = f53155g) != null) {
                tJKeyValueStorage3.setValue("pref_max_level", Integer.valueOf(i11));
            }
            TJSegment tJSegment = f53153e;
            if (tJSegment != null) {
                if (tJSegment == TJSegment.UNKNOWN) {
                    TJKeyValueStorage tJKeyValueStorage5 = f53155g;
                    if (tJKeyValueStorage5 != null) {
                        tJKeyValueStorage5.remove("pref_user_segment");
                    }
                } else {
                    TJKeyValueStorage tJKeyValueStorage6 = f53155g;
                    if (tJKeyValueStorage6 != null) {
                        Intrinsics.checkNotNull(tJSegment);
                        tJKeyValueStorage6.setValue("pref_user_segment", Integer.valueOf(tJSegment.getValue()));
                    }
                }
            }
            int i12 = f53150b;
            if (i12 >= -1 && (tJKeyValueStorage2 = f53155g) != null) {
                tJKeyValueStorage2.setValue("pref_user_level", Integer.valueOf(i12));
            }
            String str2 = f53149a;
            if (str2 != null && str2.length() != 0 && (tJKeyValueStorage = f53155g) != null) {
                tJKeyValueStorage.setValue("pref_user_id", f53149a);
            }
            a();
        }
    }

    public static void a() {
        HashSet hashSet = f53154f;
        if (hashSet.isEmpty()) {
            TJKeyValueStorage tJKeyValueStorage = f53155g;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.remove("pref_user_tags");
            }
            hashSet.clear();
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = kotlin.collections.b0.toList(hashSet).iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
        } catch (JSONException unused) {
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(kotlin.text.c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        TJKeyValueStorage tJKeyValueStorage2 = f53155g;
        if (tJKeyValueStorage2 != null) {
            tJKeyValueStorage2.setValue("pref_user_tags", strEncodeToString);
        }
    }

    public static final d2 b() {
        return new d2();
    }

    public static final void c(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDSuccess();
        }
    }

    public static final void d(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure("Failed to set userID");
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, "Failed to set userID");
        }
    }

    public static final void e(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDSuccess();
        }
    }

    public final void checkIfMaxLevelRequired() {
        String string;
        String appVersion = TJAppInfo.INSTANCE.getAppVersion();
        if (appVersion != null && f53151c >= 0) {
            TJKeyValueStorage tJKeyValueStorage = f53155g;
            Integer numValueOf = tJKeyValueStorage != null ? Integer.valueOf(tJKeyValueStorage.getInt("pref_max_level_cache", -1)) : null;
            if (tJKeyValueStorage == null || !tJKeyValueStorage.contains("pref_app_version")) {
                if (tJKeyValueStorage != null) {
                    tJKeyValueStorage.setValue("pref_app_version", appVersion);
                }
                string = appVersion;
            } else {
                string = tJKeyValueStorage.getString("pref_app_version", null);
            }
            if (Intrinsics.areEqual(appVersion, string)) {
                int i10 = f53151c;
                if (numValueOf != null && numValueOf.intValue() == i10) {
                    return;
                }
            }
            if (f53151c <= -1 || appVersion.length() <= 0) {
                return;
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_max_level_cache", Integer.valueOf(f53151c));
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_app_version", appVersion);
            }
            f53152d = f53151c;
        }
    }

    @Nullable
    public final Integer getMaxLevelParam() {
        int i10 = f53152d;
        if (i10 > 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    @Nullable
    public final String getUserID() {
        return f53149a;
    }

    @Nullable
    public final String getUserIdIfNotEmpty() {
        String string;
        String str = f53149a;
        if (str == null || (string = kotlin.text.j.trim(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return f53149a;
    }

    public final int getUserLevel() {
        return f53150b;
    }

    @Nullable
    public final Integer getUserLevelIfNeeded() {
        int i10 = f53150b;
        if (i10 > -1) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    public final int getUserMaxLevel() {
        return f53151c;
    }

    @Nullable
    public final TJSegment getUserSegment() {
        TJSegment tJSegment = f53153e;
        return tJSegment == null ? TJSegment.UNKNOWN : tJSegment;
    }

    @Nullable
    public final Integer getUserSegmentInt() {
        TJSegment tJSegment = f53153e;
        if (tJSegment == null || tJSegment == TJSegment.UNKNOWN) {
            return null;
        }
        return Integer.valueOf(tJSegment.getValue());
    }

    @Nullable
    public final String getUserSegmentString() {
        TJSegment tJSegment = f53153e;
        if (tJSegment == null || tJSegment == TJSegment.UNKNOWN) {
            return null;
        }
        return String.valueOf(tJSegment);
    }

    @NotNull
    public final Set<String> getUserTags() {
        return f53154f;
    }

    public final void setUserId(@Nullable String str) {
        TJKeyValueStorage tJKeyValueStorage;
        if (str == null) {
            f53149a = null;
            TJKeyValueStorage tJKeyValueStorage2 = f53155g;
            if (tJKeyValueStorage2 != null) {
                tJKeyValueStorage2.remove("pref_user_id");
                return;
            }
            return;
        }
        String string = kotlin.text.j.trim(str).toString();
        f53149a = string;
        if (string == null || string.length() == 0 || (tJKeyValueStorage = f53155g) == null) {
            return;
        }
        tJKeyValueStorage.setValue("pref_user_id", f53149a);
    }

    public final void setUserIdRequest(@Nullable String str, @Nullable final TJSetUserIDListener tJSetUserIDListener) {
        Document documentBuildDocument;
        String nodeTrimValue;
        if (str != null && str.length() > 200) {
            setUserId(null);
            TapjoyLog.e(TJUserKt.USER_ID_MAX_LENGTH_ERROR);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.b0
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.b(tJSetUserIDListener);
                }
            });
            return;
        }
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, f53149a)) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.c0
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.c(tJSetUserIDListener);
                }
            });
            return;
        }
        if (str == null || str.length() == 0) {
            setUserId(null);
            TapjoyLog.e("Failed to set userID");
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.f0
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.d(tJSetUserIDListener);
                }
            });
            return;
        }
        setUserId(str);
        TapjoyLog.d("URL parameters: " + TapjoyConnectCore.getInstance().getBaseURLParams());
        TapjoyLog.i("Setting userID to " + str);
        String hostURL = TapjoyConnectCore.getInstance().getHostURL();
        d2 d2Var = (d2) f53156h.getValue();
        String url = hostURL + TapjoyConstants.TJC_USER_ID_URL_PATH;
        Map<String, String> baseURLParams = TapjoyConnectCore.getInstance().getBaseURLParams();
        d2Var.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        String str2 = d2.a(url, d2.a(baseURLParams), null, null, null).f53290b;
        boolean z10 = false;
        if (str2 != null && (documentBuildDocument = TapjoyUtil.buildDocument(str2)) != null && (nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"))) != null && Intrinsics.areEqual(nodeTrimValue, "true")) {
            z10 = true;
        }
        if (!z10 && !kotlin.text.j.equals(hostURL, TapjoyConnectCore.getInstance().getHostURL(), true)) {
            setUserIdRequest(str, tJSetUserIDListener);
            return;
        }
        if (z10) {
            TapjoyLog.i("Set userID is successful");
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.d0
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.e(tJSetUserIDListener);
                }
            });
        } else {
            setUserId(null);
            TapjoyLog.e("Failed to set userID");
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.e0
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.a(tJSetUserIDListener);
                }
            });
        }
    }

    public final void setUserLevel(int i10) {
        TJKeyValueStorage tJKeyValueStorage;
        f53150b = i10;
        if (i10 >= -1 && (tJKeyValueStorage = f53155g) != null) {
            tJKeyValueStorage.setValue("pref_user_level", Integer.valueOf(i10));
        }
    }

    public final void setUserMaxLevel(int i10) {
        TJKeyValueStorage tJKeyValueStorage;
        f53151c = i10;
        if (i10 >= -1 && (tJKeyValueStorage = f53155g) != null) {
            tJKeyValueStorage.setValue("pref_max_level", Integer.valueOf(i10));
        }
    }

    public final void setUserSegment(@Nullable TJSegment tJSegment) {
        f53153e = tJSegment;
        if (tJSegment == null) {
            return;
        }
        if (tJSegment == TJSegment.UNKNOWN) {
            TJKeyValueStorage tJKeyValueStorage = f53155g;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.remove("pref_user_segment");
                return;
            }
            return;
        }
        TJKeyValueStorage tJKeyValueStorage2 = f53155g;
        if (tJKeyValueStorage2 != null) {
            Intrinsics.checkNotNull(tJSegment);
            tJKeyValueStorage2.setValue("pref_user_segment", Integer.valueOf(tJSegment.getValue()));
        }
    }

    public final void setUserTags(@Nullable Set<String> set) {
        HashSet hashSet = new HashSet();
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                String string = kotlin.text.j.trim((String) it.next()).toString();
                if (string.length() > 0 && string.length() <= 200) {
                    hashSet.add(string);
                    hashSet.size();
                }
            }
        }
        HashSet hashSet2 = f53154f;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        a();
    }

    public static final void b(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(TJUserKt.USER_ID_MAX_LENGTH_ERROR);
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, TJUserKt.USER_ID_MAX_LENGTH_ERROR);
        }
    }

    public static final void a(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(TJUserKt.USER_ID_FAILED_ERROR);
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, TJUserKt.USER_ID_FAILED_ERROR);
        }
    }
}

package com.facebook.appevents.integrity;

import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.tapjoy.TJDeviceNetworkKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class MACARuleMatchingManager {

    @Nullable
    private static JSONArray MACARules;
    private static boolean enabled;

    @NotNull
    public static final MACARuleMatchingManager INSTANCE = new MACARuleMatchingManager();

    @NotNull
    private static String[] keys = {NotificationCompat.CATEGORY_EVENT, "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    private MACARuleMatchingManager() {
    }

    public static final void enable() {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            INSTANCE.loadMACARules();
            if (MACARules != null) {
                enabled = true;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    public static final void generateInfo(@NotNull Bundle params, @NotNull String event) {
        String language;
        String country;
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(event, "event");
            params.putString(NotificationCompat.CATEGORY_EVENT, event);
            StringBuilder sb2 = new StringBuilder();
            Utility utility = Utility.INSTANCE;
            Locale locale = utility.getLocale();
            String str = "";
            if (locale == null || (language = locale.getLanguage()) == null) {
                language = "";
            }
            sb2.append(language);
            sb2.append('_');
            Locale locale2 = utility.getLocale();
            if (locale2 == null || (country = locale2.getCountry()) == null) {
                country = "";
            }
            sb2.append(country);
            params.putString("_locale", sb2.toString());
            String versionName = utility.getVersionName();
            if (versionName == null) {
                versionName = "";
            }
            params.putString("_appVersion", versionName);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE);
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            params.putString("_deviceModel", str2);
            params.putString("_nativeAppID", FacebookSdk.getApplicationId());
            String versionName2 = utility.getVersionName();
            if (versionName2 != null) {
                str = versionName2;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", utility.getDeviceTimeZoneName());
            params.putString("_carrier", utility.getCarrierName());
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", utility.getAvailableExternalStorageGB());
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    @Nullable
    public static final String getKey(@NotNull JSONObject logic) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(logic, "logic");
            Iterator<String> itKeys = logic.keys();
            if (itKeys.hasNext()) {
                return itKeys.next();
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    @NotNull
    public static final String getMatchPropertyIDs(@Nullable Bundle bundle) {
        String strOptString;
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = MACARules;
            if (jSONArray == null) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            Integer numValueOf = jSONArray == null ? null : Integer.valueOf(jSONArray.length());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            JSONArray jSONArray2 = MACARules;
            if (jSONArray2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    String strOptString2 = jSONArray2.optString(i10);
                    if (strOptString2 != null) {
                        JSONObject jSONObject = new JSONObject(strOptString2);
                        long jOptLong = jSONObject.optLong("id");
                        if (jOptLong != 0 && (strOptString = jSONObject.optString("rule")) != null && isMatchCCRule(strOptString, bundle)) {
                            arrayList.add(Long.valueOf(jOptLong));
                        }
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(res).toString()");
            return string;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    @Nullable
    public static final ArrayList<String> getStringArrayList(@Nullable JSONArray jSONArray) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class) || jSONArray == null) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    arrayList.add(jSONArray.get(i10).toString());
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    public static final boolean isMatchCCRule(@Nullable String str, @Nullable Bundle bundle) {
        int length;
        if (!CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String key = getKey(jSONObject);
                if (key == null) {
                    return false;
                }
                Object obj = jSONObject.get(key);
                int iHashCode = key.hashCode();
                if (iHashCode != 3555) {
                    if (iHashCode != 96727) {
                        if (iHashCode == 109267 && key.equals("not")) {
                            return !isMatchCCRule(obj.toString(), bundle);
                        }
                    } else if (key.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length2 = jSONArray.length();
                        if (length2 > 0) {
                            int i10 = 0;
                            while (true) {
                                int i11 = i10 + 1;
                                if (!isMatchCCRule(jSONArray.get(i10).toString(), bundle)) {
                                    return false;
                                }
                                if (i11 >= length2) {
                                    break;
                                }
                                i10 = i11;
                            }
                        }
                        return true;
                    }
                } else if (key.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 != null && (length = jSONArray2.length()) > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            if (isMatchCCRule(jSONArray2.get(i12).toString(), bundle)) {
                                return true;
                            }
                            if (i13 >= length) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return stringComparison(key, jSONObject2, bundle);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            }
        }
        return false;
    }

    private final void loadMACARules() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.INSTANCE;
            FetchedAppSettings fetchedAppSettingsQueryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
            if (fetchedAppSettingsQueryAppSettings == null) {
                return;
            }
            MACARules = fetchedAppSettingsQueryAppSettings.getMACARuleMatchingSetting();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    public static final void processParameters(@Nullable Bundle bundle, @NotNull String event) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!enabled || bundle == null) {
                return;
            }
            try {
                generateInfo(bundle, event);
                bundle.putString("_audiencePropertyIds", getMatchPropertyIDs(bundle));
                bundle.putString("cs_maca", "1");
                removeGeneratedInfo(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    public static final void removeGeneratedInfo(@NotNull Bundle params) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            String[] strArr = keys;
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str = strArr[i10];
                i10++;
                params.remove(str);
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0258 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0259 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a5, B:40:0x00aa, B:41:0x00ab, B:42:0x00b0, B:43:0x00b1, B:46:0x00bb, B:49:0x00c8, B:151:0x0259, B:154:0x0261, B:155:0x0265, B:157:0x026b, B:159:0x0273, B:161:0x0282, B:164:0x0291, B:165:0x0296, B:166:0x0297, B:167:0x029c, B:52:0x00d2, B:55:0x00dc, B:57:0x00e2, B:59:0x00ed, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0105, B:64:0x0106, B:173:0x02aa, B:176:0x02b2, B:177:0x02b6, B:179:0x02bc, B:181:0x02c4, B:183:0x02d3, B:186:0x02e2, B:187:0x02e7, B:188:0x02e8, B:189:0x02ed, B:67:0x0110, B:70:0x011a, B:72:0x0120, B:74:0x012b, B:75:0x0138, B:76:0x013d, B:77:0x013e, B:78:0x0143, B:79:0x0144, B:127:0x01f4, B:82:0x014e, B:121:0x01d8, B:85:0x0158, B:112:0x01b2, B:88:0x0162, B:91:0x016c, B:143:0x023a, B:94:0x0176, B:97:0x0180, B:230:0x038e, B:100:0x018a, B:133:0x020a, B:103:0x0194, B:106:0x019e, B:139:0x0226, B:109:0x01a8, B:115:0x01c4, B:118:0x01ce, B:124:0x01ea, B:130:0x0200, B:136:0x021c, B:140:0x0230, B:146:0x024c, B:168:0x029d, B:190:0x02ee, B:193:0x02f8, B:195:0x02fe, B:197:0x0309, B:200:0x0318, B:201:0x031d, B:202:0x031e, B:203:0x0323, B:204:0x0324, B:207:0x032e, B:208:0x0338, B:224:0x0379, B:211:0x0342, B:214:0x034c, B:215:0x035b, B:218:0x0364, B:219:0x036d, B:225:0x0382, B:231:0x0397, B:234:0x03a0, B:236:0x03a6, B:238:0x03b1, B:242:0x03c1, B:243:0x03c6, B:244:0x03c7, B:245:0x03cc, B:20:0x0055), top: B:248:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02bc A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a5, B:40:0x00aa, B:41:0x00ab, B:42:0x00b0, B:43:0x00b1, B:46:0x00bb, B:49:0x00c8, B:151:0x0259, B:154:0x0261, B:155:0x0265, B:157:0x026b, B:159:0x0273, B:161:0x0282, B:164:0x0291, B:165:0x0296, B:166:0x0297, B:167:0x029c, B:52:0x00d2, B:55:0x00dc, B:57:0x00e2, B:59:0x00ed, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0105, B:64:0x0106, B:173:0x02aa, B:176:0x02b2, B:177:0x02b6, B:179:0x02bc, B:181:0x02c4, B:183:0x02d3, B:186:0x02e2, B:187:0x02e7, B:188:0x02e8, B:189:0x02ed, B:67:0x0110, B:70:0x011a, B:72:0x0120, B:74:0x012b, B:75:0x0138, B:76:0x013d, B:77:0x013e, B:78:0x0143, B:79:0x0144, B:127:0x01f4, B:82:0x014e, B:121:0x01d8, B:85:0x0158, B:112:0x01b2, B:88:0x0162, B:91:0x016c, B:143:0x023a, B:94:0x0176, B:97:0x0180, B:230:0x038e, B:100:0x018a, B:133:0x020a, B:103:0x0194, B:106:0x019e, B:139:0x0226, B:109:0x01a8, B:115:0x01c4, B:118:0x01ce, B:124:0x01ea, B:130:0x0200, B:136:0x021c, B:140:0x0230, B:146:0x024c, B:168:0x029d, B:190:0x02ee, B:193:0x02f8, B:195:0x02fe, B:197:0x0309, B:200:0x0318, B:201:0x031d, B:202:0x031e, B:203:0x0323, B:204:0x0324, B:207:0x032e, B:208:0x0338, B:224:0x0379, B:211:0x0342, B:214:0x034c, B:215:0x035b, B:218:0x0364, B:219:0x036d, B:225:0x0382, B:231:0x0397, B:234:0x03a0, B:236:0x03a6, B:238:0x03b1, B:242:0x03c1, B:243:0x03c6, B:244:0x03c7, B:245:0x03cc, B:20:0x0055), top: B:248:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0378 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0379 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a5, B:40:0x00aa, B:41:0x00ab, B:42:0x00b0, B:43:0x00b1, B:46:0x00bb, B:49:0x00c8, B:151:0x0259, B:154:0x0261, B:155:0x0265, B:157:0x026b, B:159:0x0273, B:161:0x0282, B:164:0x0291, B:165:0x0296, B:166:0x0297, B:167:0x029c, B:52:0x00d2, B:55:0x00dc, B:57:0x00e2, B:59:0x00ed, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0105, B:64:0x0106, B:173:0x02aa, B:176:0x02b2, B:177:0x02b6, B:179:0x02bc, B:181:0x02c4, B:183:0x02d3, B:186:0x02e2, B:187:0x02e7, B:188:0x02e8, B:189:0x02ed, B:67:0x0110, B:70:0x011a, B:72:0x0120, B:74:0x012b, B:75:0x0138, B:76:0x013d, B:77:0x013e, B:78:0x0143, B:79:0x0144, B:127:0x01f4, B:82:0x014e, B:121:0x01d8, B:85:0x0158, B:112:0x01b2, B:88:0x0162, B:91:0x016c, B:143:0x023a, B:94:0x0176, B:97:0x0180, B:230:0x038e, B:100:0x018a, B:133:0x020a, B:103:0x0194, B:106:0x019e, B:139:0x0226, B:109:0x01a8, B:115:0x01c4, B:118:0x01ce, B:124:0x01ea, B:130:0x0200, B:136:0x021c, B:140:0x0230, B:146:0x024c, B:168:0x029d, B:190:0x02ee, B:193:0x02f8, B:195:0x02fe, B:197:0x0309, B:200:0x0318, B:201:0x031d, B:202:0x031e, B:203:0x0323, B:204:0x0324, B:207:0x032e, B:208:0x0338, B:224:0x0379, B:211:0x0342, B:214:0x034c, B:215:0x035b, B:218:0x0364, B:219:0x036d, B:225:0x0382, B:231:0x0397, B:234:0x03a0, B:236:0x03a6, B:238:0x03b1, B:242:0x03c1, B:243:0x03c6, B:244:0x03c7, B:245:0x03cc, B:20:0x0055), top: B:248:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x038d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x038e A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a5, B:40:0x00aa, B:41:0x00ab, B:42:0x00b0, B:43:0x00b1, B:46:0x00bb, B:49:0x00c8, B:151:0x0259, B:154:0x0261, B:155:0x0265, B:157:0x026b, B:159:0x0273, B:161:0x0282, B:164:0x0291, B:165:0x0296, B:166:0x0297, B:167:0x029c, B:52:0x00d2, B:55:0x00dc, B:57:0x00e2, B:59:0x00ed, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0105, B:64:0x0106, B:173:0x02aa, B:176:0x02b2, B:177:0x02b6, B:179:0x02bc, B:181:0x02c4, B:183:0x02d3, B:186:0x02e2, B:187:0x02e7, B:188:0x02e8, B:189:0x02ed, B:67:0x0110, B:70:0x011a, B:72:0x0120, B:74:0x012b, B:75:0x0138, B:76:0x013d, B:77:0x013e, B:78:0x0143, B:79:0x0144, B:127:0x01f4, B:82:0x014e, B:121:0x01d8, B:85:0x0158, B:112:0x01b2, B:88:0x0162, B:91:0x016c, B:143:0x023a, B:94:0x0176, B:97:0x0180, B:230:0x038e, B:100:0x018a, B:133:0x020a, B:103:0x0194, B:106:0x019e, B:139:0x0226, B:109:0x01a8, B:115:0x01c4, B:118:0x01ce, B:124:0x01ea, B:130:0x0200, B:136:0x021c, B:140:0x0230, B:146:0x024c, B:168:0x029d, B:190:0x02ee, B:193:0x02f8, B:195:0x02fe, B:197:0x0309, B:200:0x0318, B:201:0x031d, B:202:0x031e, B:203:0x0323, B:204:0x0324, B:207:0x032e, B:208:0x0338, B:224:0x0379, B:211:0x0342, B:214:0x034c, B:215:0x035b, B:218:0x0364, B:219:0x036d, B:225:0x0382, B:231:0x0397, B:234:0x03a0, B:236:0x03a6, B:238:0x03b1, B:242:0x03c1, B:243:0x03c6, B:244:0x03c7, B:245:0x03cc, B:20:0x0055), top: B:248:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:280:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean stringComparison(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull org.json.JSONObject r10, @org.jetbrains.annotations.Nullable android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.MACARuleMatchingManager.stringComparison(java.lang.String, org.json.JSONObject, android.os.Bundle):boolean");
    }
}

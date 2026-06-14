package com.helpshift.util;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.android.gms.ads.AdError;
import com.helpshift.log.HSLogger;
import com.helpshift.user.c;
import com.helpshift.user.t;
import com.ironsource.C3411b4;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import o4.a;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ScheduledExecutorService f31283a;

    private static String a(Object obj, int i10) {
        if (obj == null) {
            return "null (Type: null)";
        }
        if (obj instanceof Map) {
            return "(Type: Map)" + prettyFormatHashMap((Map) obj, i10);
        }
        if (obj instanceof List) {
            return "(Type: List) " + c((List) obj, i10);
        }
        if (obj instanceof String) {
            return "\"" + obj + "\" (Type: String)";
        }
        return obj + " (Type: " + obj.getClass().getSimpleName() + ")";
    }

    private static String b(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        return sb2.toString();
    }

    private static String c(List list, int i10) {
        if (list.isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[\n");
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 > 0) {
                sb2.append(",\n");
            }
            String strA = a(list.get(i11), i10);
            sb2.append(b(i10));
            sb2.append("  ");
            sb2.append(strA);
        }
        sb2.append("\n");
        sb2.append(b(i10 - 1));
        sb2.append(C3411b4.j.f36702e);
        return sb2.toString();
    }

    public static boolean checkValidEmail(String str) {
        if (isEmpty(str)) {
            return false;
        }
        int iLastIndexOf = str.lastIndexOf(64);
        int iLastIndexOf2 = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf2 == -1 || iLastIndexOf2 <= iLastIndexOf + 1) ? false : true;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static String decompressZlib(byte[] bArr) throws Throwable {
        Inflater inflater;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                inflater = new Inflater();
                inflater.setInput(bArr);
                byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (!inflater.finished()) {
                int iInflate = inflater.inflate(bArr2);
                byteArrayOutputStream.write(bArr2, 0, iInflate);
                if (iInflate == 0 && inflater.needsInput()) {
                    break;
                }
            }
            inflater.end();
            String string = byteArrayOutputStream.toString("UTF-8");
            closeQuietly(byteArrayOutputStream);
            return string;
        } catch (Exception e11) {
            e = e11;
            byteArrayOutputStream2 = byteArrayOutputStream;
            HSLogger.e("Utils", "Error decompressing zlib payload: ", e);
            closeQuietly(byteArrayOutputStream2);
            return "";
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            closeQuietly(byteArrayOutputStream2);
            throw th;
        }
    }

    public static void executeWithDelay(Runnable runnable, long j10) {
        try {
            f31283a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error scheduling task with delay", e10);
            runnable.run();
        }
    }

    public static String generateRandomString(int i10) {
        if (i10 <= 0) {
            return "";
        }
        String string = UUID.randomUUID().toString();
        return i10 > string.length() ? string : string.substring(0, i10);
    }

    public static String generateURLStorageKey(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("_");
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        return sb2.toString().replaceAll("[^a-zA-Z0-9]", "_");
    }

    public static <K, V> Map<K, V> getDeepCopy(Map<K, V> map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        try {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                K key = entry.getKey();
                V value = entry.getValue();
                if (value instanceof Map) {
                    map2.put(key, new HashMap((Map) value));
                } else if (value instanceof List) {
                    map2.put(key, new ArrayList((List) value));
                } else {
                    map2.put(key, value);
                }
            }
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in copying map", e10);
        }
        return map2;
    }

    public static JSONObject getJsonObjectFromJwt(a aVar, String str) {
        try {
            return new JSONObject(aVar.decodeBase64(getPayloadFromJwtToken(str)));
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in decoding JWT", e10);
            return null;
        }
    }

    public static String getMaskedString(String str) {
        if (str == null) {
            return "**null**";
        }
        int length = str.length();
        int iCeil = (int) Math.ceil(((double) length) * 0.25d);
        return str.substring(0, iCeil) + "**" + length + "**" + str.substring(length - iCeil, length);
    }

    public static <K, V> V getOrDefault(Map<K, V> map, K k10, V v10) {
        V v11;
        return (isEmpty(map) || (v11 = map.get(k10)) == null) ? v10 : v11;
    }

    public static String getPayloadFromJwtToken(String str) {
        if (isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("\\.");
        return strArrSplit.length != 3 ? "" : strArrSplit[1];
    }

    public static String getResourceCacheDirPath(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("helpshift");
        sb2.append(str3);
        sb2.append("resource_cache");
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String getSHAHash(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in getting SHA hash", e10);
            return "";
        }
    }

    public static String getSignatureFromJwtToken(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("\\.");
        return strArrSplit.length != 3 ? "" : strArrSplit[2];
    }

    public static Map<String, String> getStringMapFromObjectMap(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof List) {
                        value = new JSONArray((Collection) value);
                    }
                    if (value instanceof Map) {
                        value = new JSONObject((Map) value);
                    }
                    map2.put(key, String.valueOf(value));
                }
            }
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in converting object map to string map", e10);
        }
        return map2;
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean isInvalidUserId(String str) {
        String strTrim = isEmpty(str) ? "" : str.trim();
        return isEmpty(strTrim) || "null".equalsIgnoreCase(strTrim) || AdError.UNDEFINED_DOMAIN.equalsIgnoreCase(strTrim) || "unknown".equalsIgnoreCase(strTrim) || "nil".equalsIgnoreCase(strTrim);
    }

    public static boolean isJWTValid(String str, a aVar) {
        if (isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        return strArrSplit.length == 3 && !isEmpty(aVar.decodeBase64(strArrSplit[1]));
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static boolean isToday(long j10) {
        return j10 / SignalManager.TWENTY_FOUR_HOURS_MILLIS == System.currentTimeMillis() / SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public static String join(CharSequence charSequence, Iterable<String> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (String str : iterable) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(charSequence);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static boolean matchUserForNotification(c cVar, a aVar, String str, String str2, String str3) {
        try {
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error matching user", e10);
        }
        if (cVar.isIdentityUser()) {
            String accessToken = ((t) cVar).getAccessToken();
            if (!isEmpty(accessToken) && !isEmpty(str)) {
                return str.equals(new JSONObject(aVar.decodeBase64(accessToken.split("\\.")[1])).optString("a", ""));
            }
            return false;
        }
        Map<String, String> userLoginInfo = cVar.getUserLoginInfo();
        String str4 = userLoginInfo.get("userId");
        String str5 = userLoginInfo.get("userEmail");
        if (isNotEmpty(str4) && str4.equals(str2)) {
            return true;
        }
        return isNotEmpty(str5) && str5.equals(str3);
    }

    public static String prettyFormatHashMap(Map<String, Object> map, int i10) {
        if (isEmpty(map)) {
            return com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            String strB = b(i10);
            sb2.append(strB);
            sb2.append("{\n");
            int size = map.entrySet().size();
            int i11 = 0;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                sb2.append(strB);
                sb2.append("  \"");
                sb2.append(key);
                sb2.append("\": ");
                sb2.append(a(value, i10 + 1));
                i11++;
                if (i11 < size) {
                    sb2.append(",");
                }
                sb2.append("\n");
            }
            sb2.append(strB);
            sb2.append("}");
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in formatting hashmap", e10);
        }
        return sb2.toString();
    }

    public static void removeEmptyKeyValues(Map<String, String> map) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (isEmpty(entry.getValue())) {
                hashSet.add(entry.getKey());
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    public static void removeEmptyValues(Collection<String> collection) {
        try {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                if (isEmpty(it.next())) {
                    it.remove();
                }
            }
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error removing empty items from collection", e10);
        }
    }

    public static <K, V> void removeNullValues(Map<K, V> map) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                if (entry.getValue() == null) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                map.remove(it.next());
            }
        } catch (Exception e10) {
            HSLogger.e("Utils", "Error in removing null values", e10);
        }
    }

    public static void setScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        f31283a = scheduledExecutorService;
    }

    public static boolean validateUserIdEmailForLogin(String str, String str2) {
        if (isEmpty(str) && isEmpty(str2)) {
            HSLogger.e("Utils", "Error logging in the user: userId and userEmail both are empty. userId: " + str + " userEmail: " + str2 + ". SDK will respect previously logged in user.");
            return false;
        }
        if (isNotEmpty(str) && isInvalidUserId(str)) {
            HSLogger.e("Utils", "Invalid userId: " + str + ". SDK will respect previously logged in user.");
            return false;
        }
        if (!isNotEmpty(str2) || checkValidEmail(str2)) {
            return true;
        }
        HSLogger.e("Utils", "Invalid user email: " + str2 + ". SDK will respect previously logged in user.");
        return false;
    }

    public static <K, V> boolean isEmpty(Map<K, V> map) {
        return map == null || map.isEmpty();
    }

    public static <K, V> boolean isNotEmpty(Map<K, V> map) {
        return !isEmpty(map);
    }

    public static <T> boolean isEmpty(List<T> list) {
        return list == null || list.size() == 0;
    }

    public static <T> boolean isNotEmpty(List<T> list) {
        return !isEmpty(list);
    }

    public static <T> boolean isEmpty(Set<T> set) {
        return set == null || set.size() == 0;
    }
}

package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.media3.common.util.j;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Device;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushTheme;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.NotificationActivity;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class SimplifiedAndroidUtils {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Bundle f19543n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static BroadcastReceiver f19546q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f19548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19531b = SUtils.getApplicationContext().getPackageName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f19532c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f19533d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f19534e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f19535f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f19536g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f19537h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f19538i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f19539j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f19540k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static SimplifiedAndroidUtils f19541l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static com.gameloft.android.ANMP.GloftGGHM.PushNotification.a f19542m = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static WeakReference f19544o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String[] f19545p = {"none", "adm", AppMeasurement.FCM_ORIGIN, "fbopns", "hpns"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f19547r = Environment.getExternalStorageDirectory() + "/Android/data/com.gameloft.android.ANMP.GloftGGHM";

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            RemoteImageManager.GetIrisService(SUtils.getApplicationContext());
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SimplifiedAndroidUtils.nativeSendPNData(intent.getStringExtra("get_broadcast_push"));
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SimplifiedAndroidUtils.nativeSendRegistrationData(intent.getStringExtra("get_broadcast_push_reg"));
        }
    }

    public static void AddEndpointRecordToDB(String str, Context context) {
        if (context != null) {
            try {
                if (f19544o == null) {
                    f19544o = new WeakReference((Activity) context);
                }
                AddEndpointRecordToDB(str);
            } catch (Exception unused) {
            }
        }
    }

    private static void AddPNMessageIDToPreferences(String str, String str2) {
        List listGetPNMessageIdForType = GetPNMessageIdForType(str2);
        if (listGetPNMessageIdForType == null) {
            listGetPNMessageIdForType = new ArrayList();
        }
        listGetPNMessageIdForType.add(str);
        Iterator it = listGetPNMessageIdForType.iterator();
        String str3 = "";
        while (it.hasNext()) {
            str3 = str3 + ((String) it.next()) + "|";
        }
        String str4 = "LocalPNType_" + str2;
        SharedPreferences.Editor editorEdit = Prefs.get(SUtils.getApplicationContext()).edit();
        editorEdit.putString(str4, str3);
        editorEdit.apply();
    }

    private static void AddPNRecordToDB(Bundle bundle, String str, String str2) {
        String string = bundle.getString("creation_time");
        String string2 = bundle.getString("schedule_time");
        String string3 = bundle.getString("type");
        String string4 = bundle.getString("body");
        if (f19542m == null) {
            com.gameloft.android.ANMP.GloftGGHM.PushNotification.a aVar = new com.gameloft.android.ANMP.GloftGGHM.PushNotification.a(SUtils.getApplicationContext());
            f19542m = aVar;
            aVar.open();
        }
        if (f19542m == null || isEmptyOrNull(string) || isEmptyOrNull(string2) || isEmptyOrNull(str) || isEmptyOrNull(string3) || isEmptyOrNull(string4) || isEmptyOrNull(str2)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("pn_alarm_id", str2);
        contentValues.put("creation_time", string);
        contentValues.put("schedule_time", string2);
        contentValues.put("message_group", str);
        contentValues.put("type", string3);
        contentValues.put("message_content", string4);
        f19542m.createPNRecord(contentValues);
        BackupDatabase();
    }

    public static void BackupDatabase() {
        try {
            File file = new File(getSDFolder());
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!file.exists()) {
                return;
            }
            File file2 = new File(SUtils.getApplicationContext().getDatabasePath("PN.db").toString());
            if (!file2.exists()) {
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file2);
            FileOutputStream fileOutputStream = new FileOutputStream(getSDFolder() + "/PN.db");
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
        }
    }

    private static void ClearGroup(Context context, int i10) {
        String str = "LocalPNType_" + Integer.toString(i10);
        SharedPreferences.Editor editorEdit = Prefs.get(context).edit();
        editorEdit.putString(str, null);
        editorEdit.apply();
        GetPNMessageIdForType(Integer.toString(i10));
    }

    private static void ClearStack(Context context, int i10) {
        if (context != null) {
            String strConcat = "PN_stackID_".concat(Integer.toString(i10 + 32));
            SharedPreferences.Editor editorEdit = Prefs.get(context).edit();
            editorEdit.putInt(strConcat, 1);
            editorEdit.apply();
            ClearStackMessages(context, i10);
        }
    }

    private static void ClearStackMessages(Context context, int i10) {
        SharedPreferences.Editor editorEdit = Prefs.get(context).edit();
        int i11 = 0;
        while (i11 < 33) {
            String strConcat = "PN_stackMSG_".concat(Integer.toString(i10 + 32));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("_");
            i11++;
            sb2.append(Integer.toString(i11));
            editorEdit.putString(strConcat.concat(sb2.toString()), null);
        }
        editorEdit.apply();
    }

    public static int DeleteAllMessageGroups() {
        for (int i10 = 100; i10 <= 300; i10++) {
            List<String> listGetPNMessageIdForType = GetPNMessageIdForType(Integer.toString(i10)) != null ? GetPNMessageIdForType(Integer.toString(i10)) : null;
            if (listGetPNMessageIdForType != null) {
                for (String str : listGetPNMessageIdForType) {
                    if (isEmptyOrNull(str) || !str.startsWith("PN_LID_")) {
                        return 1;
                    }
                    LocalPushManager.CancelAlarm(SUtils.getActivity(), str);
                }
                ClearGroup(SUtils.getApplicationContext(), i10);
                ClearStack(SUtils.getApplicationContext(), i10);
                com.gameloft.android.ANMP.GloftGGHM.PushNotification.a aVar = f19542m;
                if (aVar != null) {
                    aVar.deletePNRecord("message_group", Integer.toString(i10));
                    BackupDatabase();
                }
            }
        }
        return 0;
    }

    public static int DeleteMessageGroup(int i10) {
        List<String> listGetPNMessageIdForType;
        int i11 = i10 + 101;
        if (GetPNMessageIdForType(Integer.toString(i11)) != null) {
            listGetPNMessageIdForType = GetPNMessageIdForType(Integer.toString(i11));
        } else {
            i11 = i10 + 201;
            if (GetPNMessageIdForType(Integer.toString(i11)) != null) {
                listGetPNMessageIdForType = GetPNMessageIdForType(Integer.toString(i11));
            } else {
                i11 = i10;
                listGetPNMessageIdForType = GetPNMessageIdForType(Integer.toString(i10));
            }
        }
        if (listGetPNMessageIdForType == null) {
            return 1;
        }
        for (String str : listGetPNMessageIdForType) {
            if (isEmptyOrNull(str) || !str.startsWith("PN_LID_")) {
                return 1;
            }
            LocalPushManager.CancelAlarm(SUtils.getActivity(), str);
        }
        ClearGroup(SUtils.getApplicationContext(), i11);
        ClearStack(SUtils.getApplicationContext(), i11);
        com.gameloft.android.ANMP.GloftGGHM.PushNotification.a aVar = f19542m;
        if (aVar == null) {
            return 0;
        }
        aVar.deletePNRecord("message_group", Integer.toString(i11));
        BackupDatabase();
        return 0;
    }

    public static int GetDeviceToken(int i10) {
        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(new OnSuccessListener() { // from class: com.gameloft.android.ANMP.GloftGGHM.PushNotification.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                SimplifiedAndroidUtils.lambda$GetDeviceToken$0((String) obj);
            }
        });
        return 0;
    }

    private static List<String> GetPNMessageIdForType(String str) {
        String string = Prefs.get(SUtils.getApplicationContext()).getString("LocalPNType_" + str, null);
        if (string == null) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return arrayList;
    }

    public static String GetRegistrationID() {
        if (isEmptyOrNull(null)) {
            return "";
        }
        return null;
    }

    public static void IncreaseUnreadNotificationsCount() {
        WeakReference weakReference = f19544o;
        if (weakReference == null || weakReference.get() == null || !((MainActivity) f19544o.get()).IsNativeInitialized()) {
            return;
        }
        nativeIncreaseUnreadNotificationsCount();
    }

    public static void Init(Activity activity) {
        f19544o = new WeakReference(activity);
        if (f19541l == null) {
            f19541l = new SimplifiedAndroidUtils();
        }
        LocalPushManager.Init();
        Prefs.init(SUtils.getApplicationContext());
        new a().start();
        initTheme(SUtils.getApplicationContext());
        f19533d = true;
        initWithIntent(((Activity) f19544o.get()).getIntent(), SUtils.getApplicationContext());
        IntentFilter intentFilter = new IntentFilter("com.gameloft.android.ANMP.GloftGGHM_pushbroadcast");
        f19541l.f19548a = new b();
        ContextCompat.registerReceiver((Context) f19544o.get(), f19541l.f19548a, intentFilter, 2);
        if (f19542m == null) {
            com.gameloft.android.ANMP.GloftGGHM.PushNotification.a aVar = new com.gameloft.android.ANMP.GloftGGHM.PushNotification.a(SUtils.getApplicationContext());
            f19542m = aVar;
            aVar.open();
            BackupDatabase();
        }
    }

    public static String IsAppLaunchedFromPN() {
        return getMessagePayload(f19543n);
    }

    public static boolean IsDontDisturbEnable() {
        return DontDisturbPolicy.isDontDisturbEnable(SUtils.getApplicationContext());
    }

    static boolean IsDontDisturbeTime() {
        return DontDisturbPolicy.isDontDisturbeTime(SUtils.getApplicationContext());
    }

    public static boolean IsEnable() {
        return Prefs.isEnabled(SUtils.getApplicationContext());
    }

    public static void LaunchAppFromPN(Context context, Intent intent) {
        try {
            Intent intent2 = new Intent();
            intent2.setClassName(f19531b, "com.gameloft.android.ANMP.GloftGGHM.MainActivity");
            intent2.setFlags(268435456);
            intent2.replaceExtras(intent);
            f19533d = true;
            intent2.setAction("android.intent.action.MAIN");
            intent2.addCategory("android.intent.category.LAUNCHER");
            initWithIntent(intent, context);
            context.startActivity(intent2);
        } catch (Exception unused) {
        }
    }

    public static void LaunchPNClearStack(Context context, Intent intent) {
        int i10;
        try {
            Bundle extras = intent.getExtras();
            if (extras == null || (i10 = extras.getInt("pn_group_ID", -1)) <= -1) {
                return;
            }
            ClearStack(context, i10);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int SendMessage(android.os.Bundle r3, java.lang.String r4, int r5) {
        /*
            r0 = 1
            if (r3 == 0) goto L54
            boolean r1 = isEmptyOrNull(r4)
            if (r1 != 0) goto L54
            if (r5 < 0) goto L54
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Exception -> L53
            if (r4 <= 0) goto L54
            r1 = 2073600(0x1fa400, float:2.905732E-39)
            if (r4 >= r1) goto L54
            java.lang.String r1 = "type"
            java.lang.String r1 = r3.getString(r1)
            boolean r2 = isEmptyOrNull(r1)
            if (r2 != 0) goto L37
            java.lang.String r2 = "launch"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L2d
            int r5 = r5 + 101
            goto L37
        L2d:
            java.lang.String r2 = "info"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L37
            int r5 = r5 + 201
        L37:
            java.lang.String r1 = "pn_group_ID"
            java.lang.String r2 = java.lang.Integer.toString(r5)
            r3.putString(r1, r2)
            java.lang.String r4 = com.gameloft.android.ANMP.GloftGGHM.PushNotification.LocalPushManager.SetAlarm(r3, r4)
            java.lang.String r1 = java.lang.Integer.toString(r5)
            AddPNMessageIDToPreferences(r4, r1)
            java.lang.String r5 = java.lang.Integer.toString(r5)
            AddPNRecordToDB(r3, r5, r4)
            goto L55
        L53:
            return r0
        L54:
            r4 = 0
        L55:
            boolean r3 = isEmptyOrNull(r4)
            if (r3 == 0) goto L5c
            return r0
        L5c:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.PushNotification.SimplifiedAndroidUtils.SendMessage(android.os.Bundle, java.lang.String, int):int");
    }

    public static void SendRegistrationData() {
        if (f19541l == null) {
            f19541l = new SimplifiedAndroidUtils();
        }
        Context applicationContext = SUtils.getApplicationContext();
        IntentFilter intentFilter = new IntentFilter("com.gameloft.android.ANMP.GloftGGHM_pushbroadcastRegistrationData");
        c cVar = new c();
        f19546q = cVar;
        applicationContext.registerReceiver(cVar, intentFilter);
    }

    public static void SetDontDisturbEnable(boolean z10) {
        DontDisturbPolicy.setDontDisturbEnable(SUtils.getApplicationContext(), z10);
    }

    public static void SetEnable(boolean z10) {
        SetEnable(SUtils.getApplicationContext(), z10);
    }

    public static void ShowAppDetailsSettings() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + SUtils.getApplicationContext().getPackageName()));
            SUtils.getActivity().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            SUtils.getActivity().startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        }
    }

    public static String decodeString(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    static String encodeString(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [long] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder] */
    public static void generateNotification(Context context, String str, String str2, String str3, Intent intent, Bundle bundle) {
        int i10;
        String str4;
        String str5;
        int i11;
        String[] strArr;
        Intent intent2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = bundle != null ? bundle.getString("pn_group_ID") : null;
        if (isEmptyOrNull(string)) {
            i10 = -1;
        } else {
            try {
                i10 = Integer.parseInt(string);
            } catch (Exception unused) {
                i10 = -1;
            }
        }
        SharedPreferences sharedPreferences = Prefs.get(context);
        String str6 = "_";
        ?? r17 = jCurrentTimeMillis;
        int i12 = 0;
        if (str3.equals("launch") || str3.equals("info")) {
            int i13 = i10 == -1 ? str3.equals("launch") ? 100 : 200 : str3.equals("launch") ? 101 : 201;
            int i14 = i13 + 32;
            int i15 = sharedPreferences.getInt("PN_stackID_".concat(Integer.toString(i14)), 1);
            if (i15 == 0) {
                i15 = 31;
            }
            String[] strArr2 = new String[i15];
            str4 = "PN_stackID_";
            int i16 = i15 - 1;
            strArr2[i16] = str;
            int i17 = i15;
            int i18 = 0;
            while (i18 < i16) {
                int i19 = i16;
                String strConcat = "PN_stackMSG_".concat(Integer.toString(i14));
                int i20 = i14;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str6);
                int i21 = i18 + 1;
                sb2.append(Integer.toString(i21));
                strArr2[i18] = sharedPreferences.getString(strConcat.concat(sb2.toString()), "");
                i16 = i19;
                i14 = i20;
                i18 = i21;
                str6 = str6;
            }
            str5 = str6;
            Intent intent3 = new Intent(context, (Class<?>) DeletePushService.class);
            intent3.putExtra("pn_group_ID", i13);
            intent.putExtra("pn_group_ID", i13);
            i12 = i17;
            i11 = i14;
            strArr = strArr2;
            intent2 = intent3;
        } else {
            i11 = sharedPreferences.getInt("notificationID", 0);
            str4 = "PN_stackID_";
            str5 = "_";
            intent2 = null;
            strArr = null;
        }
        initTheme(context);
        intent.putExtra("pn_lib_intent", true);
        ?? builder = PushBuilder.getBuilder(context);
        builder.setTitle(str2);
        builder.setMessage(str);
        builder.setTime(r17);
        builder.setAutoCancel(true);
        if (i12 > 1) {
            builder.setStackCounter(i12);
        }
        if (strArr != null) {
            builder.setStackMessages(strArr);
        }
        if (intent2 != null) {
            builder.setDeleteIntent(PendingIntent.getService(context, i11, intent2, 201326592));
        }
        if ((str3.equals("play") || str3.equals("launch") || str3.equals("info")) && Build.VERSION.SDK_INT < 31) {
            builder.setContentIntent(PendingIntent.getService(context, i11, intent, 201326592));
        } else {
            builder.setContentIntent(PendingIntent.getActivity(context, i11, intent, 201326592));
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            String str7 = SUtils.getApplicationContext().getPackageName() + "_channel_01";
            String string2 = context.getString(R.string.F1);
            if (isEmptyOrNull(string2.toString())) {
                string2 = "GangstarVegasHD";
            }
            String string3 = context.getString(R.string.F1);
            String str8 = isEmptyOrNull(string3) ? "GangstarVegasHD" : string3;
            NotificationChannel notificationChannelA = androidx.browser.trusted.f.a(str7, string2, 4);
            notificationChannelA.setDescription(str8);
            notificationChannelA.enableLights(true);
            notificationChannelA.enableVibration(true);
            builder.setChannel(str7);
            if (i12 > 1) {
                builder.setNumber(i12);
            }
            if (DontDisturbPolicy.isDontDisturbeTime(context)) {
                r17 = i12;
                String str9 = SUtils.getApplicationContext().getPackageName() + "_silent";
                NotificationChannel notificationChannelA2 = androidx.browser.trusted.f.a(str9, string2, 2);
                notificationChannelA2.setDescription(str8);
                builder.setChannel(str9);
                notificationManager.createNotificationChannel(notificationChannelA2);
            } else if (!f19536g || f19539j == null) {
                r17 = i12;
                notificationManager.createNotificationChannel(notificationChannelA);
            } else {
                try {
                    try {
                        if (context.getResources().getIdentifier(f19539j, "raw", context.getPackageName()) > 0) {
                            Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + f19539j);
                            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
                            String str10 = SUtils.getApplicationContext().getPackageName() + "_custom_sounds";
                            String str11 = SUtils.getApplicationContext().getPackageName() + f19539j;
                            f.a();
                            NotificationChannelGroup notificationChannelGroupA = e.a(str10, string2);
                            j.a();
                            r17 = i12;
                            NotificationChannel notificationChannelA3 = androidx.browser.trusted.f.a(str11, string2, 4);
                            notificationManager.createNotificationChannelGroup(notificationChannelGroupA);
                            notificationChannelA3.setDescription(str8);
                            notificationChannelA3.enableLights(true);
                            notificationChannelA3.enableVibration(true);
                            notificationChannelA3.setSound(uri, audioAttributesBuild);
                            notificationChannelA3.setGroup(str10);
                            builder.setChannel(str11);
                            notificationManager.createNotificationChannel(notificationChannelA3);
                        } else {
                            r17 = i12;
                            notificationManager.createNotificationChannel(notificationChannelA);
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    r17 = i12;
                }
            }
        } else {
            r17 = i12;
        }
        notificationManager.notify(i11, builder.build());
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (str3.equals("launch") || str3.equals("info")) {
            editorEdit.putString("PN_stackMSG_".concat(Integer.toString(i11)).concat(str5 + Integer.toString(r17 % 32)), str);
            editorEdit.putInt(str4.concat(Integer.toString(i11)), (r17 + 1) % 32);
        } else {
            editorEdit.putInt("notificationID", (i11 + 1) % 32);
        }
        editorEdit.apply();
    }

    public static Intent getLaunchIntent(Context context, String str, String str2, String str3, Bundle bundle) {
        Intent intent;
        if (!str2.equals("url") && !str2.equals("igpcode")) {
            if (!str2.equals("play") && !str2.equals("launch")) {
                Intent intent2 = new Intent(context, (Class<?>) DeletePushService.class);
                if (bundle == null) {
                    return intent2;
                }
                intent2.putExtra("pn_data_bundle", bundle);
                return intent2;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                intent = new Intent(context, (Class<?>) NotificationActivity.class);
                intent.setFlags(603979776);
            } else {
                intent = new Intent(context, (Class<?>) LaunchPushService.class);
            }
            if (bundle != null) {
                intent.putExtra("pn_data_bundle", bundle);
            }
            if (str2.equals("play")) {
                intent.putExtra("pn_goto_multiplayer", true);
            }
            return intent;
        }
        if (!isEmptyOrNull(str3)) {
            try {
                if (str2.equals("igpcode")) {
                    String str4 = str3 + "&hdidfv=" + Device.getHDIDFV();
                    Locale locale = Locale.getDefault();
                    str3 = (((((str4 + "&google_optout=" + Device.getGoogleAdIdStatus()) + "&d=" + encodeString(Build.MODEL)) + "&f=" + encodeString(Device.getDeviceFirmware())) + "&game_ver=9.7.0f") + "&country=" + encodeString(locale.getCountry())) + "&lg=" + encodeString(locale.getLanguage());
                }
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(str3));
                intent3.setFlags(268435456);
                return intent3;
            } catch (Exception unused) {
            }
        }
        Intent intent4 = new Intent();
        intent4.setFlags(268435456);
        return intent4;
    }

    public static String getMessagePayload(Bundle bundle) {
        String string;
        if (bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : bundle.keySet()) {
                    if (str.equals("pn_launch_game")) {
                        bundle.getInt(str);
                    }
                    jSONObject.put(str, bundle.get(str));
                }
                string = jSONObject.toString();
            } catch (Exception unused) {
                string = "";
            }
        } else {
            string = "";
        }
        f19543n = null;
        return string;
    }

    private static String getSDFolder() {
        String preferenceString = SUtils.getPreferenceString(SUtils.getApplicationContext(), "SDFolder", GameInstaller.mPreferencesName);
        return preferenceString != "" ? preferenceString : f19547r;
    }

    static void initTheme(Context context) {
        PushTheme.init(context);
    }

    static void initWithIntent(Intent intent, Context context) {
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (intent.getData() != null && !intent.getDataString().isEmpty() && intent.getAction().equals("android.intent.action.VIEW")) {
                ((MainActivity) f19544o.get()).f19367y = intent;
                f19532c = true;
            }
            if (extras == null || !extras.getBoolean("pn_lib_intent", false)) {
                return;
            }
            f19534e = extras.getBoolean("pn_goto_multiplayer", false);
            f19543n = new Bundle();
            Bundle bundle = extras.getBundle("pn_data_bundle");
            if (bundle != null) {
                f19543n.putAll(bundle);
            }
            f19543n.putInt("pn_launch_game", f19533d ? 1 : 0);
            f19543n.putInt("pn_goto_multiplayer", f19534e ? 1 : 0);
            f19532c = true;
            extras.remove("pn_goto_multiplayer");
            extras.remove("pn_data_bundle");
            int i10 = extras.getInt("pn_group_ID", -1);
            if (i10 > -1) {
                ClearStack(SUtils.getApplicationContext(), i10);
            }
        }
    }

    private static boolean isEmptyOrNull(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean isTypeBlock(String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$GetDeviceToken$0(String str) {
        nativeSendRegistrationData(str);
        AddEndpointRecordToDB(str);
    }

    public static native void nativeIncreaseUnreadNotificationsCount();

    public static native void nativeInit();

    public static native void nativeResetPNDataTracking();

    public static native void nativeSendPNData(String str);

    public static native void nativeSendPNDataToTracking(int i10, String str);

    public static native void nativeSendRegistrationData(String str);

    public static void setTokenReady() {
    }

    public static void SetEnable(Context context, boolean z10) {
        Prefs.setEnabled(context, z10);
    }

    public static void AddEndpointRecordToDB(String str) {
        if (f19542m == null) {
            com.gameloft.android.ANMP.GloftGGHM.PushNotification.a aVar = new com.gameloft.android.ANMP.GloftGGHM.PushNotification.a(SUtils.getApplicationContext());
            f19542m = aVar;
            aVar.open();
        }
        if (f19542m == null || isEmptyOrNull(str)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", "1");
        contentValues.put(NotificationCompat.CATEGORY_TRANSPORT, AppMeasurement.FCM_ORIGIN);
        contentValues.put("registration_id", str);
        f19542m.updateEndpointRecord(contentValues);
        BackupDatabase();
    }
}

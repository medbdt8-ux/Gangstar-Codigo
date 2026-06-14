package com.tapjoy;

import android.content.Context;
import android.content.pm.ActivityInfo;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TJIntegrationCheck {

    @NotNull
    public static final TJIntegrationCheck INSTANCE = new TJIntegrationCheck();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f53036a = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f53037b = kotlin.collections.b0.listOf((Object[]) new String[]{"com.tapjoy.TJAdUnitActivity", "com.tapjoy.TJWebViewActivity"});

    public static void a(List list) throws TapjoyIntegrationException {
        int i10 = 0;
        String str = "";
        for (String str2 : f53037b) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ActivityInfo) it.next()).name);
            }
            if (!arrayList.contains(str2)) {
                str = str + (i10 > 0 ? ", " : "") + str2;
                i10++;
            }
        }
        if (str.length() > 0) {
            throw new TapjoyIntegrationException("Missing " + str + " " + (i10 == 1 ? "activity" : "activities") + " in AndroidManifest.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a A[Catch: NameNotFoundException -> 0x00c4, TryCatch #0 {NameNotFoundException -> 0x00c4, blocks: (B:4:0x000c, B:6:0x0012, B:9:0x001e, B:12:0x0023, B:14:0x0027, B:18:0x002d, B:20:0x0030, B:22:0x003e, B:23:0x0045, B:25:0x004b, B:21:0x003a), top: B:49:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void integrationCheck() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJIntegrationCheck.integrationCheck():void");
    }

    public static void a(Context context) throws TapjoyIntegrationException {
        String str;
        if (context == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = f53036a;
        for (int i10 = 0; i10 < 2; i10++) {
            String str2 = strArr[i10];
            if (context.getPackageManager().checkPermission(str2, context.getPackageName()) != 0) {
                arrayList.add(str2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            str = TJAdUnitConstants.String.PERMISSION;
        } else {
            str = "permissions";
        }
        throw new TapjoyIntegrationException("Missing " + str + " in AndroidManifest: " + arrayList);
    }

    public static void a(ActivityInfo activityInfo) throws TapjoyIntegrationException {
        String str;
        List list = f53037b;
        if (list.contains(activityInfo.name)) {
            int iIndexOf = list.indexOf(activityInfo.name);
            try {
                Class.forName((String) list.get(iIndexOf));
                ArrayList arrayList = new ArrayList();
                if ((activityInfo.configChanges & 128) != 128) {
                    arrayList.add("orientation");
                }
                if ((activityInfo.configChanges & 32) != 32) {
                    arrayList.add("keyboardHidden");
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.size() == 1) {
                        str = "property is";
                    } else {
                        str = "properties are";
                    }
                    throw new TapjoyIntegrationException(arrayList + " " + str + " not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                }
                if ((activityInfo.flags & 512) == 512) {
                    if ((activityInfo.configChanges & 1024) != 1024) {
                        TapjoyLog.w("WARNING -- screenSize property is not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                    }
                    if ((activityInfo.configChanges & 512) != 512) {
                        TapjoyLog.w("WARNING -- uiMode property is not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                        return;
                    }
                    return;
                }
                throw new TapjoyIntegrationException("'hardwareAccelerated' property not specified in AndroidManifest for " + list.get(iIndexOf));
            } catch (ClassNotFoundException unused) {
                throw new TapjoyIntegrationException("[ClassNotFoundException] Could not find dependency class " + f53037b.get(iIndexOf));
            }
        }
    }
}

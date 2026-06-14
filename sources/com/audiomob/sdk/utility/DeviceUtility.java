package com.audiomob.sdk.utility;

import android.content.Context;
import android.media.AudioManager;
import android.os.LocaleList;
import com.audiomob.sdk.R;
import com.audiomob.sdk.data.requests.DeviceType;
import com.audiomob.sdk.data.requests.Languages;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IDeviceUtility;
import com.audiomob.sdk.managers.AudiomobLocationManager;
import com.audiomob.sdk.managers.AudiomobSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceUtility implements IDeviceUtility {

    @NotNull
    private IAMDebug amDebug;

    @NotNull
    private AudiomobSettings audiomobSettings;

    @NotNull
    private AudiomobLocationManager locationManager;

    /* JADX INFO: renamed from: com.audiomob.sdk.utility.DeviceUtility$createDevice$1, reason: invalid class name */
    @c(c = "com.audiomob.sdk.utility.DeviceUtility", f = "DeviceUtility.kt", i = {0, 0, 0, 0, 0}, l = {43}, m = "createDevice", n = {"this", "context", "advertisingId", "deviceId", "currentVolume"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceUtility.this.createDevice(null, null, null, 0.0f, null, this);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.utility.DeviceUtility$createLocation$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "com.audiomob.sdk.utility.DeviceUtility", f = "DeviceUtility.kt", i = {0, 0}, l = {103}, m = "createLocation", n = {"this", "location"}, s = {"L$0", "L$1"})
    static final class C14691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14691(jc.c<? super C14691> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceUtility.this.createLocation(null, this);
        }
    }

    public DeviceUtility(@NotNull AudiomobSettings audiomobSettings, @NotNull IAMDebug amDebug, @NotNull AudiomobLocationManager locationManager) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(locationManager, "locationManager");
        this.audiomobSettings = audiomobSettings;
        this.amDebug = amDebug;
        this.locationManager = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.audiomob.sdk.data.requests.Location] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createLocation(android.content.Context r5, jc.c<? super com.audiomob.sdk.data.requests.Location> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.audiomob.sdk.utility.DeviceUtility.C14691
            if (r0 == 0) goto L13
            r0 = r6
            com.audiomob.sdk.utility.DeviceUtility$createLocation$1 r0 = (com.audiomob.sdk.utility.DeviceUtility.C14691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.audiomob.sdk.utility.DeviceUtility$createLocation$1 r0 = new com.audiomob.sdk.utility.DeviceUtility$createLocation$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r0 = r0.L$0
            com.audiomob.sdk.utility.DeviceUtility r0 = (com.audiomob.sdk.utility.DeviceUtility) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L67
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.audiomob.sdk.managers.AudiomobSettings r2 = r4.audiomobSettings
            boolean r2 = r2.getSendGeoLocation()
            if (r2 == 0) goto L87
            com.audiomob.sdk.managers.AudiomobLocationManager r2 = r4.locationManager     // Catch: java.lang.Exception -> L4f
            r2.getGeoLocations(r5)     // Catch: java.lang.Exception -> L4f
            goto L56
        L4f:
            com.audiomob.sdk.interfaces.utility.IAMDebug r5 = r4.amDebug
            java.lang.String r2 = "An error occurred while fetching geo points."
            r5.log(r2)
        L56:
            r0.L$0 = r4
            r0.L$1 = r6
            r0.label = r3
            r2 = 80
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r2, r0)
            if (r5 != r1) goto L65
            return r1
        L65:
            r0 = r4
            r5 = r6
        L67:
            com.audiomob.sdk.managers.AudiomobSettings r6 = r0.audiomobSettings
            android.location.Location r6 = r6.getGeoLocation()
            if (r6 == 0) goto L86
            com.audiomob.sdk.data.requests.Location r0 = new com.audiomob.sdk.data.requests.Location
            double r1 = r6.getLatitude()
            java.lang.Double r1 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r1)
            double r2 = r6.getLongitude()
            java.lang.Double r6 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r2)
            r0.<init>(r1, r6)
            r5.element = r0
        L86:
            r6 = r5
        L87:
            T r5 = r6.element
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.utility.DeviceUtility.createLocation(android.content.Context, jc.c):java.lang.Object");
    }

    private final Languages getDeviceLanguages(Context context) {
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
        Locale locale = locales.get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        IntRange intRangeUntil = m.until(1, locales.size());
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(locales.get(((k0) it).nextInt()));
        }
        String languageTag = locale.toLanguageTag();
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(b0.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Locale) it2.next()).toLanguageTag());
        }
        return new Languages(languageTag, arrayList3);
    }

    private final DeviceType getDeviceType(Context context) {
        AMDebug aMDebug = new AMDebug();
        DeviceType deviceType = DeviceType.MOBILE;
        try {
            return context.getResources().getBoolean(R.bool.is_tablet) ? DeviceType.TABLET : deviceType;
        } catch (Exception e10) {
            aMDebug.log("Failed to fetch device type: " + e10.getMessage());
            return deviceType;
        }
    }

    private final boolean isDeviceSilent(Context context) {
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        try {
            return ((AudioManager) systemService).getRingerMode() == 0;
        } catch (Exception e10) {
            this.amDebug.log("An error occurred while checking if the device is silent: " + e10.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.audiomob.sdk.interfaces.utility.IDeviceUtility
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createDevice(@org.jetbrains.annotations.NotNull android.content.Context r17, @org.jetbrains.annotations.Nullable com.audiomob.sdk.data.requests.ThirdPartyDeviceID r18, @org.jetbrains.annotations.Nullable java.lang.String r19, float r20, @org.jetbrains.annotations.Nullable java.lang.Boolean r21, @org.jetbrains.annotations.NotNull jc.c<? super com.audiomob.sdk.data.requests.Device> r22) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.utility.DeviceUtility.createDevice(android.content.Context, com.audiomob.sdk.data.requests.ThirdPartyDeviceID, java.lang.String, float, java.lang.Boolean, jc.c):java.lang.Object");
    }
}

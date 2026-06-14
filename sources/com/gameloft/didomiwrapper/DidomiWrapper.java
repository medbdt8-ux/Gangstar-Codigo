package com.gameloft.didomiwrapper;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.DidomiInitializeParameters;
import io.didomi.sdk.Vendor;
import io.didomi.sdk.events.EventListener;
import io.didomi.sdk.functionalinterfaces.DidomiCallable;
import io.didomi.sdk.models.CurrentUserStatus;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class DidomiWrapper {
    private static final AtomicBoolean s_initialized = new AtomicBoolean(false);
    private static final AtomicBoolean s_setupUICalled = new AtomicBoolean(false);
    private static final AtomicBoolean s_notificationSetUp = new AtomicBoolean(false);

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f20323c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f20324e;

        a(String str, String str2, String str3, String str4) {
            this.f20321a = str;
            this.f20322b = str2;
            this.f20323c = str3;
            this.f20324e = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (DidomiWrapper.s_initialized.compareAndSet(false, true)) {
                    DidomiWrapper.InitializeNotifications();
                    Didomi.getInstance().initialize(Utils.GetActivity().getApplication(), new DidomiInitializeParameters(this.f20321a, null, null, null, false, null, this.f20322b, null, false, this.f20323c, this.f20324e));
                }
            } catch (Exception unused) {
                DidomiWrapper.s_initialized.set(false);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (DidomiWrapper.s_initialized.get() && DidomiWrapper.s_setupUICalled.compareAndSet(false, true)) {
                    Activity activityGetActivity = Utils.GetActivity();
                    if (activityGetActivity instanceof AppCompatActivity) {
                        Didomi.getInstance().setupUI((AppCompatActivity) activityGetActivity);
                    }
                }
            } catch (Exception unused) {
                DidomiWrapper.s_setupUICalled.set(false);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Activity activityGetActivity = Utils.GetActivity();
                if (activityGetActivity instanceof AppCompatActivity) {
                    Didomi.getInstance().showNotice((AppCompatActivity) activityGetActivity);
                } else if (activityGetActivity != null) {
                    Intent intent = new Intent(activityGetActivity, (Class<?>) DidomiDisplayActivity.class);
                    intent.putExtra("display_type", "ShowNotice");
                    activityGetActivity.startActivity(intent);
                }
            } catch (Exception unused) {
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Didomi.getInstance().hideNotice();
            } catch (Exception unused) {
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Activity activityGetActivity = Utils.GetActivity();
                if (activityGetActivity instanceof AppCompatActivity) {
                    Didomi.getInstance().showPreferences((AppCompatActivity) activityGetActivity);
                } else if (activityGetActivity != null) {
                    Intent intent = new Intent(activityGetActivity, (Class<?>) DidomiDisplayActivity.class);
                    intent.putExtra("display_type", "ShowPreferences");
                    activityGetActivity.startActivity(intent);
                }
            } catch (Exception unused) {
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Didomi.getInstance().hidePreferences();
            } catch (Exception unused) {
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Activity activityGetActivity = Utils.GetActivity();
                if (activityGetActivity instanceof AppCompatActivity) {
                    Didomi.getInstance().showPreferences((AppCompatActivity) activityGetActivity, Didomi.VIEW_VENDORS);
                } else if (activityGetActivity != null) {
                    Intent intent = new Intent(activityGetActivity, (Class<?>) DidomiDisplayActivity.class);
                    intent.putExtra("display_type", "ShowVendors");
                    activityGetActivity.startActivity(intent);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static boolean GetConsentStatus(String str) {
        try {
            Vendor vendor = Didomi.getInstance().getVendor(str);
            if (vendor != null) {
                str = vendor.getId();
            }
            Map<String, CurrentUserStatus.VendorStatus> vendors = Didomi.getInstance().getCurrentUserStatus().getVendors();
            CurrentUserStatus.VendorStatus vendorStatus = vendors.get(str);
            if (vendorStatus == null) {
                vendorStatus = vendors.get(str.replaceFirst("c:", ""));
            }
            if (vendorStatus != null) {
                return vendorStatus.getEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean GetConsentStatusForPurpose(String str) {
        try {
            CurrentUserStatus.PurposeStatus purposeStatus = Didomi.getInstance().getCurrentUserStatus().getPurposes().get(str);
            if (purposeStatus != null) {
                return purposeStatus.getEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int GetCurrentRegulation() {
        try {
            return UserRegulation.ToInt(Didomi.getInstance().getCurrentUserStatus().getRegulation());
        } catch (Exception unused) {
            return 16;
        }
    }

    public static String GetIABConsentString() {
        String consentString;
        String str = "";
        try {
            consentString = Didomi.getInstance().getCurrentUserStatus().getConsentString();
        } catch (Exception unused) {
        }
        try {
            if (!TextUtils.isEmpty(consentString)) {
                return consentString;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(Utils.GetActivity());
            String string = defaultSharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
            return TextUtils.isEmpty(string) ? defaultSharedPreferences.getString("IABConsent_ConsentString", "") : string;
        } catch (Exception unused2) {
            str = consentString;
            return str;
        }
    }

    public static int GetIABVendorCount() {
        try {
            return Didomi.getInstance().getIabVendorCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int GetNonIABVendorCount() {
        try {
            return Didomi.getInstance().getNonIabVendorCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String GetText(String str) {
        try {
            String string = new JSONObject(Didomi.getInstance().getText(str)).toString();
            try {
                if (TextUtils.isEmpty(string)) {
                    return "";
                }
            } catch (Exception unused) {
            }
            return string;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static int GetTotalVendorCount() {
        try {
            return Didomi.getInstance().getTotalVendorCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String GetTranslatedText(String str) {
        try {
            String translatedText = Didomi.getInstance().getTranslatedText(str);
            try {
                if (TextUtils.isEmpty(translatedText)) {
                    return "";
                }
            } catch (Exception unused) {
            }
            return translatedText;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static void HideNotice() {
        Utils.RunOnMainThreadAsync(new d());
    }

    public static void HidePreferences() {
        Utils.RunOnMainThreadAsync(new f());
    }

    public static void Initialize(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = null;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = null;
        }
        Utils.RunOnMainThreadAsync(new a(str, str2, str3, str4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void InitializeNotifications() throws Exception {
        if (s_notificationSetUp.compareAndSet(false, true)) {
            Didomi.getInstance().onReady(new DidomiCallable() { // from class: com.gameloft.didomiwrapper.b
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() throws Exception {
                    DidomiWrapper.lambda$InitializeNotifications$0();
                }
            });
            Didomi.getInstance().onError(new DidomiCallable() { // from class: com.gameloft.didomiwrapper.c
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() throws Exception {
                    DidomiWrapper.lambda$InitializeNotifications$1();
                }
            });
            Didomi.getInstance().addEventListener((EventListener) new DidomiWrapperEventListener());
        }
    }

    public static boolean IsConsentRequired() {
        try {
            return Didomi.getInstance().shouldUserStatusBeCollected();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean IsNoticeVisible() {
        try {
            return Didomi.getInstance().isNoticeVisible();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean IsPreferencesVisible() {
        try {
            return Didomi.getInstance().isPreferencesVisible();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean IsReady() {
        try {
            return Didomi.getInstance().isReady();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean IsUserConsentStatusPartial() {
        try {
            return Didomi.getInstance().isUserStatusPartial();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ResetData() {
        try {
            Didomi.getInstance().reset();
        } catch (Exception unused) {
        }
    }

    public static boolean SetActivity(Object obj) {
        Activity activity = (Activity) obj;
        Utils.SetActivity(activity);
        return activity != null;
    }

    public static void SetLogLevel(int i10) {
        int i11;
        if (i10 == 1) {
            i11 = 4;
        } else if (i10 != 2) {
            i11 = 6;
            if (i10 != 16) {
            }
        } else {
            i11 = 3;
        }
        Didomi.getInstance().setLogLevel(i11);
    }

    public static boolean SetUserAgreeToAll() {
        try {
            return Didomi.getInstance().setUserAgreeToAll();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean SetUserDisagreeToAll() {
        try {
            return Didomi.getInstance().setUserDisagreeToAll();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void SetupUI() {
        Utils.RunOnMainThreadAsync(new b());
    }

    public static boolean ShouldConsentBeCollected() {
        try {
            return Didomi.getInstance().shouldUserStatusBeCollected();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ShowNotice() {
        Utils.RunOnMainThreadAsync(new c());
    }

    public static void ShowPreferences() {
        Utils.RunOnMainThreadAsync(new e());
    }

    public static void ShowVendors() {
        Utils.RunOnMainThreadAsync(new g());
    }

    public static void UpdateSelectedLanguage(String str) {
        try {
            Didomi.getInstance().updateSelectedLanguage(str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$InitializeNotifications$0() throws Exception {
        try {
            DidomiWrapperEventListener.NativeOnReady();
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$InitializeNotifications$1() throws Exception {
        try {
            DidomiWrapperEventListener.NativeOnError();
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }
}

package com.gameloft.audiomoblib;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.audiomob.sdk.AudiomobConfig;
import com.audiomob.sdk.AudiomobPlugin;
import com.audiomob.sdk.data.enums.AdStatus;
import com.audiomob.sdk.data.enums.BannerSize;
import com.audiomob.sdk.data.models.Amid;
import com.audiomob.sdk.data.models.BannerConfiguration;
import com.audiomob.sdk.data.models.CountdownConfiguration;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.data.models.ReportAdConfiguration;
import com.audiomob.sdk.data.models.RewardedBannerAdConfiguration;
import com.audiomob.sdk.data.models.UnmutePromptConfiguration;
import com.audiomob.sdk.interfaces.managers.IAudiomobCallback;
import com.audiomob.sdk.managers.AdUnitIds;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class AudiomobLib {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AudiomobLib f20302e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudiomobPlugin f20303a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f20304b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RewardedBannerAdConfiguration f20306d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdStatus f20305c = AdStatus.IDLE;

    private AudiomobLib() {
        f20302e = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.f20303a.stopAd();
    }

    public static AudiomobLib GetInstance() {
        if (f20302e == null) {
            new AudiomobLib();
        }
        return f20302e;
    }

    public static void Initialize(Object obj, String str, String str2, boolean z10, boolean z11) {
        GetInstance().d(obj, str, str2, z10, z11);
    }

    private void c(Object obj, String str, String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final String str13, boolean z10, boolean z11) {
        try {
            Activity activity = (Activity) obj;
            this.f20304b = activity;
            activity.runOnUiThread(new Runnable() { // from class: w1.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83025a.z(str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
                }
            });
            AudiomobPlugin.Companion companion = AudiomobPlugin.Companion;
            companion.initialize((Context) obj, str, str2, false, h(z10, z11).build());
            this.f20303a = companion.getInstance();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void d(Object obj, String str, String str2, boolean z10, boolean z11) {
        try {
            this.f20304b = (Activity) obj;
            AudiomobPlugin.Companion companion = AudiomobPlugin.Companion;
            companion.initialize((Context) obj, str, str2, true, h(z10, z11).build());
            this.f20303a = companion.getInstance();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void doNotSendAnyDeviceIdsForNonConsentedUsers(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().e(z10);
        }
    }

    private void e(boolean z10) {
        this.f20303a.setDoNotSendAnyDeviceIdsForNonConsentedUsers(z10);
    }

    private void f(boolean z10) {
        this.f20303a.setForceTestAds(z10);
    }

    public static void forceTestAds(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().f(z10);
        }
    }

    private Context g() {
        return this.f20304b.getApplication().getApplicationContext();
    }

    private AudiomobConfig.Builder h(boolean z10, boolean z11) {
        AudiomobConfig.Builder builderForceTestAds = new AudiomobConfig.Builder().forceTestAds(z11);
        return !z10 ? builderForceTestAds.sendGeoLocation(false).sendAdvertisingId(false).sendAndroidIdAsAFallback(false).doNotSendAnyDeviceIdsForNonConsentedUsers(true).onlySendContextualSignals(true).sendConsentStrings(false) : builderForceTestAds;
    }

    public static int hasAdBegunPlaying() {
        if (GetInstance().k()) {
            return GetInstance().i();
        }
        return 0;
    }

    private int i() {
        AdStatus adStatus = this.f20305c;
        if (adStatus == AdStatus.PLAYING) {
            return 1;
        }
        return adStatus == AdStatus.PAUSED ? 2 : 0;
    }

    public static boolean isAdAvailable() {
        return isAdAvailable(AdUnitIds.BACKGROUND);
    }

    public static boolean isAdRewardedAvailable() {
        return isAdAvailable(AdUnitIds.MEDIUM_RECTANGLE_REWARDED);
    }

    public static boolean isInitialized() {
        return GetInstance().k();
    }

    private boolean j(String str) {
        return this.f20303a.isAdAvailable(str);
    }

    private boolean k() {
        try {
            return this.f20303a != null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    private void l() {
        if (k()) {
            this.f20303a.release();
        }
    }

    private void m(boolean z10) {
        this.f20303a.setOnlySendContextualSignals(z10);
    }

    private void n() {
        if (k()) {
            y();
            this.f20303a.pauseLifeCycle();
        }
    }

    private void o(String str, Moment moment) {
        w(AdStatus.PAUSED);
        this.f20303a.playAd(this.f20306d, str, moment);
    }

    public static void onTerminate() {
        GetInstance().l();
    }

    public static void onlySendContextualSignals(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().m(z10);
        }
    }

    private void p(String str, Moment moment) {
        this.f20303a.playBackgroundAd(str, moment);
    }

    public static void pauseLifeCycle() {
        GetInstance().n();
    }

    public static void playAd(@NotNull String str, @Nullable Moment moment) {
        if (GetInstance().k()) {
            GetInstance().o(str, moment);
        }
    }

    public static void playBackgroundAd(@NotNull String str, @Nullable Moment moment) {
        if (GetInstance().k()) {
            GetInstance().p(str, moment);
        }
    }

    private void q(IAudiomobCallback iAudiomobCallback) {
        this.f20303a.removeCallbacks(iAudiomobCallback);
    }

    private void r() {
        if (k()) {
            this.f20303a.resumeLifeCycle();
        }
    }

    public static void removeCallbacks() {
        GetInstance().q(AudiomobLibEventListener.getInstance());
    }

    public static void requestAndPlayAd() {
        playBackgroundAd(AdUnitIds.BACKGROUND, new Moment(Amid.Positive_Achievement_LevelCompleted, null));
    }

    public static void requestAndPlayAdRewarded() {
        playAd(AdUnitIds.MEDIUM_RECTANGLE_REWARDED, new Moment(Amid.Positive_Achievement_LevelCompleted, null));
    }

    public static void resumeLifeCycle() {
        GetInstance().r();
    }

    private void s(boolean z10) {
        this.f20303a.setSendAdvertisingId(z10);
    }

    public static boolean savePreferencesBoolean(@NotNull String str, boolean z10) {
        if (!GetInstance().k()) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GetInstance().g()).edit();
            editorEdit.putBoolean(str, z10);
            editorEdit.apply();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean savePreferencesInt(@NotNull String str, int i10) {
        if (!GetInstance().k()) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GetInstance().g()).edit();
            editorEdit.putInt(str, i10);
            editorEdit.apply();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean savePreferencesString(@NotNull String str, @NotNull String str2) {
        if (!GetInstance().k()) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GetInstance().g()).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static void sendAdvertisingId(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().s(z10);
        }
    }

    public static void sendAndroidIdAsAFallback(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().t(z10);
        }
    }

    public static void sendConsentStrings(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().u(z10);
        }
    }

    public static void sendGeoLocation(boolean z10) {
        if (GetInstance().k()) {
            GetInstance().v(z10);
        }
    }

    public static void setAdStatus(AdStatus adStatus) {
        if (GetInstance().k()) {
            GetInstance().w(adStatus);
        }
    }

    public static void setCallbacks() {
        GetInstance().x(AudiomobLibEventListener.getInstance());
    }

    public static void stopAd() {
        if (GetInstance().k()) {
            GetInstance().y();
        }
    }

    private void t(boolean z10) {
        this.f20303a.setSendAndroidIdAsAFallback(z10);
    }

    private void u(boolean z10) {
        this.f20303a.setSendConsentStrings(z10);
    }

    private void v(boolean z10) {
        this.f20303a.setSendGeoLocation(z10);
    }

    private synchronized void w(AdStatus adStatus) {
        this.f20305c = adStatus;
    }

    private void x(IAudiomobCallback iAudiomobCallback) {
        this.f20303a.setCallbacks(iAudiomobCallback);
    }

    private void y() {
        try {
            Activity activity = this.f20304b;
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: w1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83024a.A();
                    }
                });
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        String packageName = this.f20304b.getPackageName();
        ((LayoutInflater) this.f20304b.getSystemService("layout_inflater")).inflate(this.f20304b.getResources().getIdentifier(str, "layout", packageName), (ViewGroup) this.f20304b.getWindow().getDecorView().findViewById(R.id.content), true);
        BannerSize bannerSize = BannerSize.MEDIUM_RECTANGLE;
        Activity activity = this.f20304b;
        BannerConfiguration bannerConfiguration = new BannerConfiguration(bannerSize, (ViewGroup) activity.findViewById(activity.getResources().getIdentifier(str2, "id", packageName)));
        Activity activity2 = this.f20304b;
        View viewFindViewById = activity2.findViewById(activity2.getResources().getIdentifier(str3, "id", packageName));
        Activity activity3 = this.f20304b;
        TextView textView = (TextView) activity3.findViewById(activity3.getResources().getIdentifier(str4, "id", packageName));
        Activity activity4 = this.f20304b;
        View viewFindViewById2 = activity4.findViewById(activity4.getResources().getIdentifier(str5, "id", packageName));
        Activity activity5 = this.f20304b;
        UnmutePromptConfiguration unmutePromptConfiguration = new UnmutePromptConfiguration(viewFindViewById, textView, viewFindViewById2, activity5.findViewById(activity5.getResources().getIdentifier(str6, "id", packageName)));
        Activity activity6 = this.f20304b;
        TextView textView2 = (TextView) activity6.findViewById(activity6.getResources().getIdentifier(str7, "id", packageName));
        Activity activity7 = this.f20304b;
        CountdownConfiguration countdownConfiguration = new CountdownConfiguration(textView2, (ProgressBar) activity7.findViewById(activity7.getResources().getIdentifier(str8, "id", packageName)));
        Activity activity8 = this.f20304b;
        ImageView imageView = (ImageView) activity8.findViewById(activity8.getResources().getIdentifier(str9, "id", packageName));
        Activity activity9 = this.f20304b;
        this.f20306d = new RewardedBannerAdConfiguration(bannerConfiguration, unmutePromptConfiguration, countdownConfiguration, new ReportAdConfiguration(imageView, (Button) activity9.findViewById(activity9.getResources().getIdentifier(str10, "id", packageName))));
        Activity activity10 = this.f20304b;
        TextView textView3 = (TextView) activity10.findViewById(activity10.getResources().getIdentifier(str4, "id", packageName));
        if (textView3 != null) {
            textView3.setText(str11);
        }
    }

    public static void Initialize(Object obj, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z10, boolean z11) {
        GetInstance().c(obj, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, z10, z11);
    }

    public static boolean isAdAvailable(@NotNull String str) {
        if (GetInstance().k()) {
            return GetInstance().j(str);
        }
        return false;
    }
}

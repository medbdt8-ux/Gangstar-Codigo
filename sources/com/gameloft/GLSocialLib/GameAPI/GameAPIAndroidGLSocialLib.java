package com.gameloft.GLSocialLib.GameAPI;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.gameloft.GLSocialLib.ConsoleAndroidGLSocialLib;
import com.gameloft.GLSocialLib.GameAPI.GameHelper;
import com.google.android.gms.games.PlayGamesSdk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes5.dex */
public class GameAPIAndroidGLSocialLib implements GameHelper.GameHelperListener {
    public static final int CLIENT_GAMES = 1;
    public static final int FAILED_SIGN_IN = 9001;
    public static final int OPEN_BROWSER = 1006;
    public static final int POST_ON_PAGE = 1004;
    public static final int RC_SIGN_IN = 9001;
    public static final int REQUEST_ACHIEVEMENTS = 1001;
    public static final int REQUEST_LEADEARBOARD = 1002;
    private static AchievementManager mAchievementManager = null;
    private static Activity mGameActivity = null;
    protected static GameHelper mHelper = null;
    private static LeadearboardManager mLeadearboardManager = null;
    private static byte[] mRawData = null;
    protected static int mRequestedClients = 0;
    private static boolean sAuthRequestIsCalling = false;
    private static boolean sInitRequestIsCalling = false;
    private static boolean sIsConnectingOnResume = false;
    private static boolean sLoginRequestIsCalling = false;
    public static GameAPIAndroidGLSocialLib s_instance;

    public GameAPIAndroidGLSocialLib(Activity activity, ViewGroup viewGroup) {
        ConsoleAndroidGLSocialLib.Log_Debug("Google: GameAPIAndroidGLSocialLib constructor");
        mGameActivity = activity;
        s_instance = this;
    }

    public static void ConnectToService() {
        mGameActivity.runOnUiThread(new Runnable() { // from class: com.gameloft.GLSocialLib.GameAPI.i
            @Override // java.lang.Runnable
            public final void run() {
                GameAPIAndroidGLSocialLib.lambda$ConnectToService$3();
            }
        });
    }

    public static void DisconnectFromService() {
        ConsoleAndroidGLSocialLib.Log_Debug("Signing out!!");
        mGameActivity.runOnUiThread(new Runnable() { // from class: com.gameloft.GLSocialLib.GameAPI.e
            @Override // java.lang.Runnable
            public final void run() {
                GameAPIAndroidGLSocialLib.lambda$DisconnectFromService$2();
            }
        });
    }

    private static void DisconnectGamesClient() {
        GetGameHelper().removeClient(1);
        DisconnectFromService();
        GetGameHelper().addClient(1);
        nativeGameAPINotifyAuthChanges(false, "");
    }

    public static String GetAccessToken() {
        Task serverAuthCode;
        ConsoleAndroidGLSocialLib.Log_Debug("GetAccessToken is no longer available for Game API, Use API of GetAuthorizationCode");
        if (!IsLoggedIn() || !GetGameHelper().HasClient(1)) {
            ConsoleAndroidGLSocialLib.Log_Debug("GetAccessToken Code cannot be retrieved !!!");
            return "";
        }
        try {
            serverAuthCode = mHelper.getServerAuthCode();
        } catch (Exception e10) {
            ConsoleAndroidGLSocialLib.Log_Major_Error("GetAccessToken failed, Exception: " + e10.toString());
            DisconnectGamesClient();
        }
        if (serverAuthCode == null) {
            ConsoleAndroidGLSocialLib.Log_Major_Error("RequestServerSideAsccess is null !!!");
            return "";
        }
        String str = (String) Tasks.await(serverAuthCode);
        ConsoleAndroidGLSocialLib.Log_Debug("requestServerSideAsccess result: " + str);
        return str;
    }

    public static void GetAuthorizationToken() {
        ConsoleAndroidGLSocialLib.Log_Debug("GetAuthorizationToken");
        if (!IsLoggedIn() || !GetGameHelper().HasClient(1)) {
            ConsoleAndroidGLSocialLib.Log_Debug("Authorization Code cannot be retrieved !!!");
            nativeGameAPIDidNotComplete("Authorization Code cannot be retrieved!");
            return;
        }
        try {
            Task serverAuthCode = mHelper.getServerAuthCode();
            if (serverAuthCode != null) {
                serverAuthCode.addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.g
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        GameAPIAndroidGLSocialLib.lambda$GetAuthorizationToken$5(task);
                    }
                });
            } else {
                nativeGameAPIDidNotComplete("Need to sign in before get authentication");
            }
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
            DisconnectGamesClient();
        }
    }

    public static void GetFirstName() {
        ConsoleAndroidGLSocialLib.Log_Debug("no first name on client_games");
    }

    public static void GetFriends(String str) {
        ConsoleAndroidGLSocialLib.Log_Debug("GetFriends not available for CLIENT_GAMES");
    }

    public static void GetFriendsData(boolean z10, boolean z11, int i10, int i11) {
        ConsoleAndroidGLSocialLib.Log_Debug("GetFriendsData not available for CLIENT_GAMES");
    }

    public static GameHelper GetGameHelper() {
        if (mHelper == null) {
            ConsoleAndroidGLSocialLib.Log_Debug("GameAPIAndroidGLSocialLib create a new GameHelper");
            mHelper = new GameHelper(mGameActivity);
        }
        return mHelper;
    }

    public static void GetGamerId() {
        ConsoleAndroidGLSocialLib.Log_Debug("GetGamerId");
        if (!IsLoggedIn() || !GetGameHelper().HasClient(1)) {
            nativeGameAPIDidNotComplete("GamerId cannot be retrieved!");
            return;
        }
        String playerId = mHelper.getPlayerId();
        if (playerId == null || playerId.isEmpty()) {
            nativeGameAPIDidNotComplete("GetPlayerId is empty or NULL !!!");
        } else {
            ConsoleAndroidGLSocialLib.Log_Debug("GetGamerId not empty");
            nativeGameAPICompleteWithData(GetGameHelper().getPlayerId(), false, mRawData);
        }
    }

    public static void GetPlayerAvatar() {
        ConsoleAndroidGLSocialLib.Log_Debug("GetPlayerAvatar");
        if (IsLoggedIn()) {
            nativeGameAPICompleteWithData(mHelper.getAvatarUrl(), false, mRawData);
        } else {
            nativeGameAPIDidNotComplete("Not connected to Play Games");
        }
    }

    public static void GetPlayerName() {
        if (IsLoggedIn()) {
            nativeGameAPICompleteWithData(mHelper.getUserName(), false, mRawData);
        } else {
            nativeGameAPIDidNotComplete("Not logged in!");
        }
    }

    public static String GetUid() {
        if (IsLoggedIn()) {
            return mHelper.getPlayerId();
        }
        ConsoleAndroidGLSocialLib.Log_Debug("Not logged in!!!");
        return "";
    }

    public static void GetUserData(String str) {
        ConsoleAndroidGLSocialLib.Log_Debug("GetUserData not available for CLIENT_GAMES");
    }

    public static void GetUserNames(String[] strArr) {
        if (IsLoggedIn()) {
            mHelper.loadPlayerNames(strArr);
        } else {
            nativeGameAPIDidNotComplete("Not logged in!");
        }
    }

    public static boolean HasClient(int i10) {
        return (i10 & mRequestedClients) != 0;
    }

    public static void IncrementAchievement(String str, int i10) {
        ConsoleAndroidGLSocialLib.Log_Debug("IncrementAchivement");
        try {
            mAchievementManager.incrementAchievement(str, i10);
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void InitGameAPI(boolean z10, final boolean z11) {
        ConsoleAndroidGLSocialLib.Log_Debug("Setting up Game Services & Plus Client");
        ConsoleAndroidGLSocialLib.Log_Info("GameAPIAndroidGLSocialLib Init PlayGameSdk");
        PlayGamesSdk.initialize(mGameActivity);
        Activity activity = mGameActivity;
        mGameActivity.startActivity(new Intent(activity, activity.getClass()));
        mGameActivity.runOnUiThread(new Runnable() { // from class: com.gameloft.GLSocialLib.GameAPI.d
            @Override // java.lang.Runnable
            public final void run() {
                GameAPIAndroidGLSocialLib.lambda$InitGameAPI$1(z11);
            }
        });
    }

    public static boolean IsLoggedIn() {
        GameHelper gameHelper = mHelper;
        return gameHelper != null && gameHelper.isSignedIn();
    }

    public static void PostPhotoToWall(String str, String str2) {
        ConsoleAndroidGLSocialLib.Log_Debug("postPhotoToWall() not available for CLIENT_GAMES");
        nativeGameAPIDidNotComplete("PostPhotoToWall");
    }

    public static void PostToWall(String str, String str2) {
        ConsoleAndroidGLSocialLib.Log_Debug("postToWall() not available for CLIENT_GAMES");
    }

    public static void ResetAchievements() {
        ConsoleAndroidGLSocialLib.Log_Debug("ResetAchivements");
        try {
            mAchievementManager.resetAchievement(TtmlNode.COMBINE_ALL, mGameActivity);
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void SetRequestedClients(int i10) {
        mRequestedClients = i10;
    }

    public static void ShowAchievements() {
        ConsoleAndroidGLSocialLib.Log_Debug("ShowAchievements");
        try {
            mAchievementManager.showAchievements();
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void ShowAllLeadearboards() {
        ConsoleAndroidGLSocialLib.Log_Debug("ShowAllLeaderboards");
        try {
            mLeadearboardManager.showAllLeadearboards();
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void ShowLeadearboardWithId(String str) {
        ConsoleAndroidGLSocialLib.Log_Debug("ShowLeadearboardWithId");
        try {
            mLeadearboardManager.ShowLeadearboard(str);
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void SubmitScore(String str, int i10) {
        ConsoleAndroidGLSocialLib.Log_Debug("SubmitScore");
        try {
            mLeadearboardManager.submitScore(i10, str);
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    public static void TryAutoConnectToService() {
        mGameActivity.runOnUiThread(new Runnable() { // from class: com.gameloft.GLSocialLib.GameAPI.f
            @Override // java.lang.Runnable
            public final void run() {
                GameAPIAndroidGLSocialLib.lambda$TryAutoConnectToService$4();
            }
        });
    }

    public static void UnlockAchievement(String str) {
        ConsoleAndroidGLSocialLib.Log_Debug("UnlockAchievement");
        try {
            mAchievementManager.unlockAchievement(str);
        } catch (Exception e10) {
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10 + " " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ConnectToService$3() {
        try {
            sAuthRequestIsCalling = true;
            sLoginRequestIsCalling = true;
            GetGameHelper().beginUserInitiatedSignIn();
        } catch (Exception e10) {
            sAuthRequestIsCalling = false;
            sLoginRequestIsCalling = false;
            nativeGameAPIDidNotComplete("Not logged in! Exception: " + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$DisconnectFromService$2() {
        try {
            sAuthRequestIsCalling = true;
            GetGameHelper().signOut();
            nativeGameAPIComplete();
        } catch (Exception e10) {
            sAuthRequestIsCalling = false;
            ConsoleAndroidGLSocialLib.Log_Debug("Sign out Exception: " + e10);
            nativeGameAPIDidNotComplete("Sign out Exception: " + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$GetAuthorizationToken$5(Task task) {
        if (!task.isSuccessful()) {
            nativeGameAPIDidNotComplete("Failed to get auth code");
            return;
        }
        String str = (String) task.getResult();
        if (str == null) {
            ConsoleAndroidGLSocialLib.Log_Major_Error("Task is Success but mServerAuthCode is Null !!!!");
            return;
        }
        ConsoleAndroidGLSocialLib.Log_Debug("mServerAuthCode = " + str);
        nativeGameAPICompleteWithData(str, false, mRawData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$InitGameAPI$1(boolean z10) {
        sInitRequestIsCalling = true;
        sAuthRequestIsCalling = true;
        mRequestedClients = 1 | mRequestedClients;
        try {
            GetGameHelper().setup(s_instance, mRequestedClients);
            GetGameHelper().onStart(mGameActivity, z10);
        } catch (Exception unused) {
        }
        mAchievementManager = AchievementManager.getInstance();
        mLeadearboardManager = LeadearboardManager.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$TryAutoConnectToService$4() {
        GetGameHelper().connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0() {
        ConsoleAndroidGLSocialLib.Log_Debug("Google: onResume");
        if (mHelper == null) {
            ConsoleAndroidGLSocialLib.Log_Debug("Google: mHelper is null");
        }
        if (sLoginRequestIsCalling) {
            GameHelper gameHelper = mHelper;
            if (gameHelper.mInstalling) {
                gameHelper.mInstalling = false;
                if (GetGameHelper().isGooglePlayServicesAvailable() == 0) {
                    ConnectToService();
                    return;
                } else if (IsLoggedIn()) {
                    onSignInSucceeded();
                    return;
                } else {
                    onSignInFailed();
                    return;
                }
            }
        }
        if (!IsLoggedIn()) {
            ConsoleAndroidGLSocialLib.Log_Debug(" User was authenticated !!!! but not Login");
            return;
        }
        try {
            if (HasClient(1)) {
                ConsoleAndroidGLSocialLib.Log_Debug("Google: onResume - check the player step 4");
            }
        } catch (Exception unused) {
            DisconnectGamesClient();
        }
    }

    public static native void nativeGameAPIComplete();

    public static native void nativeGameAPICompleteWithData(String str, boolean z10, byte[] bArr);

    public static native void nativeGameAPIDidNotComplete(String str);

    public static native void nativeGameAPINotifyAuthChanges(boolean z10, String str);

    public static native void nativeGameAPISetCanceled();

    public static void sendGameRequestToFriends(String str, String str2, String str3, String str4) {
        ConsoleAndroidGLSocialLib.Log_Debug("sendGameRequestToFriends not available for CLIENT_GAMES");
    }

    public void SetData(byte[] bArr) {
        mRawData = bArr;
    }

    public Activity getGameActivity() {
        return mGameActivity;
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        ConsoleAndroidGLSocialLib.Log_Debug("Google: onActivityResult() requestCode=" + i10 + " and resultCode=" + i11);
        if (i10 == 1001 || i10 == 1002) {
            nativeGameAPIComplete();
            if (i11 == 10001) {
                DisconnectGamesClient();
                return;
            }
            return;
        }
        if (i10 == 1004) {
            if (i11 == -1) {
                nativeGameAPIComplete();
                return;
            }
            if (i11 == 0) {
                nativeGameAPISetCanceled();
                nativeGameAPIDidNotComplete("USER CANCELED!");
                return;
            } else if (i11 == 10002) {
                nativeGameAPIDidNotComplete("RESULT_SIGN_IN_FAILED!");
                return;
            } else if (i11 != 10006) {
                nativeGameAPIDidNotComplete("UNKNOWN_ERROR!");
                return;
            } else {
                nativeGameAPIDidNotComplete("RESULT_NETWORK_FAILURE!");
                return;
            }
        }
        if (i10 != 1006) {
            if (i10 != 9001) {
                return;
            }
            GameHelper gameHelper = mHelper;
            if (gameHelper == null) {
                ConsoleAndroidGLSocialLib.Log_Debug("Google: mHelper is null");
            } else {
                gameHelper.onActivityResult(i10, i11, intent);
            }
            if (i11 == 0) {
                nativeGameAPISetCanceled();
                return;
            }
            return;
        }
        ConsoleAndroidGLSocialLib.Log_Debug("OPEN_BROWSER: resultCode=" + i11);
        if (mHelper == null) {
            ConsoleAndroidGLSocialLib.Log_Debug("Google: mHelper is null");
            onSignInFailed();
        } else if (GetGameHelper().isGooglePlayServicesAvailable() == 0) {
            ConnectToService();
        } else if (IsLoggedIn() && i11 == -1) {
            onSignInSucceeded();
        } else {
            onSignInFailed();
        }
    }

    public void onResume() {
        mGameActivity.runOnUiThread(new Runnable() { // from class: com.gameloft.GLSocialLib.GameAPI.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f19077a.lambda$onResume$0();
            }
        });
    }

    @Override // com.gameloft.GLSocialLib.GameAPI.GameHelper.GameHelperListener
    public void onSignInFailed() {
        sAuthRequestIsCalling = false;
        ConsoleAndroidGLSocialLib.Log_Debug("onSignInFailed");
        if (!sInitRequestIsCalling) {
            if (sIsConnectingOnResume) {
                sIsConnectingOnResume = false;
                return;
            } else {
                sLoginRequestIsCalling = false;
                nativeGameAPIDidNotComplete("Sign In Failed!");
                return;
            }
        }
        sInitRequestIsCalling = false;
        if (GetGameHelper().hasSignInError()) {
            nativeGameAPINotifyAuthChanges(true, GetGameHelper().getSignInError().toString());
        } else if (GetGameHelper().IsSignInCancelled()) {
            nativeGameAPINotifyAuthChanges(true, "USER CANCELED!");
        }
        nativeGameAPIComplete();
    }

    @Override // com.gameloft.GLSocialLib.GameAPI.GameHelper.GameHelperListener
    public void onSignInSucceeded() {
        sAuthRequestIsCalling = false;
        ConsoleAndroidGLSocialLib.Log_Debug("onSignInSucceeded");
        if (sInitRequestIsCalling) {
            sInitRequestIsCalling = false;
            nativeGameAPINotifyAuthChanges(true, "");
            nativeGameAPIComplete();
        } else if (sIsConnectingOnResume) {
            sIsConnectingOnResume = false;
        } else {
            sLoginRequestIsCalling = false;
            nativeGameAPIComplete();
        }
    }
}

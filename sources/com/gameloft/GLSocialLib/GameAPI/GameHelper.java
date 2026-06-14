package com.gameloft.GLSocialLib.GameAPI;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.games.AnnotatedData;
import com.google.android.gms.games.AuthenticationResult;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.google.android.gms.games.GamesSignInClient;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.games.Player;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GameHelper {
    public static final int CLIENT_GAMES = 1;
    public static final int CLIENT_NONE = 0;
    static final int MAX_SIGN_IN_ATTEMPTS = 1;
    static final int RC_RESOLVE = 9002;
    static final int RC_UNUSED = 9003;
    static final String TAG = "GameHelper";
    Activity mActivity;
    Context mAppContext;
    private boolean mSetupDone = false;
    private boolean mConnecting = false;
    public boolean mInstalling = false;
    boolean mExpectingResolution = false;
    boolean mSignInCancelled = false;
    GamesSignInClient mGamesSignInClient = null;
    int mRequestedClients = 0;
    boolean mConnectOnStart = true;
    boolean mUserInitiatedSignIn = false;
    ConnectionResult mConnectionResult = null;
    SignInFailureReason mSignInFailureReason = null;
    boolean mShowErrorDialogs = false;
    private String mPlayerId = null;
    private String mUserName = null;
    private String mAvatarUrl = null;
    private boolean isSignIned = false;
    private boolean isAuthenticated = false;
    GameHelperListener mListener = null;
    private final String GAMEHELPER_SHARED_PREFS = "GAMEHELPER_SHARED_PREFS";
    private final String KEY_SIGN_IN_CANCELLATIONS = "KEY_SIGN_IN_CANCELLATIONS";

    public interface GameHelperListener {
        void onSignInFailed();

        void onSignInSucceeded();
    }

    public GameHelper(Activity activity) {
        this.mAppContext = null;
        this.mActivity = activity;
        this.mAppContext = activity.getApplicationContext();
    }

    private void handleAuthenticationResult(Boolean bool) {
        Log.d(TAG, "GameHelper: Authentication result: " + bool);
        if (bool.booleanValue()) {
            getCurrentPlayer();
        } else {
            this.mConnecting = false;
            notifyListener(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$0(Task task) {
        boolean z10 = task.isSuccessful() && ((AuthenticationResult) task.getResult()).isAuthenticated();
        this.isAuthenticated = z10;
        handleAuthenticationResult(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCurrentPlayer$1(Task task) {
        if (!task.isSuccessful()) {
            Log.d(TAG, "Failed to get current player id");
            notifyListener(false);
            return;
        }
        String str = (String) task.getResult();
        if (str == null) {
            Log.d(TAG, "Current player id is null");
            notifyListener(false);
        } else {
            Log.d(TAG, String.format("Player id : %s", str));
            this.mPlayerId = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCurrentPlayer$2(Task task) {
        if (!task.isSuccessful()) {
            Log.d(TAG, "Failed to get current player");
            notifyListener(false);
            return;
        }
        Player player = (Player) task.getResult();
        if (player == null) {
            Log.d(TAG, "Current player is null");
            notifyListener(false);
            return;
        }
        Log.d(TAG, String.format("Player : %s", player));
        Log.d(TAG, String.format("Player Legacy id: %s", player.getPlayerId()));
        Log.d(TAG, String.format("Player name : %s", player.getDisplayName()));
        Log.d(TAG, String.format("Player avatar : %s", player.getIconImageUrl()));
        this.mUserName = player.getDisplayName();
        this.mAvatarUrl = player.getIconImageUrl();
        succeedSignIn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadPlayerNamesRecursive$3(Map map, String str, int i10, String[] strArr, Task task) {
        if (task.isSuccessful()) {
            AnnotatedData annotatedData = (AnnotatedData) task.getResult();
            if (annotatedData == null || annotatedData.get() == null) {
                Log.d(TAG, "Requested player is null");
                map.put(str, "");
            } else {
                map.put(str, ((Player) annotatedData.get()).getDisplayName());
            }
        } else {
            Log.d(TAG, "Failed to load requested player name");
            map.put(str, "");
        }
        if (i10 == strArr.length - 1) {
            loadPlayerNamesResult(map);
        } else {
            loadPlayerNamesRecursive(strArr, i10 + 1, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$4(Task task) {
        this.isAuthenticated = task.isSuccessful() && ((AuthenticationResult) task.getResult()).isAuthenticated();
        Log.d(TAG, "isAuthenticated " + this.isAuthenticated);
        handleAuthenticationResult(Boolean.valueOf(this.isAuthenticated));
    }

    private void loadPlayerNamesRecursive(final String[] strArr, final int i10, final Map<String, String> map) {
        final String str = strArr[i10];
        PlayGames.getPlayersClient(this.mActivity).loadPlayer(str).addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.j
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f19078a.lambda$loadPlayerNamesRecursive$3(map, str, i10, strArr, task);
            }
        });
    }

    private void loadPlayerNamesResult(Map<String, String> map) {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", entry.getKey());
                jSONObject.put("name", entry.getValue());
                jSONArray.put(jSONObject);
            } catch (Exception e10) {
                GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Failed while constructing json string: " + e10);
                return;
            }
        }
        GameAPIAndroidGLSocialLib.nativeGameAPICompleteWithData(jSONArray.toString(), false, null);
    }

    static Dialog makeSimpleDialog(Activity activity, String str) {
        return new AlertDialog.Builder(activity).setMessage(str).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
    }

    public boolean HasClient(int i10) {
        return (i10 & this.mRequestedClients) != 0;
    }

    public boolean IsSignInCancelled() {
        return this.mSignInCancelled;
    }

    public void addClient(int i10) {
        this.mRequestedClients = i10 | this.mRequestedClients;
    }

    void assertConfigured(String str) {
        if (this.mSetupDone) {
            return;
        }
        String str2 = "GameHelper error: Operation attempted without setup: " + str + ". The setup() method must be called before attempting any other operation.";
        Log.e(TAG, "*** GameHelper ERROR: " + str2);
        throw new IllegalStateException(str2);
    }

    public void beginUserInitiatedSignIn() {
        Log.d(TAG, "GameHelper: beginUserInitiatedSignIn: resetting attempt count.");
        this.mSignInCancelled = false;
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable();
        if (iIsGooglePlayServicesAvailable != 0) {
            Log.d(TAG, "Google: Google Play services not available. Show error dialog.");
            this.mInstalling = true;
            Activity activity = this.mActivity;
            if (activity == null) {
                Log.d(TAG, "GameHelper: Google: No Activity. Can't show failure dialog!");
                return;
            } else {
                GooglePlayServicesUtil.getErrorDialog(iIsGooglePlayServicesAvailable, activity, RC_UNUSED, null).show();
                this.mConnectionResult = null;
                return;
            }
        }
        this.mConnectOnStart = true;
        Log.d(TAG, "GameHelper: Starting USER-INITIATED sign-in flow.");
        this.mUserInitiatedSignIn = true;
        if (this.mConnectionResult != null) {
            Log.d(TAG, "GameHelper: beginUserInitiatedSignIn: continuing pending sign-in flow.");
            this.mConnecting = true;
            resolveConnectionResult();
        } else {
            Log.d(TAG, "GameHelper: beginUserInitiatedSignIn: starting new sign-in flow.");
            this.mConnecting = true;
            connect();
        }
    }

    public void connect() {
        if (this.isAuthenticated) {
            Log.d(TAG, "GameHelper: Already connected.");
            handleAuthenticationResult(Boolean.valueOf(this.isAuthenticated));
        } else {
            Log.d(TAG, "GameHelper: Starting connection.");
            this.mConnecting = true;
            this.mGamesSignInClient.signIn();
            this.mGamesSignInClient.signIn().addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f19083a.lambda$connect$0(task);
                }
            });
        }
    }

    public void disconnect() {
        Log.w(TAG, "!!! TODO: GameHelper WARNING: disconnect() called.");
    }

    public String getAvatarUrl() {
        return this.mAvatarUrl;
    }

    public void getCurrentPlayer() {
        Log.d(TAG, "getCurrentPlayer");
        PlayGames.getPlayersClient(this.mActivity).getCurrentPlayerId().addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.m
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f19085a.lambda$getCurrentPlayer$1(task);
            }
        });
        PlayGames.getPlayersClient(this.mActivity).getCurrentPlayer().addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.n
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f19086a.lambda$getCurrentPlayer$2(task);
            }
        });
    }

    public String getPlayerId() {
        return this.mPlayerId;
    }

    public Task getServerAuthCode() {
        if (this.isAuthenticated) {
            return this.mGamesSignInClient.requestServerSideAccess(this.mActivity.getString(com.gameloft.android.ANMP.GloftGGHM.R.string.L1), false);
        }
        return null;
    }

    int getSignInAttempts() {
        return this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0).getInt("KEY_SIGN_IN_CANCELLATIONS", 0);
    }

    public SignInFailureReason getSignInError() {
        return this.mSignInFailureReason;
    }

    public String getUserName() {
        return this.mUserName;
    }

    void giveUp(SignInFailureReason signInFailureReason) {
        this.mConnectOnStart = false;
        disconnect();
        this.mSignInFailureReason = signInFailureReason;
        if (signInFailureReason.mActivityResultCode == 10004) {
            GameHelperUtils.printMisconfiguredDebugInfo(this.mAppContext);
        }
        if (signInFailureReason.getServiceErrorCode() != 30) {
            showFailureDialog();
        }
        this.mConnecting = false;
        notifyListener(false);
    }

    public boolean hasSignInError() {
        return this.mSignInFailureReason != null;
    }

    public int isGooglePlayServicesAvailable() {
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.mAppContext);
        Log.d(TAG, "Google: isGooglePlayServicesAvailable returned " + iIsGooglePlayServicesAvailable);
        return iIsGooglePlayServicesAvailable;
    }

    public boolean isSignedIn() {
        return this.isSignIned;
    }

    public void loadPlayerNames(String[] strArr) {
        loadPlayerNamesRecursive(strArr, 0, new HashMap());
    }

    int markSignInAttempts() {
        SharedPreferences.Editor editorEdit = this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0).edit();
        editorEdit.putInt("KEY_SIGN_IN_CANCELLATIONS", 1);
        editorEdit.commit();
        return 1;
    }

    void notifyListener(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GameHelper: Notifying LISTENER of sign-in ");
        sb2.append(z10 ? "SUCCESS" : this.mSignInFailureReason != null ? "FAILURE (error)" : "FAILURE (no error)");
        Log.d(TAG, sb2.toString());
        GameHelperListener gameHelperListener = this.mListener;
        if (gameHelperListener != null) {
            if (z10) {
                gameHelperListener.onSignInSucceeded();
            } else {
                gameHelperListener.onSignInFailed();
            }
        }
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GameHelper: onActivityResult: req=");
        sb2.append(i10 == RC_RESOLVE ? "RC_RESOLVE" : String.valueOf(i10));
        sb2.append(", resp=");
        sb2.append(GameHelperUtils.activityResponseCodeToString(i11));
        Log.d(TAG, sb2.toString());
        if (i10 != RC_RESOLVE) {
            Log.d(TAG, "GameHelper: onActivityResult: request code not meant for us. Ignoring.");
            return;
        }
        this.mExpectingResolution = false;
        if (!this.mConnecting) {
            Log.d(TAG, "GameHelper: onActivityResult: ignoring because we are not connecting.");
            return;
        }
        if (i11 == -1) {
            Log.d(TAG, "GameHelper: onAR: Resolution was RESULT_OK, so connecting current client again.");
            connect();
            return;
        }
        if (i11 == 10001) {
            Log.d(TAG, "GameHelper: onAR: Resolution was RECONNECT_REQUIRED, so reconnecting.");
            connect();
            return;
        }
        if (i11 != 0) {
            Log.d(TAG, "GameHelper: onAR: responseCode=" + GameHelperUtils.activityResponseCodeToString(i11) + ", so giving up.");
            giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode(), i11));
            return;
        }
        Log.d(TAG, "GameHelper: onAR: Got a cancellation result, so disconnecting.");
        this.mSignInCancelled = true;
        this.mConnectOnStart = false;
        this.mUserInitiatedSignIn = false;
        this.mSignInFailureReason = null;
        this.mConnecting = false;
        this.mConnectionResult = null;
        Log.d(TAG, "GameHelper: onAR: # of cancellations " + getSignInAttempts() + " --> " + markSignInAttempts() + ", max 1");
        notifyListener(false);
    }

    public void onStart(Activity activity, boolean z10) {
        this.mActivity = activity;
        this.mAppContext = activity.getApplicationContext();
        Log.d(TAG, "GameHelper: onStart");
        assertConfigured("onStart");
        GamesSignInClient gamesSignInClient = PlayGames.getGamesSignInClient(this.mActivity);
        this.mGamesSignInClient = gamesSignInClient;
        gamesSignInClient.isAuthenticated().addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f19084a.lambda$onStart$4(task);
            }
        });
        this.mConnecting = true;
    }

    public void removeClient(int i10) {
        if (HasClient(i10)) {
            this.mRequestedClients = (~i10) & this.mRequestedClients;
        }
    }

    void resetSignInAttempts() {
        SharedPreferences.Editor editorEdit = this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0).edit();
        editorEdit.putInt("KEY_SIGN_IN_CANCELLATIONS", 0);
        editorEdit.commit();
    }

    void resolveConnectionResult() {
        if (this.mExpectingResolution) {
            Log.d(TAG, "GameHelper: We're already expecting the result of a previous resolution.");
            return;
        }
        Log.d(TAG, "GameHelper: resolveConnectionResult: trying to resolve result: " + this.mConnectionResult);
        if (!this.mConnectionResult.hasResolution()) {
            Log.d(TAG, "GameHelper: resolveConnectionResult: result has no resolution. Giving up.");
            giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode()));
            return;
        }
        Log.d(TAG, "GameHelper: Result has resolution. Starting it.");
        try {
            this.mExpectingResolution = true;
            this.mConnectionResult.startResolutionForResult(this.mActivity, RC_RESOLVE);
        } catch (ActivityNotFoundException unused) {
            Log.d(TAG, "GameHelper: No Activity found to handle null");
            giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode()));
        } catch (IntentSender.SendIntentException unused2) {
            Log.d(TAG, "GameHelper: SendIntentException, so connecting again.");
            connect();
        }
    }

    public void setConnectOnStart(boolean z10) {
        Log.d(TAG, "GameHelper: Forcing mConnectOnStart=" + z10);
        this.mConnectOnStart = z10;
    }

    public void setup(GameHelperListener gameHelperListener, int i10) {
        if (this.mSetupDone) {
            Log.e(TAG, "*** GameHelper ERROR: GameHelper: you cannot call GameHelper.setup() more than once!");
            throw new IllegalStateException("GameHelper: you cannot call GameHelper.setup() more than once!");
        }
        this.mListener = gameHelperListener;
        this.mRequestedClients = i10;
        Log.d(TAG, "GameHelper: Setup: requested clients: " + this.mRequestedClients);
        this.mSetupDone = true;
    }

    public void showFailureDialog() {
        SignInFailureReason signInFailureReason = this.mSignInFailureReason;
        if (signInFailureReason != null) {
            int serviceErrorCode = signInFailureReason.getServiceErrorCode();
            int activityResultCode = this.mSignInFailureReason.getActivityResultCode();
            if (this.mShowErrorDialogs) {
                showFailureDialog(this.mActivity, activityResultCode, serviceErrorCode);
                return;
            }
            Log.d(TAG, "GameHelper: Not showing error dialog because mShowErrorDialogs==false. Error was: " + this.mSignInFailureReason);
        }
    }

    public void signOut() {
        Log.d(TAG, "signOut has no Implementation");
    }

    void succeedSignIn() {
        Log.d(TAG, "GameHelper: succeedSignIn");
        this.mSignInFailureReason = null;
        this.mConnectOnStart = true;
        this.mUserInitiatedSignIn = false;
        this.isSignIned = true;
        this.mConnecting = false;
        markSignInAttempts();
        notifyListener(true);
    }

    public static class SignInFailureReason {
        public static final int NO_ACTIVITY_RESULT_CODE = -100;
        int mActivityResultCode;
        int mServiceErrorCode;

        public SignInFailureReason(int i10, int i11) {
            this.mServiceErrorCode = i10;
            this.mActivityResultCode = i11;
        }

        public int getActivityResultCode() {
            return this.mActivityResultCode;
        }

        public int getServiceErrorCode() {
            return this.mServiceErrorCode;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SignInFailureReason(serviceErrorCode:");
            sb2.append(GameHelperUtils.errorCodeToString(this.mServiceErrorCode));
            String str = ")";
            if (this.mActivityResultCode != -100) {
                str = ",activityResultCode:" + GameHelperUtils.activityResponseCodeToString(this.mActivityResultCode) + ")";
            }
            sb2.append(str);
            return sb2.toString();
        }

        public SignInFailureReason(int i10) {
            this(i10, -100);
        }
    }

    static Dialog makeSimpleDialog(Activity activity, String str, String str2) {
        return new AlertDialog.Builder(activity).setMessage(str2).setTitle(str).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
    }

    public Dialog makeSimpleDialog(String str) {
        Activity activity = this.mActivity;
        if (activity == null) {
            Log.e(TAG, "*** GameHelper ERROR: *** makeSimpleDialog failed: no current Activity!");
            return null;
        }
        return makeSimpleDialog(activity, str);
    }

    public static void showFailureDialog(Activity activity, int i10, int i11) {
        Dialog dialogMakeSimpleDialog;
        if (activity == null) {
            Log.e(TAG, "*** GameHelper ERROR: *** No Activity. Can't show failure dialog!");
            return;
        }
        switch (i10) {
            case 10002:
                dialogMakeSimpleDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 1));
                break;
            case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                dialogMakeSimpleDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 3));
                break;
            case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                dialogMakeSimpleDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 2));
                break;
            default:
                dialogMakeSimpleDialog = GooglePlayServicesUtil.getErrorDialog(i11, activity, 1006, null);
                if (dialogMakeSimpleDialog == null) {
                    Log.e(TAG, "*** GameHelper ERROR: No standard error dialog available. Making fallback dialog.");
                    dialogMakeSimpleDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 0) + " " + GameHelperUtils.errorCodeToString(i11));
                }
                break;
        }
        dialogMakeSimpleDialog.show();
    }

    public Dialog makeSimpleDialog(String str, String str2) {
        Activity activity = this.mActivity;
        if (activity == null) {
            Log.e(TAG, "*** GameHelper ERROR: *** makeSimpleDialog failed: no current Activity!");
            return null;
        }
        return makeSimpleDialog(activity, str, str2);
    }
}

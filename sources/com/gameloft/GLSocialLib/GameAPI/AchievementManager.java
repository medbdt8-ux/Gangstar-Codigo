package com.gameloft.GLSocialLib.GameAPI;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public class AchievementManager {
    static final String TAG = "AchievementManager";
    private static AchievementManager s_instance;

    private AchievementManager() {
    }

    public static AchievementManager getInstance() {
        if (s_instance == null) {
            s_instance = new AchievementManager();
        }
        return s_instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$incrementAchievement$2(Task task) {
        if (task.isSuccessful()) {
            GameAPIAndroidGLSocialLib.nativeGameAPIComplete();
        } else {
            Log.d(TAG, "incrementAchievement  failed");
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("incrementAchievement  failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAchievements$0(Activity activity, Task task) {
        if (task.isSuccessful()) {
            activity.startActivityForResult((Intent) task.getResult(), 1001);
        } else {
            Log.d(TAG, "Get Achievements Intent failed");
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Get Achievements Intent failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unlockAchievement$1(Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "Unlock achievement successful");
            GameAPIAndroidGLSocialLib.nativeGameAPIComplete();
        } else {
            Log.d(TAG, "Unlock achievement failed");
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Unlock achievement failed");
        }
    }

    public void incrementAchievement(String str, int i10) {
        GameHelper gameHelperGetGameHelper = GameAPIAndroidGLSocialLib.GetGameHelper();
        if (gameHelperGetGameHelper == null || !gameHelperGetGameHelper.isSignedIn()) {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Client not connected");
            return;
        }
        Activity gameActivity = GameAPIAndroidGLSocialLib.s_instance.getGameActivity();
        if (gameActivity != null) {
            PlayGames.getAchievementsClient(gameActivity).incrementImmediate(str, i10).addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.c
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AchievementManager.lambda$incrementAchievement$2(task);
                }
            });
        } else {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("incrementAchievement failed because there is no initialized activity!");
            Log.e(TAG, "incrementAchievement failed because there is no initialized activity!");
        }
    }

    public void resetAchievement(String str, Activity activity) {
    }

    public void showAchievements() {
        GameHelper gameHelperGetGameHelper = GameAPIAndroidGLSocialLib.GetGameHelper();
        if (gameHelperGetGameHelper == null || !gameHelperGetGameHelper.isSignedIn()) {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("No Game Client connected");
            return;
        }
        final Activity gameActivity = GameAPIAndroidGLSocialLib.s_instance.getGameActivity();
        if (gameActivity != null) {
            PlayGames.getAchievementsClient(gameActivity).getAchievementsIntent().addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AchievementManager.lambda$showAchievements$0(gameActivity, task);
                }
            });
        } else {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Achievements cannot be shown because there is no initialized activity!");
            Log.e(TAG, "Achievements cannot be shown because there is no initialized activity!");
        }
    }

    public void unlockAchievement(String str) {
        GameHelper gameHelperGetGameHelper = GameAPIAndroidGLSocialLib.GetGameHelper();
        if (gameHelperGetGameHelper == null || !gameHelperGetGameHelper.isSignedIn()) {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("No Game Client connected");
            return;
        }
        Activity gameActivity = GameAPIAndroidGLSocialLib.s_instance.getGameActivity();
        if (gameActivity != null) {
            PlayGames.getAchievementsClient(gameActivity).unlockImmediate(str).addOnCompleteListener(new OnCompleteListener() { // from class: com.gameloft.GLSocialLib.GameAPI.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AchievementManager.lambda$unlockAchievement$1(task);
                }
            });
        } else {
            GameAPIAndroidGLSocialLib.nativeGameAPIDidNotComplete("Cannot unlock achievement because there is no initialized activity!");
            Log.e(TAG, "Cannot unlock achievement because there is no initialized activity!");
        }
    }
}

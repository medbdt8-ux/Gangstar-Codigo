package com.gameloft.GLSocialLib.GameAPI;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.google.android.gms.games.GamesActivityResultCodes;

/* JADX INFO: loaded from: classes5.dex */
class GameHelperUtils {
    public static final int ERROR_NO_ACCESS_TOKEN = 30;
    public static final int ERROR_NO_CONTACT_PERMISSION = 33;
    private static final String[] FALLBACK_STRINGS = {"*Unknown error.", "*Failed to sign in. Please check your network connection and try again.", "*The application is incorrectly configured. Check that the package name and signing certificate match the client ID created in Developer Console. Also, if the application is not yet published, check that the account you are trying to sign in with is listed as a tester account. See logs for more information.", "*License check failed."};
    private static final int[] RES_IDS = {R.string.P1, R.string.O1, R.string.M1, R.string.N1};
    public static final int R_APP_MISCONFIGURED = 2;
    public static final int R_LICENSE_FAILED = 3;
    public static final int R_SIGN_IN_FAILED = 1;
    public static final int R_UNKNOWN_ERROR = 0;

    GameHelperUtils() {
    }

    static String activityResponseCodeToString(int i10) {
        if (i10 == -1) {
            return "RESULT_OK";
        }
        if (i10 == 0) {
            return "RESULT_CANCELED";
        }
        switch (i10) {
            case 10001:
                return "RESULT_RECONNECT_REQUIRED";
            case 10002:
                return "SIGN_IN_FAILED";
            case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                return "RESULT_LICENSE_FAILED";
            case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                return "RESULT_APP_MISCONFIGURED";
            default:
                return String.valueOf(i10);
        }
    }

    static void byteToString(StringBuilder sb2, byte b10) {
        int i10 = b10;
        if (b10 < 0) {
            i10 = b10 + 256;
        }
        sb2.append("0123456789ABCDEF".charAt(i10 / 16));
        sb2.append("0123456789ABCDEF".charAt(i10 % 16));
    }

    static String errorCodeToString(int i10) {
        if (i10 == 30) {
            return "ACCESS TOKEN MISSING";
        }
        if (i10 == 33) {
            return "NO CONTACT PERMISSION";
        }
        switch (i10) {
            case 0:
                return "SUCCESS(" + i10 + ")";
            case 1:
                return "SERVICE_MISSING(" + i10 + ")";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED(" + i10 + ")";
            case 3:
                return "SERVICE_DISABLED(" + i10 + ")";
            case 4:
                return "SIGN_IN_REQUIRED(" + i10 + ")";
            case 5:
                return "INVALID_ACCOUNT(" + i10 + ")";
            case 6:
                return "RESOLUTION_REQUIRED(" + i10 + ")";
            case 7:
                return "NETWORK_ERROR(" + i10 + ")";
            case 8:
                return "INTERNAL_ERROR(" + i10 + ")";
            case 9:
                return "SERVICE_INVALID(" + i10 + ")";
            case 10:
                return "DEVELOPER_ERROR(" + i10 + ")";
            case 11:
                return "LICENSE_CHECK_FAILED(" + i10 + ")";
            default:
                return "Unknown error code " + i10;
        }
    }

    static String getAppIdFromResource(Context context) {
        try {
            Resources resources = context.getResources();
            return resources.getString(resources.getIdentifier("app_id", TypedValues.Custom.S_STRING, context.getPackageName()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "??? (failed to retrieve APP ID)";
        }
    }

    static String getString(Context context, int i10) {
        if (i10 < 0 || i10 >= RES_IDS.length) {
            i10 = 0;
        }
        int i11 = RES_IDS[i10];
        try {
            return context.getString(i11);
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.w("GameHelper", "*** GameHelper could not found resource id #" + i11 + ". This probably happened because you included it as a stand-alone JAR. BaseGameUtils should be compiled as a LIBRARY PROJECT, so that it can access its resources. Using a fallback string.");
            return FALLBACK_STRINGS[i10];
        }
    }

    static void printMisconfiguredDebugInfo(Context context) {
        Log.w("GameHelper", "****");
        Log.w("GameHelper", "****");
        Log.w("GameHelper", "**** APP NOT CORRECTLY CONFIGURED TO USE GOOGLE PLAY GAME SERVICES");
        Log.w("GameHelper", "**** This is usually caused by one of these reasons:");
        Log.w("GameHelper", "**** (1) Your package name and certificate fingerprint do not match");
        Log.w("GameHelper", "****     the client ID you registered in Developer Console.");
        Log.w("GameHelper", "**** (2) Your App ID was incorrectly entered.");
        Log.w("GameHelper", "**** (3) Your game settings have not been published and you are ");
        Log.w("GameHelper", "****     trying to log in with an account that is not listed as");
        Log.w("GameHelper", "****     a test account.");
        Log.w("GameHelper", "****");
        if (context == null) {
            Log.w("GameHelper", "*** (no Context, so can't print more debug info)");
            return;
        }
        Log.w("GameHelper", "**** To help you debug, here is the information about this app");
        Log.w("GameHelper", "**** Package name         : " + context.getPackageName());
        Log.w("GameHelper", "**** App ID from          : " + getAppIdFromResource(context));
        Log.w("GameHelper", "****");
        Log.w("GameHelper", "**** Check that the above information matches your setup in ");
        Log.w("GameHelper", "**** Developer Console. Also, check that you're logging in with the");
        Log.w("GameHelper", "**** right account (it should be listed in the Testers section if");
        Log.w("GameHelper", "**** your project is not yet published).");
        Log.w("GameHelper", "****");
        Log.w("GameHelper", "**** For more information, refer to the troubleshooting guide:");
        Log.w("GameHelper", "****   http://developers.google.com/games/services/android/troubleshooting");
    }
}

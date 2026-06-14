package com.singular.sdk.internal;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.room.util.CursorUtil;
import com.singular.sdk.internal.InstallReferrer.SLInstallReferrerCompletionHandler;
import com.singular.sdk.internal.InstallReferrer.SLInstallReferrerService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class SLMetaReferrer implements SLInstallReferrerService {
    private static final String sourceName = "facebook";

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.singular.sdk.internal.InstallReferrer.SLInstallReferrerService
    public void fetchReferrer(Context context, SLInstallReferrerCompletionHandler sLInstallReferrerCompletionHandler) {
        Cursor cursorQuery;
        Uri uri;
        CursorUtil.AnonymousClass2 anonymousClass2 = 0;
        if (context == null) {
            sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
            return;
        }
        String str = SingularInstance.getInstance().getSingularConfig().facebookAppId;
        try {
            if (Utils.isEmptyOrNull(str)) {
                sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
                return;
            }
            try {
                String[] strArr = {"install_referrer", "is_ct", "actual_timestamp"};
                if (context.getPackageManager().resolveContentProvider(Constants.FACEBOOK_CONTENT_URI_STRING, 0) != null) {
                    uri = Uri.parse(String.format("content://%s/%s", Constants.FACEBOOK_CONTENT_URI_STRING, str));
                } else {
                    if (context.getPackageManager().resolveContentProvider(Constants.INSTAGRAM_CONTENT_URI_STRING, 0) == null) {
                        sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
                        return;
                    }
                    uri = Uri.parse(String.format("content://%s/%s", Constants.INSTAGRAM_CONTENT_URI_STRING, str));
                }
                cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                try {
                } catch (Exception unused) {
                    sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
                    if (cursorQuery == null) {
                        return;
                    }
                }
            } catch (Exception unused2) {
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (anonymousClass2 != 0) {
                    anonymousClass2.close();
                }
                throw th;
            }
            if (cursorQuery == null) {
                sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                sLInstallReferrerCompletionHandler.onInstallReferrerReceived(null);
                cursorQuery.close();
                return;
            }
            int columnIndex = cursorQuery.getColumnIndex("install_referrer");
            int columnIndex2 = cursorQuery.getColumnIndex("actual_timestamp");
            int columnIndex3 = cursorQuery.getColumnIndex("is_ct");
            int i10 = -1;
            String string = (columnIndex == -1 || cursorQuery.getType(columnIndex) != 3) ? null : cursorQuery.getString(columnIndex);
            int i11 = (columnIndex2 == -1 || cursorQuery.getType(columnIndex2) != 3) ? -1 : Integer.parseInt(cursorQuery.getString(columnIndex2));
            if (columnIndex3 != -1 && cursorQuery.getType(columnIndex3) == 3) {
                i10 = Integer.parseInt(cursorQuery.getString(columnIndex3));
            }
            HashMap map = new HashMap();
            map.put("facebook_install_referrer", string);
            map.put("facebook_actual_timestamp", Integer.valueOf(i11));
            map.put("facebook_is_ct", Integer.valueOf(i10));
            sLInstallReferrerCompletionHandler.onInstallReferrerReceived(map);
            cursorQuery.close();
        } catch (Throwable th2) {
            th = th2;
            anonymousClass2 = Constants.INSTAGRAM_CONTENT_URI_STRING;
        }
    }
}

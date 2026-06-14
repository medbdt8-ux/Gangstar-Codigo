package com.kpadplayer.general;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C;
import com.kpadplayer.general.enums.ContentType;
import com.kpadplayer.general.parentalLock.ParentalLockDialog;
import com.kpadplayer.general.structure.ContentItem;
import com.kpadplayer.general.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ContentExecutionHandler {
    public static final int CLICK_REGULATION_TIME_FRAME = 1700;
    public static final int PROMOTED_CONTENT_CLICK_RESTORE_TIMEOUT = 3000;
    public static final String TAG = "ContentExecutionHandler";
    public static long mLastClickActionTimeStamp;
    protected static Utils.StaticHandler mStaticHandler;

    /* JADX INFO: renamed from: com.kpadplayer.general.ContentExecutionHandler$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$general$enums$ContentType;

        static {
            int[] iArr = new int[ContentType.values().length];
            $SwitchMap$com$kpadplayer$general$enums$ContentType = iArr;
            try {
                iArr[ContentType.GOOGLE_PLAY_APPLICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$ContentType[ContentType.EXTERNAL_BROWSER_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$ContentType[ContentType.HTML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface IOnHandleClickListener {
        void onRestoreClick();
    }

    public interface IOnParentalLockStatusListener {
        void onLockActive(boolean z10);

        void onLockNotActive();
    }

    public static void checkForParentalLock(Context context, final IOnParentalLockStatusListener iOnParentalLockStatusListener) {
        if (ParentalLockDialog.isParentalLockActive(context)) {
            ParentalLockDialog.startParentalDialog(context, true, 0.5f, 0.5f, new ParentalLockDialog.IOnParentalDialogListener() { // from class: com.kpadplayer.general.ContentExecutionHandler.4
                @Override // com.kpadplayer.general.parentalLock.ParentalLockDialog.IOnParentalDialogListener
                public void onCloseDialog() {
                }

                @Override // com.kpadplayer.general.parentalLock.ParentalLockDialog.IOnParentalDialogListener
                public void onInputPass(boolean z10) {
                    iOnParentalLockStatusListener.onLockActive(z10);
                }
            });
        } else {
            iOnParentalLockStatusListener.onLockNotActive();
        }
    }

    private static Utils.StaticHandler getUiHandlerInstance() {
        if (mStaticHandler == null) {
            mStaticHandler = new Utils.StaticHandler(Looper.getMainLooper()) { // from class: com.kpadplayer.general.ContentExecutionHandler.5
                @Override // com.kpadplayer.general.utils.Utils.StaticHandler, android.os.Handler
                public void handleMessage(Message message) {
                }
            };
        }
        return mStaticHandler;
    }

    public static void handleContentItemClick(final Context context, final ContentItem contentItem, final String str, final String str2, final int i10, boolean z10, final IOnHandleClickListener iOnHandleClickListener) {
        if (System.currentTimeMillis() - mLastClickActionTimeStamp > 1700) {
            int i11 = AnonymousClass6.$SwitchMap$com$kpadplayer$general$enums$ContentType[contentItem.getContentType().ordinal()];
            if (i11 == 1) {
                checkForParentalLock(context, new IOnParentalLockStatusListener() { // from class: com.kpadplayer.general.ContentExecutionHandler.1
                    @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
                    public void onLockActive(boolean z11) {
                        if (z11) {
                            ContentExecutionHandler.onGooglePlayApp(context, contentItem, str, str2, i10);
                        }
                    }

                    @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
                    public void onLockNotActive() {
                        ContentExecutionHandler.onGooglePlayApp(context, contentItem, str, str2, i10);
                    }
                });
            } else if (i11 != 2) {
                if (i11 == 3) {
                    onHtmlItemClick(context, contentItem, str, str2, i10, z10);
                }
            } else if (contentItem.isPromoted()) {
                checkForParentalLock(context, new IOnParentalLockStatusListener() { // from class: com.kpadplayer.general.ContentExecutionHandler.2
                    @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
                    public void onLockActive(boolean z11) {
                        if (z11) {
                            ContentExecutionHandler.onExternalLinkItemClick(context, contentItem, str, str2, i10);
                        }
                    }

                    @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
                    public void onLockNotActive() {
                        ContentExecutionHandler.onExternalLinkItemClick(context, contentItem, str, str2, i10);
                    }
                });
            } else {
                onExternalLinkItemClick(context, contentItem, str, str2, i10);
            }
            mLastClickActionTimeStamp = System.currentTimeMillis();
            getUiHandlerInstance().removeCallbacksAndMessages(null);
            getUiHandlerInstance().postDelayed(new Runnable() { // from class: com.kpadplayer.general.ContentExecutionHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IOnHandleClickListener iOnHandleClickListener2 = iOnHandleClickListener;
                        if (iOnHandleClickListener2 != null) {
                            iOnHandleClickListener2.onRestoreClick();
                        }
                    } catch (Exception unused) {
                    }
                }
            }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onExternalLinkItemClick(Context context, ContentItem contentItem, String str, String str2, int i10) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(contentItem.getData()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    protected static void onGooglePlayApp(Context context, ContentItem contentItem, String str, String str2, int i10) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + contentItem.getId()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    protected static void onHtmlItemClick(Context context, ContentItem contentItem, String str, String str2, int i10, boolean z10) {
    }

    protected static void onUrlItemClick(Context context, ContentItem contentItem, String str, String str2, int i10, boolean z10) {
    }
}

package com.gameloft.glads;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public class UserAgent {
    long parent;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UserAgent.this.OnUserAgentReceived(new WebView(Utils.GetContext()).getSettings().getUserAgentString());
            } catch (Exception | UnsatisfiedLinkError e10) {
                e10.printStackTrace();
            }
        }
    }

    public UserAgent(long j10) {
        synchronized (this) {
            this.parent = j10;
        }
    }

    public static native void NativeOnUserAgentReceived(long j10, String str);

    public void Initialize() {
        Utils.PostOnMainThreadDelayed(new a(), 500L);
    }

    void OnUserAgentReceived(String str) {
        synchronized (this) {
            try {
                long j10 = this.parent;
                if (j10 != 0) {
                    NativeOnUserAgentReceived(j10, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Release() {
        synchronized (this) {
            this.parent = 0L;
        }
    }
}

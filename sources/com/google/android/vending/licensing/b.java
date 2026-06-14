package com.google.android.vending.licensing;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.vending.licensing.util.Base64;
import com.google.android.vending.licensing.util.Base64DecoderException;
import i3.c;
import i3.d;
import i3.g;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;

/* JADX INFO: loaded from: classes5.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f25962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f25963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f25966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f25967f;

    b(g gVar, c cVar, d dVar, int i10, String str, String str2) {
        this.f25962a = gVar;
        this.f25967f = cVar;
        this.f25963b = dVar;
        this.f25964c = i10;
        this.f25965d = str;
        this.f25966e = str2;
    }

    private void a(int i10) {
        this.f25963b.applicationError(i10);
    }

    private void b() {
        this.f25963b.dontAllow(561);
    }

    private void c(int i10, ResponseData responseData) {
        this.f25962a.processServerResponse(i10, responseData);
        if (this.f25962a.allowAccess()) {
            this.f25963b.allow(i10);
        } else {
            this.f25963b.dontAllow(i10);
        }
    }

    public d getCallback() {
        return this.f25963b;
    }

    public int getNonce() {
        return this.f25964c;
    }

    public String getPackageName() {
        return this.f25965d;
    }

    public void verify(PublicKey publicKey, int i10, String str, String str2) {
        ResponseData responseData;
        String str3;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            try {
                Signature signature = Signature.getInstance("SHA1withRSA");
                signature.initVerify(publicKey);
                if (str == null) {
                    Log.e("LicenseValidator", "Signature verification failed (signedData is null).");
                    b();
                    return;
                }
                signature.update(str.getBytes());
                if (!signature.verify(Base64.decode(str2))) {
                    Log.e("LicenseValidator", "Signature verification failed.");
                    b();
                    return;
                }
                try {
                    ResponseData responseData2 = ResponseData.parse(str);
                    if (responseData2.f25937a != i10) {
                        Log.e("LicenseValidator", "Response codes don't match.");
                        b();
                        return;
                    }
                    if (responseData2.f25938b != this.f25964c) {
                        Log.e("LicenseValidator", "Nonce doesn't match.");
                        b();
                        return;
                    }
                    if (!responseData2.f25939c.equals(this.f25965d)) {
                        Log.e("LicenseValidator", "Package name doesn't match.");
                        b();
                        return;
                    } else {
                        if (!responseData2.f25940d.equals(this.f25966e)) {
                            Log.e("LicenseValidator", "Version codes don't match.");
                            b();
                            return;
                        }
                        String str4 = responseData2.f25941e;
                        if (TextUtils.isEmpty(str4)) {
                            Log.e("LicenseValidator", "User identifier is empty.");
                            b();
                            return;
                        } else {
                            responseData = responseData2;
                            str3 = str4;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    Log.e("LicenseValidator", "Could not parse response.");
                    b();
                    return;
                }
            } catch (Base64DecoderException unused2) {
                Log.e("LicenseValidator", "Could not Base64-decode signature.");
                b();
                return;
            } catch (InvalidKeyException unused3) {
                a(5);
                return;
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            } catch (SignatureException e11) {
                throw new RuntimeException(e11);
            }
        } else {
            str3 = null;
            responseData = null;
        }
        if (i10 != 0) {
            if (i10 == 1) {
                c(561, responseData);
                return;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    a(3);
                    return;
                }
                if (i10 == 4) {
                    Log.w("LicenseValidator", "An error has occurred on the licensing server.");
                    c(291, responseData);
                    return;
                }
                if (i10 == 5) {
                    Log.w("LicenseValidator", "Licensing server is refusing to talk to this device, over quota.");
                    c(291, responseData);
                    return;
                }
                switch (i10) {
                    case 257:
                        Log.w("LicenseValidator", "Error contacting licensing server.");
                        c(291, responseData);
                        return;
                    case 258:
                        a(1);
                        return;
                    case 259:
                        a(2);
                        return;
                    default:
                        Log.e("LicenseValidator", "Unknown response code for license check.");
                        b();
                        return;
                }
            }
        }
        c(this.f25967f.isDeviceAllowed(str3), responseData);
    }
}

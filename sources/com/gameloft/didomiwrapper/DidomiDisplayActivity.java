package com.gameloft.didomiwrapper;

import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.events.EventListener;
import io.didomi.sdk.events.HideNoticeEvent;
import io.didomi.sdk.events.HidePreferencesEvent;
import io.didomi.sdk.events.ShowNoticeEvent;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class DidomiDisplayActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20317q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicBoolean f20316p = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    a f20318r = new a();

    public class a extends EventListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f20319c = false;

        public a() {
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void hideNotice(@NonNull HideNoticeEvent hideNoticeEvent) {
            try {
                this.f20319c = false;
                DidomiDisplayActivity.this.finish();
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void hidePreferences(@NonNull HidePreferencesEvent hidePreferencesEvent) {
            try {
                if (this.f20319c) {
                    return;
                }
                DidomiDisplayActivity.this.finish();
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void showNotice(@NonNull ShowNoticeEvent showNoticeEvent) {
            this.f20319c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$onCreate$0(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    public void CloseFromButton(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(e.f20330a);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(d.f20329a), new OnApplyWindowInsetsListener() { // from class: com.gameloft.didomiwrapper.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DidomiDisplayActivity.lambda$onCreate$0(view, windowInsetsCompat);
            }
        });
        Didomi.getInstance().addEventListener((EventListener) this.f20318r);
        this.f20317q = getIntent().getStringExtra("display_type");
        this.f20316p.set(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            Didomi.getInstance().removeEventListener(this.f20318r);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f20316p.compareAndSet(true, false)) {
            try {
                if (Objects.equals(this.f20317q, "ShowNotice")) {
                    Didomi.getInstance().setupUI(this);
                    Didomi.getInstance().showNotice(this);
                } else if (Objects.equals(this.f20317q, "ShowPreferences")) {
                    Didomi.getInstance().showPreferences(this);
                } else if (Objects.equals(this.f20317q, "ShowVendors")) {
                    Didomi.getInstance().showPreferences(this, Didomi.VIEW_VENDORS);
                } else {
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        }
    }
}

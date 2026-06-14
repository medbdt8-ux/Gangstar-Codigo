package com.helpshift.activities;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.helpshift.R$anim;
import com.helpshift.R$drawable;
import com.helpshift.R$id;
import com.helpshift.R$layout;
import com.helpshift.core.HSContext;
import com.helpshift.faq.HSHelpcenterFragment;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ActivityUtil;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.HSTimer;
import com.helpshift.util.Utils;
import com.helpshift.util.ViewUtil;
import d4.t;
import java.util.List;
import org.json.JSONException;
import z3.a;

/* JADX INFO: loaded from: classes7.dex */
public class HSMainActivity extends AppCompatActivity implements View.OnClickListener, a, y3.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f30945p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View f30946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View f30947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f30948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FragmentManager f30949t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private f4.a f30950u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30951v;

    private HSHelpcenterFragment D() {
        Fragment fragmentE = E();
        if (fragmentE == null) {
            return (HSHelpcenterFragment) this.f30949t.findFragmentByTag("HelpCenter");
        }
        if (fragmentE instanceof HSHelpcenterFragment) {
            return (HSHelpcenterFragment) fragmentE;
        }
        return null;
    }

    private Fragment E() {
        if (this.f30949t.getBackStackEntryCount() == 0) {
            return null;
        }
        return this.f30949t.findFragmentById(R$id.f30901c);
    }

    private void F() {
        ViewUtil.setVisibility(this.f30945p, false);
    }

    private void G(Intent intent, boolean z10) {
        if (!l(intent)) {
            N();
            return;
        }
        Bundle extras = intent.getExtras();
        if (K(extras)) {
            Q(z10, O(extras));
        } else {
            P(intent, z10);
        }
        F();
    }

    private void H() {
        FragmentManager fragmentManager = this.f30949t;
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: z3.b
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.f83537a.L();
            }
        });
    }

    private void I() {
        this.f30945p = findViewById(R$id.f30909k);
        this.f30948s = (ImageView) findViewById(R$id.f30902d);
        findViewById(R$id.f30908j).setOnClickListener(this);
        findViewById(R$id.f30910l).setOnClickListener(this);
    }

    private boolean J(Bundle bundle) {
        return "HELP_CENTER_SERVICE_FLAG".equalsIgnoreCase(bundle.getString("SERVICE_MODE"));
    }

    private boolean K(Bundle bundle) {
        return "WEBCHAT_SERVICE_FLAG".equalsIgnoreCase(bundle.getString("SERVICE_MODE"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        Fragment fragmentE = E();
        if (fragmentE == null) {
            R(false, true);
        } else if (fragmentE instanceof t) {
            R(false, false);
        } else if (fragmentE instanceof HSHelpcenterFragment) {
            R(true, false);
        }
    }

    private void M() {
        PackageInfo currentWebViewPackage;
        if (Build.VERSION.SDK_INT < 26 || (currentWebViewPackage = WebView.getCurrentWebViewPackage()) == null || Utils.isEmpty(currentWebViewPackage.versionName)) {
            return;
        }
        HSContext.getInstance().getConfigManager().saveWebViewVersion(currentWebViewPackage.versionName);
    }

    private void N() {
        ViewUtil.setVisibility(this.f30945p, true);
    }

    private String O(Bundle bundle) {
        return bundle.getString("source");
    }

    private void P(Intent intent, boolean z10) {
        HSHelpcenterFragment hSHelpcenterFragmentNewInstance = HSHelpcenterFragment.newInstance(intent.getExtras());
        hSHelpcenterFragmentNewInstance.setFragmentTransactionListener(this);
        FragmentTransaction fragmentTransactionBeginTransaction = this.f30949t.beginTransaction();
        fragmentTransactionBeginTransaction.add(R$id.f30901c, hSHelpcenterFragmentNewInstance, "HelpCenter");
        if (z10) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void Q(boolean z10, String str) {
        HSLogger.d("chatActvty", "Trying to start webchat flow");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R$id.f30901c);
        List<Fragment> fragments = supportFragmentManager.getFragments();
        if (fragmentFindFragmentById instanceof t) {
            HSLogger.d("chatActvty", "HSChatFragment is at top of stack, resuming");
            if ("proactive".equals(str)) {
                HSLogger.d("chatActvty", "Update config with proactive outbound config in same webchat session");
                ((t) fragmentFindFragmentById).setWebchatSourceChanged("proactive");
            }
            ((t) fragmentFindFragmentById).setTransactionListener(this);
            return;
        }
        if ((fragmentFindFragmentById instanceof HSHelpcenterFragment) && Utils.isNotEmpty(fragments)) {
            HSLogger.d("chatActvty", "HSHelpcenterFragment at top and HSChatFragment in stack, removing chat fragment");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("HSChatFragment");
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            supportFragmentManager.executePendingTransactions();
        }
        HSLogger.d("chatActvty", "Creating new HSChatFragment: " + str + ", add to backstack: " + z10);
        if (HSContext.getInstance().isIsWebchatOpenedFromHelpcenter()) {
            HSTimer.setStartTime("helpcenter");
        }
        if ("notification".equalsIgnoreCase(str)) {
            HSTimer.setStartTime("notification");
        }
        Bundle bundle = new Bundle();
        bundle.putString("source", str.toLowerCase());
        t tVar = new t();
        tVar.setArguments(bundle);
        tVar.setTransactionListener(this);
        FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
        if (z10) {
            this.f30951v = true;
            int i10 = R$anim.f30895b;
            int i11 = R$anim.f30894a;
            fragmentTransactionBeginTransaction2.setCustomAnimations(i10, i11, i10, i11);
        }
        fragmentTransactionBeginTransaction2.add(R$id.f30901c, tVar, "HSChatFragment");
        if (z10) {
            fragmentTransactionBeginTransaction2.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
    }

    private void R(boolean z10, boolean z11) {
        changeStatusBarColor(((z11 && this.f30951v) || z10) ? this.f30950u.getUiConfigDataOfHelpcenter() : this.f30950u.getUiConfigDataOfWebchat());
    }

    private boolean l(Intent intent) {
        if (intent.getExtras() == null) {
            return false;
        }
        if (HSContext.getInstance().getDevice().isOnline()) {
            return true;
        }
        this.f30948s.setImageResource(R$drawable.f30898c);
        return false;
    }

    @Override // z3.a
    public void changeStatusBarColor(String str) {
        ViewUtil.setStatusBarColor(this, str, this.f30947r);
    }

    @Override // y3.a
    public void closeActivity() {
        finish();
    }

    @Override // z3.a
    public void closeHelpcenter() {
        onBackPressed();
    }

    @Override // z3.a
    public void closeWebchat() {
        onBackPressed();
    }

    @Override // z3.a
    public void handleBackPress(boolean z10) {
        if (z10) {
            return;
        }
        if (E() == null) {
            HSLogger.d("chatActvty", "HSMainActivity handleBackPress, back press delegated to super");
            super.onBackPressed();
        } else if (this.f30949t.getBackStackEntryCount() > 0) {
            HSLogger.d("chatActvty", "HSMainActivity handleBackPress, popping backstack");
            this.f30949t.popBackStack();
        }
    }

    public boolean isWebchatFragmentInStack() {
        boolean z10 = getSupportFragmentManager().findFragmentByTag("HSChatFragment") != null;
        HSLogger.d("chatActvty", "isWebchatFragmentInStack: " + z10);
        return z10;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HSLogger.d("chatActvty", "HSMainActivity back press");
        List<Fragment> fragments = this.f30949t.getFragments();
        Fragment fragmentE = E();
        if (fragmentE == null) {
            HSHelpcenterFragment hSHelpcenterFragment = (HSHelpcenterFragment) this.f30949t.findFragmentByTag("HelpCenter");
            if (hSHelpcenterFragment != null && hSHelpcenterFragment.canHelpCenterNavigateBack()) {
                HSLogger.d("chatActvty", "HSMainActivity topFragment null, handle back from Helpcenter");
                hSHelpcenterFragment.helpcenterWebviewGoBack();
                return;
            }
            t tVar = (t) this.f30949t.findFragmentByTag("HSChatFragment");
            if (tVar != null) {
                HSLogger.d("chatActvty", "HSMainActivity topFragment null, handle back from Webchat");
                tVar.handleBackPress();
                return;
            }
            HSLogger.d("chatActvty", "HSMainActivity topFragment null, back press delegated to super");
        }
        if (fragmentE instanceof HSHelpcenterFragment) {
            HSHelpcenterFragment hSHelpcenterFragment2 = (HSHelpcenterFragment) fragmentE;
            if (hSHelpcenterFragment2.canHelpCenterNavigateBack()) {
                HSLogger.d("chatActvty", "HSMainActivity topFragment not null, handle back press with Helpcenter");
                hSHelpcenterFragment2.helpcenterWebviewGoBack();
                return;
            }
        }
        if (fragmentE instanceof t) {
            HSLogger.d("chatActvty", "HSMainActivity topFragment not null, handle back press from Webchat");
            ((t) fragmentE).handleBackPress();
            return;
        }
        if (this.f30949t.getBackStackEntryCount() == 1 && Utils.isNotEmpty(fragments) && fragments.size() == 1) {
            HSLogger.d("chatActvty", "HSMainActivity only one fragment left, finishing activity");
            finish();
        } else if (this.f30949t.getBackStackEntryCount() <= 0) {
            super.onBackPressed();
        } else {
            HSLogger.d("chatActvty", "HSMainActivity all check failed, popping backstack");
            this.f30949t.popBackStack();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.f30910l) {
            finish();
        } else if (id2 == R$id.f30908j) {
            G(getIntent(), false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        try {
            if (!HSContext.G.get()) {
                bundle = null;
            }
            super.onCreate(bundle);
            if (!HSContext.G.get()) {
                Log.e("chatActvty", "Install call not successful, falling back to launcher activity");
                ActivityUtil.startLauncherActivityAndFinish(this);
                return;
            }
            HSLogger.d("chatActvty", "HSMainActivity onCreate after install call check");
            setContentView(R$layout.f30915a);
            this.f30946q = findViewById(R$id.f30913o);
            View viewFindViewById = findViewById(R$id.f30914p);
            this.f30947r = viewFindViewById;
            ViewUtil.handleEdgeToEdgeLayout(this.f30946q, viewFindViewById);
            try {
                setRequestedOrientation(HSContext.getInstance().getPersistentStorage().getRequestedScreenOrientation());
            } catch (Exception e10) {
                HSLogger.e("chatActvty", "Error setting orientation.", e10);
            }
            if (!ApplicationUtil.isWebViewAvailable(this)) {
                Toast.makeText(getApplicationContext(), "Webview is not installed on your device!", 1).show();
                finish();
                return;
            }
            I();
            M();
            HSContext hSContext = HSContext.getInstance();
            HSContext.getInstance().getAnalyticsEventDM().sendAllEvents();
            this.f30949t = getSupportFragmentManager();
            this.f30950u = hSContext.getConfigManager();
            G(getIntent(), false);
            H();
            HSContext.getInstance().setHSActivityHandler(Integer.valueOf(hashCode()), this);
        } catch (Exception e11) {
            Log.e("chatActvty", "Caught exception in HSMainActivity.onCreate()", e11);
            if (HSContext.G.get()) {
                return;
            }
            ActivityUtil.startLauncherActivityAndFinish(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() throws JSONException {
        super.onDestroy();
        HSLogger.d("chatActvty", "HSMainActivity onDestroy");
        if (HSContext.G.get()) {
            HSContext hSContext = HSContext.getInstance();
            hSContext.clearHSActivityHandler(Integer.valueOf(hashCode()));
            hSContext.getAnalyticsEventDM().sendQuitEvent();
            hSContext.getNotificationManager().showProactiveInAppNotificationIfPresent(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        HSLogger.d("chatActvty", "HSMainActivity onNewIntent");
        if (l(intent)) {
            Bundle extras = intent.getExtras();
            HSLogger.d("chatActvty", "HSMainActivity onNewIntent source: " + extras.getString("source"));
            HSHelpcenterFragment hSHelpcenterFragmentD = D();
            if (hSHelpcenterFragmentD == null || !J(extras)) {
                G(intent, true);
            } else {
                hSHelpcenterFragmentD.reloadIframe(extras);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        HSLogger.d("chatActvty", "HSMainActivity onStart");
        HSContext hSContext = HSContext.getInstance();
        hSContext.setSdkIsOpen(true);
        hSContext.getHsEventProxy().sendEvent("helpshiftSessionStarted", null);
        hSContext.getUserManager().stopIdentityDataSyncPoller("sdk_open");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        HSLogger.d("chatActvty", "HSMainActivity onStop");
        HSContext hSContext = HSContext.getInstance();
        hSContext.setSdkIsOpen(false);
        hSContext.getHsEventProxy().sendEvent("helpshiftSessionEnded", null);
        hSContext.getUserManager().startIdentityDataSyncPoller("sdk_close");
    }

    @Override // z3.a
    public void openWebchat() {
        Q(true, "helpcenter");
    }
}

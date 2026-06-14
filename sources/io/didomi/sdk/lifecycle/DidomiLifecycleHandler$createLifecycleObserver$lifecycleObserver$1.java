package io.didomi.sdk.lifecycle;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.exceptions.DidomiNotReadyException;
import io.didomi.sdk.functionalinterfaces.DidomiCallable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DidomiLifecycleHandler$createLifecycleObserver$lifecycleObserver$1 implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f66489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ DidomiLifecycleHandler f66490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ FragmentActivity f66491c;

    DidomiLifecycleHandler$createLifecycleObserver$lifecycleObserver$1(DidomiLifecycleHandler didomiLifecycleHandler, FragmentActivity fragmentActivity) {
        this.f66490b = didomiLifecycleHandler;
        this.f66491c = fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Didomi didomi, FragmentActivity activity) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(didomi, "$didomi");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        if (didomi.getUiStateRepository$android_release().a()) {
            didomi.getUiStateRepository$android_release().a(false);
        } else {
            didomi.showNotice(activity);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.areEqual(this.f66491c, this.f66490b.f66488c)) {
            this.f66490b.f66488c = null;
            if (!this.f66491c.isFinishing() && !this.f66491c.isChangingConfigurations()) {
                a();
            }
        }
        this.f66491c.getLifecycle().removeObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.areEqual(this.f66490b.f66488c, this.f66491c)) {
            this.f66489a = true;
        } else {
            this.f66491c.getLifecycle().removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(@NotNull LifecycleOwner owner) throws Exception {
        Intrinsics.checkNotNullParameter(owner, "owner");
        final Didomi companion = Didomi.Companion.getInstance();
        if (this.f66490b.a()) {
            a(this.f66491c);
        } else {
            if (this.f66489a) {
                return;
            }
            final FragmentActivity fragmentActivity = this.f66491c;
            companion.onReady(new DidomiCallable() { // from class: io.didomi.sdk.lifecycle.a
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() throws DidomiNotReadyException {
                    DidomiLifecycleHandler$createLifecycleObserver$lifecycleObserver$1.a(companion, fragmentActivity);
                }
            });
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    private final void a() throws DidomiNotReadyException {
        this.f66490b.f66487b = false;
        this.f66490b.f66486a = false;
        Didomi companion = Didomi.Companion.getInstance();
        DidomiLifecycleHandler didomiLifecycleHandler = this.f66490b;
        if (companion.isReady()) {
            if (companion.isPreferencesVisible()) {
                didomiLifecycleHandler.f66487b = true;
                companion.hidePreferences();
            }
            if (companion.isNoticeVisible()) {
                didomiLifecycleHandler.f66486a = true;
                companion.hideNotice();
            }
        }
    }

    private final void a(FragmentActivity fragmentActivity) throws DidomiNotReadyException {
        if (this.f66490b.f66486a) {
            Didomi.Companion.getInstance().forceShowNotice(fragmentActivity);
        }
        if (this.f66490b.f66487b) {
            Didomi.showPreferences$default(Didomi.Companion.getInstance(), fragmentActivity, null, 2, null);
        }
        this.f66490b.f66487b = false;
        this.f66490b.f66486a = false;
    }
}

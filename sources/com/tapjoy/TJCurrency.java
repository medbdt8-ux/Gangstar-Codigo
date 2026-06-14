package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.a1;
import com.tapjoy.internal.j1;
import com.tapjoy.internal.s0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class TJCurrency {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f53015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJEarnedCurrencyListener f53016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f53017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f53018d = Executors.newSingleThreadExecutor();

    public TJCurrency(Context context) {
        this.f53017c = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public final boolean a() {
        if (this.f53015a == null) {
            if (!this.f53017c.contains(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED)) {
                return false;
            }
            this.f53015a = Boolean.valueOf(this.f53017c.getBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, false));
        }
        return this.f53015a.booleanValue();
    }

    public void awardCurrency(final int i10, final TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (i10 < 0) {
            TapjoyLog.e("Amount must be a positive number for the awardCurrency API");
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Amount must be a positive number for the awardCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.f53018d.submit(new Runnable() { // from class: q5.n
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f81885a.a(i10, tJAwardCurrencyListener);
                }
            });
            return;
        }
        TapjoyLog.e("awardCurrency is not supported with self managed currency");
        if (tJAwardCurrencyListener != null) {
            tJAwardCurrencyListener.onAwardCurrencyResponseFailure("awardCurrency is not supported with self managed currency");
        }
    }

    public void getCurrencyBalance(final TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (!a()) {
            this.f53018d.submit(new Runnable() { // from class: q5.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81882a.a(tJGetCurrencyBalanceListener);
                }
            });
            return;
        }
        TapjoyLog.e("getCurrencyBalance is not supported with self managed currency");
        if (tJGetCurrencyBalanceListener != null) {
            tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("getCurrencyBalance is not supported with self managed currency");
        }
    }

    public void setEarnedCurrencyListener(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        this.f53016b = tJEarnedCurrencyListener;
    }

    public void spendCurrency(final int i10, final TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (i10 < 0) {
            TapjoyLog.e("Amount must be a positive number for the spendCurrency API");
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Amount must be a positive number for the spendCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.f53018d.submit(new Runnable() { // from class: q5.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81878a.a(i10, tJSpendCurrencyListener);
                }
            });
            return;
        }
        TapjoyLog.e("spendCurrency is not supported with self managed currency");
        if (tJSpendCurrencyListener != null) {
            tJSpendCurrencyListener.onSpendCurrencyResponseFailure("spendCurrency is not supported with self managed currency");
        }
    }

    public final /* synthetic */ void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        new a1().a(tJGetCurrencyBalanceListener, this.f53016b, this.f53017c);
    }

    public final /* synthetic */ void a(int i10, TJSpendCurrencyListener tJSpendCurrencyListener) {
        new j1(Integer.valueOf(i10)).a(tJSpendCurrencyListener, this.f53017c);
    }

    public final /* synthetic */ void a(int i10, TJAwardCurrencyListener tJAwardCurrencyListener) throws JSONException {
        new s0(Integer.valueOf(i10)).a(tJAwardCurrencyListener, this.f53017c, TJVerifier.INSTANCE.getTapjoyAwardCurrencyVerifierAndTimeStampParams(i10));
    }
}

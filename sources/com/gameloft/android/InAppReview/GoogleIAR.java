package com.gameloft.android.InAppReview;

import android.app.Activity;
import com.gameloft.android.InAppReview.GoogleIAR;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManagerFactory;
import g3.a;

/* JADX INFO: loaded from: classes5.dex */
public class GoogleIAR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ReviewInfo f20291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f20292b;

    public static void ShowIAR(final Activity activity) {
        a aVarCreate = ReviewManagerFactory.create(activity.getApplicationContext());
        f20292b = aVarCreate;
        aVarCreate.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: v1.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                GoogleIAR.lambda$ShowIAR$1(activity, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ShowIAR$0(Task task) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ShowIAR$1(Activity activity, Task task) {
        if (task.isSuccessful()) {
            ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
            f20291a = reviewInfo;
            f20292b.launchReviewFlow(activity, reviewInfo).addOnCompleteListener(new OnCompleteListener() { // from class: v1.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    GoogleIAR.lambda$ShowIAR$0(task2);
                }
            });
        }
    }
}

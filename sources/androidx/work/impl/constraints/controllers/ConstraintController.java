package androidx.work.impl.constraints.controllers;

import androidx.work.Constraints;
import androidx.work.impl.model.WorkSpec;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ConstraintController {
    boolean hasConstraint(@NotNull WorkSpec workSpec);

    boolean isCurrentlyConstrained(@NotNull WorkSpec workSpec);

    @NotNull
    e track(@NotNull Constraints constraints);
}

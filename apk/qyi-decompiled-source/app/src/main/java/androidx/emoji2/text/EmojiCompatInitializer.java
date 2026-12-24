package androidx.emoji2.text;

import A.C0003d;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.InterfaceC0065e;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements U.b {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Context context) {
        Object objB;
        r rVar = new r(new C0003d(context));
        rVar.f1189b = 1;
        if (k.f1162k == null) {
            synchronized (k.f1161j) {
                try {
                    if (k.f1162k == null) {
                        k.f1162k = new k(rVar);
                    }
                } finally {
                }
            }
        }
        U.a aVarC = U.a.c(context);
        aVarC.getClass();
        synchronized (U.a.f678e) {
            try {
                objB = aVarC.f679a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        final AbstractC0075o lifecycle = ((InterfaceC0079t) objB).getLifecycle();
        lifecycle.a(new InterfaceC0065e() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.InterfaceC0065e
            public final void a() {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new m(), 500L);
                lifecycle.b(this);
            }
        });
    }
}

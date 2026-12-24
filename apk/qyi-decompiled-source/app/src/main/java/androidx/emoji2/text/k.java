package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import g0.AbstractC0143f;
import g0.C0140c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n.C0259c;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f1161j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile k f1162k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1163a;

    /* renamed from: b, reason: collision with root package name */
    public final C0259c f1164b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f1165c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f1166d;

    /* renamed from: e, reason: collision with root package name */
    public final f f1167e;

    /* renamed from: f, reason: collision with root package name */
    public final j f1168f;

    /* renamed from: g, reason: collision with root package name */
    public final H.c f1169g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final d f1170i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1163a = reentrantReadWriteLock;
        this.f1165c = 3;
        j jVar = rVar.f1188a;
        this.f1168f = jVar;
        int i2 = rVar.f1189b;
        this.h = i2;
        this.f1170i = rVar.f1190c;
        this.f1166d = new Handler(Looper.getMainLooper());
        this.f1164b = new C0259c(0);
        this.f1169g = new H.c(12);
        f fVar = new f(this);
        this.f1167e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f1165c = 0;
            } catch (Throwable th) {
                this.f1163a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                jVar.t(new e(fVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static k a() {
        k kVar;
        synchronized (f1161j) {
            try {
                kVar = f1162k;
                if (!(kVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return kVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        this.f1163a.readLock().lock();
        try {
            return this.f1165c;
        } finally {
            this.f1163a.readLock().unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        if (!(this.h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1163a.writeLock().lock();
        try {
            if (this.f1165c == 0) {
                return;
            }
            this.f1165c = 0;
            this.f1163a.writeLock().unlock();
            f fVar = this.f1167e;
            k kVar = fVar.f1155a;
            try {
                kVar.f1168f.t(new e(fVar));
            } catch (Throwable th) {
                kVar.d(th);
            }
        } finally {
            this.f1163a.writeLock().unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1163a.writeLock().lock();
        try {
            this.f1165c = 2;
            arrayList.addAll(this.f1164b);
            this.f1164b.clear();
            this.f1163a.writeLock().unlock();
            this.f1166d.post(new i(arrayList, this.f1165c, th));
        } catch (Throwable th2) {
            this.f1163a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        ArrayList arrayList = new ArrayList();
        this.f1163a.writeLock().lock();
        try {
            this.f1165c = 1;
            arrayList.addAll(this.f1164b);
            this.f1164b.clear();
            this.f1163a.writeLock().unlock();
            this.f1166d.post(new i(arrayList, this.f1165c, null));
        } catch (Throwable th) {
            this.f1163a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence f(CharSequence charSequence, int i2, int i3) {
        w[] wVarArr;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if (!(i2 <= i3)) {
            throw new IllegalArgumentException("start should be <= than end");
        }
        y yVar = null;
        if (charSequence == null) {
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            throw new IllegalArgumentException("start should be < than charSequence length");
        }
        if (!(i3 <= charSequence.length())) {
            throw new IllegalArgumentException("end should be < than charSequence length");
        }
        if (charSequence.length() == 0 || i2 == i3) {
            return charSequence;
        }
        E.h hVar = this.f1167e.f1156b;
        hVar.getClass();
        boolean z2 = charSequence instanceof u;
        if (z2) {
            ((u) charSequence).a();
        }
        if (z2) {
            yVar = new y((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    yVar = new y((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, w.class) <= i3) {
                    yVar = new y();
                    yVar.f1206b = false;
                    yVar.f1207c = new SpannableString(charSequence);
                }
            } finally {
                if (z2) {
                    ((u) charSequence).b();
                }
            }
        }
        if (yVar != null && (wVarArr = (w[]) yVar.f1207c.getSpans(i2, i3, w.class)) != null && wVarArr.length > 0) {
            for (w wVar : wVarArr) {
                int spanStart = yVar.f1207c.getSpanStart(wVar);
                int spanEnd = yVar.f1207c.getSpanEnd(wVar);
                if (spanStart != i3) {
                    yVar.removeSpan(wVar);
                }
                i2 = Math.min(spanStart, i2);
                i3 = Math.max(spanEnd, i3);
            }
        }
        int i4 = i2;
        int i5 = i3;
        if (i4 != i5 && i4 < charSequence.length()) {
            y yVar2 = (y) hVar.p(charSequence, i4, i5, Integer.MAX_VALUE, false, new C0140c(yVar, (H.c) hVar.f127c));
            if (yVar2 != null) {
                Spannable spannable = yVar2.f1207c;
                if (z2) {
                    ((u) charSequence).b();
                }
                return spannable;
            }
            if (!z2) {
                return charSequence;
            }
        } else if (!z2) {
            return charSequence;
        }
        return charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(h hVar) {
        AbstractC0143f.h(hVar, "initCallback cannot be null");
        this.f1163a.writeLock().lock();
        try {
            if (this.f1165c == 1 || this.f1165c == 2) {
                this.f1166d.post(new i(Arrays.asList(hVar), this.f1165c, null));
            } else {
                this.f1164b.add(hVar);
            }
            this.f1163a.writeLock().unlock();
        } catch (Throwable th) {
            this.f1163a.writeLock().unlock();
            throw th;
        }
    }
}

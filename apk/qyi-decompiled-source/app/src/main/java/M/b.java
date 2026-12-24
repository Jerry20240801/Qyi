package M;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f456a;

    /* renamed from: b, reason: collision with root package name */
    public final e f457b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f458c;

    /* renamed from: d, reason: collision with root package name */
    public final File f459d;

    /* renamed from: e, reason: collision with root package name */
    public final String f460e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f461f = false;

    /* renamed from: g, reason: collision with root package name */
    public c[] f462g;
    public byte[] h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f456a = executor;
        this.f457b = eVar;
        this.f460e = str;
        this.f459d = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 <= 34) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = f.h;
                    break;
                case 26:
                    bArr = f.f478g;
                    break;
                case 27:
                    bArr = f.f477f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = f.f476e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = f.f475d;
                    break;
            }
        }
        this.f458c = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f457b.r();
            }
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final int i2, final Serializable serializable) {
        this.f456a.execute(new Runnable() { // from class: M.a
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.f453b.f457b.n(i2, (Serializable) serializable);
            }
        });
    }
}

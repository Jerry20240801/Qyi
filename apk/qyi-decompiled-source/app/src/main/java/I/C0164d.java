package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.qyi.app.R;

/* renamed from: i.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0164d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    public static Configuration f2005f;

    /* renamed from: a, reason: collision with root package name */
    public int f2006a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f2007b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f2008c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f2009d;

    /* renamed from: e, reason: collision with root package name */
    public Resources f2010e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0164d(Context context, int i2) {
        super(context);
        this.f2006a = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Configuration configuration) {
        if (this.f2010e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f2009d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f2009d = new Configuration(configuration);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.f2007b == null) {
            this.f2007b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2007b.setTo(theme);
            }
        }
        this.f2007b.applyStyle(this.f2006a, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Resources getResources() {
        if (this.f2010e == null) {
            Configuration configuration = this.f2009d;
            if (configuration == null) {
                this.f2010e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f2005f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f2005f = configuration2;
                    }
                    if (configuration.equals(f2005f)) {
                    }
                }
                this.f2010e = createConfigurationContext(this.f2009d).getResources();
            }
        }
        return this.f2010e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f2008c == null) {
            this.f2008c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f2008c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f2007b;
        if (theme != null) {
            return theme;
        }
        if (this.f2006a == 0) {
            this.f2006a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f2007b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i2) {
        if (this.f2006a != i2) {
            this.f2006a = i2;
            b();
        }
    }
}

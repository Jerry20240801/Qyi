package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import u.c;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1110k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public Object f1112b;

    /* renamed from: j, reason: collision with root package name */
    public String f1119j;

    /* renamed from: a, reason: collision with root package name */
    public int f1111a = -1;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f1113c = null;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f1114d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f1115e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f1116f = 0;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f1117g = null;
    public PorterDuff.Mode h = f1110k;

    /* renamed from: i, reason: collision with root package name */
    public String f1118i = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str;
        int iIntValue;
        if (this.f1111a == -1) {
            return String.valueOf(this.f1112b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1111a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1111a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1112b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1112b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1119j);
                sb.append(" id=");
                int i2 = this.f1111a;
                if (i2 == -1) {
                    int i3 = Build.VERSION.SDK_INT;
                    Object obj = this.f1112b;
                    if (i3 >= 28) {
                        iIntValue = c.a(obj);
                    } else {
                        iIntValue = 0;
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException e2) {
                            Log.e("IconCompat", "Unable to get icon resource", e2);
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon resource", e3);
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon resource", e4);
                        }
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f1115e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1115e);
                if (this.f1116f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1116f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1112b);
                break;
        }
        if (this.f1117g != null) {
            sb.append(" tint=");
            sb.append(this.f1117g);
        }
        if (this.h != f1110k) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }
}

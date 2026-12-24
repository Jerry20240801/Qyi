package t;

import a.AbstractC0052a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import g0.AbstractC0143f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import n.C0267k;
import s.C0305f;
import s.C0306g;

/* loaded from: classes.dex */
public final class h extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f2862a;

    /* renamed from: b, reason: collision with root package name */
    public static final Constructor f2863b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f2864c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f2865d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        f2863b = constructor;
        f2862a = cls;
        f2864c = method2;
        f2865d = method;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean C(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z2) {
        try {
            return ((Boolean) f2864c.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Typeface D(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f2862a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f2865d.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005b A[SYNTHETIC] */
    @Override // g0.AbstractC0143f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface j(Context context, C0305f c0305f, Resources resources, int i2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        FileInputStream fileInputStream;
        try {
            objNewInstance = f2863b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (C0306g c0306g : c0305f.f2812a) {
            int i3 = c0306g.f2818f;
            File fileQ = AbstractC0052a.q(context);
            if (fileQ != null) {
                try {
                    if (AbstractC0052a.e(fileQ, resources, i3)) {
                        try {
                            fileInputStream = new FileInputStream(fileQ);
                        } catch (IOException unused2) {
                            map = null;
                        }
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                            fileInputStream.close();
                            if (map != null) {
                                return null;
                            }
                            if (!C(objNewInstance, map, c0306g.f2817e, c0306g.f2814b, c0306g.f2815c)) {
                                return null;
                            }
                        } finally {
                        }
                    }
                } finally {
                    fileQ.delete();
                }
            }
            map = null;
            if (map != null) {
            }
        }
        return D(objNewInstance);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final Typeface k(Context context, x.h[] hVarArr, int i2) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        try {
            objNewInstance = f2863b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        C0267k c0267k = new C0267k();
        for (x.h hVar : hVarArr) {
            Uri uri = hVar.f2901a;
            ByteBuffer byteBufferS = (ByteBuffer) c0267k.getOrDefault(uri, null);
            if (byteBufferS == null) {
                byteBufferS = AbstractC0052a.s(context, uri);
                c0267k.put(uri, byteBufferS);
            }
            if (byteBufferS == null) {
                return null;
            }
            if (!C(objNewInstance, byteBufferS, hVar.f2902b, hVar.f2903c, hVar.f2904d)) {
                return null;
            }
        }
        Typeface typefaceD = D(objNewInstance);
        if (typefaceD == null) {
            return null;
        }
        return Typeface.create(typefaceD, i2);
    }
}

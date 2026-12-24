package q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.AbstractBinderC0091b;
import b.C0090a;
import b.InterfaceC0092c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class w implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2776a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2777b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f2778c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public HashSet f2779d = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(Context context) {
        this.f2776a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f2777b = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(v vVar) {
        boolean z2;
        ArrayDeque arrayDeque;
        boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = vVar.f2771a;
        if (zIsLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + vVar.f2774d.size() + " queued tasks");
        }
        if (vVar.f2774d.isEmpty()) {
            return;
        }
        if (vVar.f2772b) {
            z2 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f2776a;
            boolean zBindService = context.bindService(component, this, 33);
            vVar.f2772b = zBindService;
            if (zBindService) {
                vVar.f2775e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z2 = vVar.f2772b;
        }
        if (!z2 || vVar.f2773c == null) {
            b(vVar);
            return;
        }
        while (true) {
            arrayDeque = vVar.f2774d;
            t tVar = (t) arrayDeque.peek();
            if (tVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + tVar);
                }
                tVar.a(vVar.f2773c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e2) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e2);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(vVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(v vVar) {
        Handler handler = this.f2777b;
        ComponentName componentName = vVar.f2771a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i2 = vVar.f2775e;
        int i3 = i2 + 1;
        vVar.f2775e = i3;
        if (i3 <= 6) {
            int i4 = (1 << i2) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i4 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i4);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = vVar.f2774d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(vVar.f2775e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i2 = message.what;
        InterfaceC0092c interfaceC0092c = null;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return false;
                    }
                    v vVar = (v) this.f2778c.get((ComponentName) message.obj);
                    if (vVar != null) {
                        a(vVar);
                    }
                    return true;
                }
                v vVar2 = (v) this.f2778c.get((ComponentName) message.obj);
                if (vVar2 != null) {
                    if (vVar2.f2772b) {
                        this.f2776a.unbindService(this);
                        vVar2.f2772b = false;
                    }
                    vVar2.f2773c = null;
                }
                return true;
            }
            u uVar = (u) message.obj;
            ComponentName componentName = uVar.f2769a;
            IBinder iBinder = uVar.f2770b;
            v vVar3 = (v) this.f2778c.get(componentName);
            if (vVar3 != null) {
                int i3 = AbstractBinderC0091b.f1532b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0092c.f1533a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0092c)) {
                        C0090a c0090a = new C0090a();
                        c0090a.f1531b = iBinder;
                        interfaceC0092c = c0090a;
                    } else {
                        interfaceC0092c = (InterfaceC0092c) iInterfaceQueryLocalInterface;
                    }
                }
                vVar3.f2773c = interfaceC0092c;
                vVar3.f2775e = 0;
                a(vVar3);
            }
            return true;
        }
        t tVar = (t) message.obj;
        String string = Settings.Secure.getString(this.f2776a.getContentResolver(), "enabled_notification_listeners");
        synchronized (x.f2780b) {
            if (string != null) {
                try {
                    if (!string.equals(x.f2781c)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        x.f2782d = hashSet2;
                        x.f2781c = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = x.f2782d;
        }
        if (!hashSet.equals(this.f2779d)) {
            this.f2779d = hashSet;
            List<ResolveInfo> listQueryIntentServices = this.f2776a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            Iterator it = hashSet3.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                if (!this.f2778c.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                    }
                    this.f2778c.put(componentName3, new v(componentName3));
                }
            }
            Iterator it2 = this.f2778c.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    v vVar4 = (v) entry.getValue();
                    if (vVar4.f2772b) {
                        this.f2776a.unbindService(this);
                        vVar4.f2772b = false;
                    }
                    vVar4.f2773c = null;
                    it2.remove();
                }
            }
        }
        for (v vVar5 : this.f2778c.values()) {
            vVar5.f2774d.add(tVar);
            a(vVar5);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f2777b.obtainMessage(1, new u(componentName, iBinder)).sendToTarget();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f2777b.obtainMessage(2, componentName).sendToTarget();
    }
}

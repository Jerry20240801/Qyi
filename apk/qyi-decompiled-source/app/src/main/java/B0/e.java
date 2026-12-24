package b0;

import android.app.job.JobParameters;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.qyi.app.BuildConfig;

/* loaded from: classes.dex */
public abstract class e {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.f1502e;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case BuildConfig.VERSION_CODE /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }
}

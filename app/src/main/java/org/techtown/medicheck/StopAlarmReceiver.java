package org.techtown.medicheck;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import androidx.core.app.NotificationManagerCompat;

public class StopAlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {

        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null) {
            vibrator.cancel();  // 진동 멈춤
        }

        AlarmReceiver.stopAlarm(); // 알람 멈추기

        // 알림 지우기
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        //notificationManager.cancel(1);
        notificationManager.cancelAll();
    }
}
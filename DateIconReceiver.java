package com.calender.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Calendar;

public class DateIconReceiver extends BroadcastReceiver {
  private static final String ACTION_UPDATE = "com.calender.app.UPDATE_DATE_ICON";

  @Override
  public void onReceive(Context context, Intent intent) {
    refreshAndSchedule(context);
  }

  public static void refreshAndSchedule(Context context) {
    PackageManager pm = context.getPackageManager();
    int today = Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
    for (int day = 1; day <= 31; day++) {
      ComponentName alias = new ComponentName(context, String.format(java.util.Locale.US,
          "com.calender.app.DateIcon%02d", day));
      pm.setComponentEnabledSetting(alias,
          day == today ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED
                       : PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
          PackageManager.DONT_KILL_APP);
    }

    Calendar next = Calendar.getInstance();
    next.add(Calendar.DAY_OF_YEAR, 1);
    next.set(Calendar.HOUR_OF_DAY, 0);
    next.set(Calendar.MINUTE, 2);
    next.set(Calendar.SECOND, 0);
    next.set(Calendar.MILLISECOND, 0);

    Intent update = new Intent(context, DateIconReceiver.class).setAction(ACTION_UPDATE);
    PendingIntent pending = PendingIntent.getBroadcast(context, 7301, update,
        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    AlarmManager alarms = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
    if (alarms != null) {
      if (Build.VERSION.SDK_INT >= 23) {
        alarms.setAndAllowWhileIdle(AlarmManager.RTC, next.getTimeInMillis(), pending);
      } else {
        alarms.set(AlarmManager.RTC, next.getTimeInMillis(), pending);
      }
    }
  }
}

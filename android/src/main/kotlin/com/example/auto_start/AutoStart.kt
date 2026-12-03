package com.example.auto_start

import android.os.Build
import android.provider.Settings
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.ComponentName
import java.util.*
import android.content.pm.ResolveInfo
import android.util.Log

class AutoStart {

    fun isAvailable(): Boolean {
        val list = listOf(
            "xiaomi", "poco", "redmi",
            "letv", "oppo", "vivo",
            "letv", "honor", "huawei",
            /*"samsung",*/ "oneplus", "nokia",
            "asus", "realme",
        )

        return list.any { checkManufacturer(it) }
    }

    public fun permitAutoStart(context: Context) {

        if (checkManufacturer("xiaomi")) {
            openAutoStartActivity(
                context,
                "com.miui.securitycenter",
                "com.miui.permcenter.autostart.AutoStartManagementActivity",
            )
            return
        }

        if (checkManufacturer("poco")) {
            openAutoStartActivity(
                context,
                "com.miui.securitycenter",
                "com.miui.permcenter.autostart.AutoStartManagementActivity",
            )
            return
        }

        if (checkManufacturer("redmi")) {
            openAutoStartActivity(
                context,
                "com.miui.securitycenter",
                "com.miui.permcenter.autostart.AutoStartManagementActivity",
            )
            return

        }

        if (checkManufacturer("letv")) {
            openAutoStartActivity(
                context,
                "com.letv.android.letvsafe",
                "com.letv.android.letvsafe.AutobootManageActivity",
            )
            return
        }

        if (checkManufacturer("oppo")) {
            openAutoStartActivity(
                context,
                "com.coloros.safecenter",
                "com.coloros.safecenter.permission.startup.StartupAppListActivity"
            )
            return
        }

        if (checkManufacturer("vivo")) {
            openAutoStartActivity(
                context,
                "com.vivo.permissionmanager",
                "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"
            )
            return
        }

        if (checkManufacturer("letv")) {
            openAutoStartActivity(
                context,
                "com.letv.android.letvsafe",
                "com.letv.android.letvsafe.AutobootManageActivity"
            )
            return
        }

        if (checkManufacturer("honor")) {
            openAutoStartActivity(
                context,
                "com.huawei.systemmanager",
                "com.huawei.systemmanager.optimize.process.ProtectActivity"
            )
            return
        }

        if (checkManufacturer("huawei")) {
            openAutoStartActivity(
                context,
                "com.huawei.systemmanager",
                "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"
            )
            return
        }

//        if (checkManufacturer("samsung")) {
//            openAutoStartActivity(
//                context,
//                "com.samsung.android.lool",
//                "com.samsung.android.sm.battery.ui.BatteryActivity"
//            )
//            return
//        }

        if (checkManufacturer("oneplus")) {
            openAutoStartActivity(
                context,
                "com.oneplus.security",
                "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity"
            )
            return
        }

        if (checkManufacturer("nokia")) {
            openAutoStartActivity(
                context,
                "com.evenwell.powersaving.g3",
                "com.evenwell.powersaving.g3.exception.PowerSaverExceptionActivity"
            )
            return
        }

        if (checkManufacturer("asus")) {
            openAutoStartActivity(
                context,
                "com.asus.mobilemanager",
                "com.asus.mobilemanager.autostart.AutoStartActivy",
            )
            return
        }

        if (checkManufacturer("realme")) {
            openAutoStartActivityInRealme(context)
            return
        }

    }

    private fun checkManufacturer(manufacturer: String): Boolean {

        return manufacturer.equals(Build.MANUFACTURER, ignoreCase = true)
    }

    private fun openAutoStartActivity(context: Context, packageName: String, activity: String) {
        try {
            val intent: Intent = Intent()
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            intent.setComponent(ComponentName(packageName, activity))

            val list: List<ResolveInfo> = context.getPackageManager().queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)
            if (list.size > 0) {
                context.startActivity(intent)
            }

        } catch (e: java.lang.Exception) {
            Log.e("exc", e.toString())
        }
    }

    private fun openAutoStartActivityInRealme(context: Context) {
        try {

            val intent: Intent = Intent()
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            intent.setAction(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
            val list: List<ResolveInfo> = context.getPackageManager().queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)

            if (list.size > 0) {
                context.startActivity(intent)
            }

        } catch (e: java.lang.Exception) {
            Log.e("exc", e.toString())
        }
    }
}
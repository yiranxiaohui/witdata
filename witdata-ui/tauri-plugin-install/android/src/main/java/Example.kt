package com.plugin.install

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException


class Example {
    fun pong(context: Context, value: String): String {
        val apkFile = File(value);
        Log.i("apkDir", apkFile.path);
        val contentUri =
            FileProvider.getUriForFile(context, context.packageName + ".fileprovider", apkFile);
        Log.i("Dir", context.filesDir.path);
//        val destinationFile = File(context.filesDir, "0.1.3.apk")
//        Log.i("install", destinationFile.path);
//        // 复制文件
//        try {
//            FileInputStream(apkFile).use { `in` ->
//                FileOutputStream(destinationFile).use { out ->
//                    val buffer = ByteArray(1024)
//                    var length: Int
//                    while ((`in`.read(buffer).also { length = it }) > 0) {
//                        out.write(buffer, 0, length)
//                    }
//                }
//            }
//        } catch (e: IOException) {
//            e.printStackTrace()
//        }
//        val contentUri =
//            FileProvider.getUriForFile(context, context.packageName + ".fileprovider", destinationFile);
        Log.e("contentUri", contentUri.toString());
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        Log.i("Pong", value)
        return value
    }
}

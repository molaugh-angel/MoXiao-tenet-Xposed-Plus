package com.moxiao.tenetxposedplus

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }
        layout.addView(TextView(this).apply {
            text = "MoXiao Xposed Plus"
            textSize = 24f
        })
        layout.addView(TextView(this).apply {
            text = "基础应用已初始化。Markdown 预览与模块设置将在后续版本接入。"
            textSize = 16f
            setPadding(0, 24, 0, 0)
        })
        setContentView(layout)
    }
}

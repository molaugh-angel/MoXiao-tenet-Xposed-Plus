package com.moxiao.tenetxposedplus

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        root.addView(TextView(this).apply {
            text = "MoXiao Xposed Plus"
            textSize = 24f
        })
        root.addView(TextView(this).apply {
            text = "本地 Markdown 预览（内容仅在本机处理）"
            textSize = 14f
            setPadding(0, 8, 0, 16)
        })

        val editor = EditText(this).apply {
            hint = "输入 Markdown，例如：\n# 标题\n**粗体**"
            minLines = 5
            gravity = android.view.Gravity.TOP
        }
        root.addView(editor, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            0,
            1f
        ))

        val preview = TextView(this).apply {
            textSize = 16f
            setPadding(0, 20, 0, 0)
        }
        root.addView(Button(this).apply {
            text = "预览 Markdown"
            setOnClickListener {
                preview.text = MarkdownRenderer.render(editor.text.toString())
            }
        })
        root.addView(ScrollView(this).apply {
            addView(preview)
        }, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            0,
            1f
        ))

        setContentView(root)
    }
}

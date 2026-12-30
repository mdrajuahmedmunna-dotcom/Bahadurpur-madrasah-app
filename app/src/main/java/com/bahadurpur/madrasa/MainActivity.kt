
package com.bahadurpur.madrasa

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 35, 24, 35)
        layout.setBackgroundColor(Color.rgb(245, 248, 245))

        fun addText(
            text: String,
            size: Float,
            color: Int,
            padding: Int
        ) {
            val view = TextView(this)
            view.text = text
            view.textSize = size
            view.setTextColor(color)
            view.gravity = Gravity.CENTER
            view.setPadding(12, padding, 12, padding)
            layout.addView(view)
        }

        addText(
            "بাহাদুরপুর হাফিজিয়া আলিয়া মাদ্রাসা",
            25f,
            Color.rgb(0, 100, 60),
            25
        )

        addText(
            "শিক্ষার আলোয় আলোকিত হোক জীবন",
            17f,
            Color.DKGRAY,
            10
        )

        addText(
            "━━━━━━━━━━━━━━━━",
            18f,
            Color.rgb(0, 120, 70),
            10
        )

        addText("📢 নোটিশ বোর্ড", 22f, Color.BLACK, 25)

        addText(
            "মাদ্রাসার সকল নোটিশ এখানে প্রকাশ করা হবে।",
            16f,
            Color.DKGRAY,
            15
        )

        addText("🏫 মাদ্রাসা পরিচিতি", 20f, Color.rgb(0, 100, 60), 20)
        addText("👨‍🏫 শিক্ষক ও কর্মচারী", 20f, Color.BLACK, 15)
        addText("🎓 শিক্ষার্থীদের তথ্য", 20f, Color.BLACK, 15)
        addText("📚 ক্লাস রুটিন", 20f, Color.BLACK, 15)
        addText("📝 পরীক্ষার ফলাফল", 20f, Color.BLACK, 15)
        addText("☎ যোগাযোগ", 20f, Color.BLACK, 15)

        scroll.addView(layout)
        setContentView(scroll)
    }
}


package com.bahadurpur.madrasa

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 40, 24, 40)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "বাহাদুরপুর হাফিজিয়া আলিয়া মাদ্রাসা"
        title.textSize = 25f
        title.setTextColor(Color.rgb(0, 100, 60))
        title.gravity = Gravity.CENTER
        title.setPadding(10, 30, 10, 30)

        val subtitle = TextView(this)
        subtitle.text = "শিক্ষার আলোয় আলোকিত হোক জীবন"
        subtitle.textSize = 17f
        subtitle.setTextColor(Color.DKGRAY)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(10, 15, 10, 30)

        layout.addView(title)
        layout.addView(subtitle)

        val notice = TextView(this)
        notice.text = "মাদ্রাসার নোটিশ বোর্ড"
        notice.textSize = 20f
        notice.setTextColor(Color.BLACK)
        notice.gravity = Gravity.CENTER
        notice.setPadding(10, 30, 10, 30)

        layout.addView(notice)

        setContentView(layout)
    }
}

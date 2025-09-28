package com.example.e_court.pages

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LandingScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("সমস্যার বিবরণ")
        Text("বাংলাদেশে আদালতগুলো খুবই ব্যস্ত...")

        Spacer(Modifier.height(16.dp))

        Text("সমাধান")
        Text("ই-কোর্ট হলো একটি ওয়েবভিত্তিক প্ল্যাটফর্ম...")

        Spacer(Modifier.height(16.dp))

        Text("ফিচারসমূহ")
        Text("• অনলাইন মামলা দায়ের\n• ভিডিও শুনানি\n• ডিজিটাল রায়\n• ভূমিকা ভিত্তিক অ্যাক্সেস\n• ভবিষ্যতের AI ফিচার")

        Spacer(Modifier.height(16.dp))

        Text("প্রভাব / সুবিধা")
        Text("• দ্রুত বিচার\n• আদালতের ভিড় কমানো\n• সময় ও অর্থ সাশ্রয়\n• ডিজিটাল বাংলাদেশ ভিশন")
    }
}

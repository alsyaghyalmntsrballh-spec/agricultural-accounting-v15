package com.qahim.agricultural.v15

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qahim.agricultural.v15.ui.V15Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { V15Theme { NativeFoundationScreen() } }
    }
}

@Composable
private fun NativeFoundationScreen() {
    val green = Color(0xFF0D5B46)
    val gold = Color(0xFFB38A3E)
    Surface(color = Color(0xFFF7F5ED), modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("النظام الزراعي المتكامل الذكي", color = green, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("الإصدار 15 · نواة أندرويد الأصلية", color = gold, fontSize = 14.sp)
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("بدأ تأسيس التطبيق الأصلي", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = green)
                        Text("هذه نواة البناء الأصلية وليست نسخة نهائية ولا تحتوي بعد على جميع وظائف الإصدار 14.")
                        Text("لن يتم استيراد بيانات الإصدار السابق أو تعديلها قبل إنشاء أداة ترحيل وفحص ومطابقة.", color = Color(0xFF725B31))
                    }
                }
            }
            item { NativeModuleCard("قاعدة البيانات المحلية", "Room / SQLite · تعمل دون إنترنت") }
            item { NativeModuleCard("السنوات المالية", "فصل السنوات وإقفالها وترحيل الأرصدة") }
            item { NativeModuleCard("المحرك المحاسبي", "قيود مزدوجة ومعاملات ذرية") }
            item { NativeModuleCard("ترحيل الإصدار 14", "قيد التحليل · لا حذف ولا استبدال للبيانات") }
            item {
                Text("مرحلة تأسيس هندسي — لا تستخدم هذه النسخة لإدخال بيانات محاسبية إنتاجية.", color = Color(0xFF8A3B2F), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun NativeModuleCard(title: String, detail: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF174D3C))
                Text(detail, fontSize = 13.sp, color = Color(0xFF666666))
            }
        }
    }
}

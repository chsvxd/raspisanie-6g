package ru.school.raspisanie6g
import android.app.*
import android.appwidget.*
import android.content.*
import android.widget.RemoteViews
import java.util.Calendar
class ScheduleWidget: AppWidgetProvider() {
 data class L(val n:Int,val s:String,val e:String,val title:String,val room:String)
 private val ls=listOf(L(6,"12:40","13:20","Английский язык","404"),L(7,"13:30","14:10","Русский язык","407"),L(8,"14:25","15:05","Русский язык","407"),L(9,"15:20","16:00","Регионоведение","302"),L(10,"16:10","16:50","ИЗО","101"),L(11,"16:55","17:35","География","406"))
 private fun m(t:String)=t.split(":").let{it[0].toInt()*60+it[1].toInt()}
 override fun onUpdate(c:Context,am:AppWidgetManager,ids:IntArray){ids.forEach{update(c,am,it)}; alarm(c)}
 override fun onReceive(c:Context,i:Intent){super.onReceive(c,i);if(i.action=="ru.school.raspisanie6g.UPDATE"){val am=AppWidgetManager.getInstance(c);am.getAppWidgetIds(ComponentName(c,ScheduleWidget::class.java)).forEach{update(c,am,it)}}}
 private fun update(c:Context,am:AppWidgetManager,id:Int){
  val v=RemoteViews(c.packageName,R.layout.widget);val cal=Calendar.getInstance();val now=cal.get(Calendar.HOUR_OF_DAY)*60+cal.get(Calendar.MINUTE)
  val wed=cal.get(Calendar.DAY_OF_WEEK)==Calendar.WEDNESDAY;val cur=if(wed)ls.firstOrNull{now>=m(it.s)&&now<m(it.e)}else null;val nxt=if(wed)ls.firstOrNull{m(it.s)>now}else null
  when{!wed->{v.setTextViewText(R.id.status,"6Г · СРЕДА");v.setTextViewText(R.id.subject,"Расписание среды");v.setTextViewText(R.id.room,"Уроки из школьного фото");v.setTextViewText(R.id.count,"Открой приложение")}
  cur!=null->{v.setTextViewText(R.id.status,"СЕЙЧАС УРОК · ${cur.n}");v.setTextViewText(R.id.subject,cur.title);v.setTextViewText(R.id.room,"Кабинет ${cur.room}");v.setTextViewText(R.id.count,"До ${cur.e}: ${m(cur.e)-now} мин")}
  nxt!=null->{v.setTextViewText(R.id.status,"ПЕРЕМЕНА");v.setTextViewText(R.id.subject,"${nxt.n} урок · ${nxt.title}");v.setTextViewText(R.id.room,"Кабинет ${nxt.room}");v.setTextViewText(R.id.count,"Начало ${nxt.s} · через ${m(nxt.s)-now} мин")}
  else->{v.setTextViewText(R.id.status,"УРОКИ ЗАКОНЧИЛИСЬ");v.setTextViewText(R.id.subject,"Можно отдыхать!");v.setTextViewText(R.id.room,"Последний урок — 406");v.setTextViewText(R.id.count,"До завтра")}}
  v.setOnClickPendingIntent(R.id.root,PendingIntent.getActivity(c,0,Intent(c,MainActivity::class.java),PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT));am.updateAppWidget(id,v)
 }
 private fun alarm(c:Context){val a=c.getSystemService(Context.ALARM_SERVICE) as AlarmManager;val p=PendingIntent.getBroadcast(c,9,Intent(c,ScheduleWidget::class.java).setAction("ru.school.raspisanie6g.UPDATE"),PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT);a.setInexactRepeating(AlarmManager.RTC,System.currentTimeMillis()+60000,60000,p)}
}
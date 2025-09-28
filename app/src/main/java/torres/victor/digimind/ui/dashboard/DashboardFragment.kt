package torres.victor.digimind.ui.dashboard

import android.app.TimePickerDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import torres.victor.digimind.databinding.FragmentDashboardBinding
import torres.victor.digimind.R
import torres.victor.digimind.Task
import torres.victor.digimind.ui.home.HomeFragment
import java.text.SimpleDateFormat
import java.util.Calendar

class DashboardFragment : Fragment() {

    private lateinit var dashboardViewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)
        val root = inflater.inflate(R.layout.fragment_dashboard, container, false)
        dashboardViewModel.text.observe(viewLifecycleOwner, {
        })

        val btn_time: Button = root.findViewById<Button>(R.id.buttonTime)


        btn_time.setOnClickListener{
            val cal = Calendar.getInstance()
            val timeSetListener = TimePickerDialog.OnTimeSetListener{ timePicker, hour, minute ->
                cal.set(Calendar.HOUR_OF_DAY, hour)
                cal.set(Calendar.MINUTE, minute)

                btn_time.text = SimpleDateFormat("HH:mm").format(cal.time)
            }
            TimePickerDialog(root.context, timeSetListener, cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE), true).show()
        }

        val btn_done = root.findViewById(R.id.btnGone) as Button
        val et_titulo: EditText = root.findViewById<EditText>(R.id.etThingsToDo);
        val checkMonday: CheckBox = root.findViewById<CheckBox>(R.id.checkMdy)
        val checkTuesday = root.findViewById<CheckBox>(R.id.checkTdy)
        val checkWednesday = root.findViewById<CheckBox>(R.id.checkWdy)
        val checkThursday = root.findViewById<CheckBox>(R.id.checkTrd)
        val checkFriday = root.findViewById<CheckBox>(R.id.checkFdy)
        val checkSaturday = root.findViewById<CheckBox>(R.id.checkStd)
        val checkSunday = root.findViewById<CheckBox>(R.id.checkSdy)


        btn_done.setOnClickListener {
            var title = et_titulo.text.toString()
            var time = btn_time.text.toString()

            var days = ArrayList<String>()

            if (checkMonday.isChecked)
                days.add("Monday")
            if (checkTuesday.isChecked)
                days.add("Tuesday")
            if (checkWednesday.isChecked)
                days.add("Wednesday")
            if (checkThursday.isChecked)
                days.add("Thursday")
            if (checkFriday.isChecked)
                days.add("Friday")
            if (checkSaturday.isChecked)
                days.add("Saturday")
            if (checkSunday.isChecked)
                days.add("Sunday")

            var task = Task(title, days, time)

            HomeFragment.tasks.add(task)
            Log.d("DashboardFragment", "Task added. HomeFragment.tasks size: ${HomeFragment.tasks.size}")

            Toast.makeText(root.context, "new task added", Toast.LENGTH_SHORT).show()
        }


        return root


        return root
    }
}

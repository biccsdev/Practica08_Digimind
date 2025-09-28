package torres.victor.digimind.ui.home

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import torres.victor.digimind.R
import torres.victor.digimind.Task

class HomeFragment : Fragment() {
    // Companion object holds the single source of truth for tasks
    companion object {
        var tasks = ArrayList<Task>() // This list is shared
        fun hasFilledDefaults(): Boolean = tasks.any { it.title.startsWith("Practice") } // Helper
    }

    private var adaptador: AdaptadorTareas? = null
    private lateinit var homeViewModel: HomeViewModel // Assuming you use this for other LiveData

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d("HomeFragment", "onCreateView CALLED")
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        val root = inflater.inflate(R.layout.fragment_home, container, false)

        Log.d("HomeFragment", "onCreateView - Initial tasks size from companion: ${tasks.size}")

        // Only fill default tasks if they haven't been added yet (e.g., first app launch)
        // Or if the list is completely empty for some other reason and you want defaults.
        if (tasks.isEmpty()) { // A more robust check might be needed if tasks can be emptied by user
            Log.d("HomeFragment", "onCreateView - tasks is empty, calling fillTasks()")
            fillTasks() // This adds to HomeFragment.tasks (companion object)
            Log.d("HomeFragment", "onCreateView - After fillTasks(), tasks size: ${tasks.size}")
        }

        // Initialize or update adapter
        if (adaptador == null) {
            Log.d("HomeFragment", "onCreateView - Creating new AdaptadorTareas")
            adaptador = AdaptadorTareas(requireContext(), tasks) // Pass the companion object's list
        } else {
            Log.d("HomeFragment", "onCreateView - Adapter already exists, updating its list reference (not strictly necessary if always using companion tasks directly)")
            // If AdaptadorTareas directly uses HomeFragment.tasks, this line might not be needed,
            // but it's safer if the adapter internally copies the list.
            // adaptador?.updateTasks(tasks) // You'd need an updateTasks method in adapter
        }

        val gridView: GridView = root.findViewById(R.id.gridview)
        gridView.adapter = adaptador
        Log.d("HomeFragment", "onCreateView - Adapter set. Adapter count: ${adaptador?.count}")

        return root
    }

    override fun onResume() {
        super.onResume()
        Log.d("HomeFragment", "onResume CALLED")
        Log.d("HomeFragment", "onResume - Tasks size from companion: ${tasks.size}")
        Log.d("HomeFragment", "onResume - Adapter current count: ${adaptador?.count}")

        // Crucial: Notify the adapter that the data (potentially) changed
        adaptador?.notifyDataSetChanged()
        Log.d("HomeFragment", "onResume - Adapter notified. Adapter new count: ${adaptador?.count}")
    }

    // This method populates the static 'tasks' list
    private fun fillTasks() {
        Log.d("HomeFragment", "fillTasks CALLED")
        // Clear existing default tasks if you want to avoid duplicates on multiple calls (if logic allows that)
        // tasks.removeIf { it.title.startsWith("Practice") } // Example
        tasks.add(Task("Practice 1", arrayListOf("Tuesday"), "17:30"))
        tasks.add(Task("Practice 2", arrayListOf("Monday", "Sunday"), "17:00"))
        tasks.add(Task("Practice 3", arrayListOf("Wednesday"), "14:00"))
        tasks.add(Task("Practice 4", arrayListOf("Saturday"), "11:00"))
        tasks.add(Task("Practice 5", arrayListOf("Friday"), "13:00"))
        tasks.add(Task("Practice 6", arrayListOf("Thursday"), "10:40"))
        tasks.add(Task("Practice 7", arrayListOf("Monday"), "12:00"))
    }

    private class AdaptadorTareas : BaseAdapter { // Removed () for clarity if only one constructor
        var adapterTasksList = ArrayList<Task>() // Use a distinct name
        var contexto: Context? = null

        constructor(context: Context, tasksFromFragment: ArrayList<Task>) : super() {
            this.contexto = context
            this.adapterTasksList = tasksFromFragment // This is key: it gets a reference to HomeFragment.tasks
            Log.d("AdaptadorTareas", "Constructor - Received tasks size: ${tasksFromFragment.size}, Adapter list size: ${this.adapterTasksList.size}")
        }

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val task = adapterTasksList[position]
            val inflator = LayoutInflater.from(contexto)
            val vista = inflator.inflate(R.layout.task_view, parent, false) // Pass parent, set attachToRoot to false

            val tvTitle: TextView = vista.findViewById(R.id.tv_title)
            val tvTime: TextView = vista.findViewById(R.id.tv_time)
            val tvDays: TextView = vista.findViewById(R.id.tv_days)

            tvTitle.text = task.title
            tvTime.text = task.time
            tvDays.text = task.days.joinToString(", ") // Better display for days

            return vista
        }

        override fun getItem(position: Int): Any {
            return adapterTasksList[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getCount(): Int {
            // Log.d("AdaptadorTareas", "getCount() - Returning size: ${adapterTasksList.size}") // Can be very verbose
            return adapterTasksList.size
        }
    }
}

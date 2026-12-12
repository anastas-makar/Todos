package pro.progr.todos

import android.content.Context
import pro.progr.todos.db.TodosDataBase
import pro.progr.todos.work.SyncWorkerSetup

/** Clears the local account data owned by Todos. */
object TodosLocalAccountData {
    fun clear(context: Context) {
        val appContext = context.applicationContext
        SyncWorkerSetup.cancelBackgroundSync(appContext)
        TodosDataBase.getDatabase(appContext).clearAllTables()

        clearPreferences(appContext, "palette_prefs")
        clearPreferences(appContext, "todos_sync_compatibility")
    }

    private fun clearPreferences(context: Context, name: String) {
        check(
            context.getSharedPreferences(name, Context.MODE_PRIVATE)
                .edit()
                .clear()
                .commit()
        ) { "Could not clear Todos preferences: $name" }
    }
}

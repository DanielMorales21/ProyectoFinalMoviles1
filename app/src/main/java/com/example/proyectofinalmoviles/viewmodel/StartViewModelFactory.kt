
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.storage.TokenManager
import com.example.proyectofinalmoviles.viewmodel.StartViewModel

class StartViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StartViewModel::class.java)) {
            val tokenManager = TokenManager(context)

            @Suppress("UNCHECKED_CAST")
            return StartViewModel(tokenManager) as T 
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
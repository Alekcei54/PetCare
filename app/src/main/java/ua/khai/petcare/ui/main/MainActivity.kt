package ua.khai.petcare.ui.main

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import ua.khai.petcare.databinding.ActivityMainBinding

/**
 * Головний екран з нижньою панеллю навігації. Перемикання фрагментів
 * виконує Navigation Component: NavHostFragment + nav_graph.xml.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // NavController знає граф фрагментів; BottomNavigationView перемикає їх за id пунктів меню
        val navHost = supportFragmentManager.findFragmentById(binding.navHost.id) as NavHostFragment
        binding.bottomNav.setupWithNavController(navHost.navController)
    }
}

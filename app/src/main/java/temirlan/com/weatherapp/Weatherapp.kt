package temirlan.com.weatherapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import temirlan.com.weatherapp.data.DI.mapperModule
import temirlan.com.weatherapp.data.DI.networkModule
import temirlan.com.weatherapp.data.DI.repositoryModule
import temirlan.com.weatherapp.data.DI.useCaseModule
import temirlan.com.weatherapp.data.DI.viewModelModule

class WeatherApp: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WeatherApp)
            modules(
                networkModule,
                mapperModule,
                repositoryModule,
                useCaseModule,
                viewModelModule
            )
        }
    }
}
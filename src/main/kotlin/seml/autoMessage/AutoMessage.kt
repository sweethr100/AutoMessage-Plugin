package seml.autoMessage

import org.bukkit.plugin.java.JavaPlugin

class AutoMessage : JavaPlugin() {

    override fun onEnable() {
        saveDefaultConfig()

        val periodTicks = config.getLong("periodTicks", 50) // 기본값 5분
        val message = config.getString("message", "기본 메시지입니다.") ?: "기본 메시지입니다."

        server.scheduler.runTaskTimer(this, Runnable {
            // 메인 스레드에서 안전하게 Bukkit API 사용
            server.broadcastMessage(message)
        }, 0, periodTicks)


    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}

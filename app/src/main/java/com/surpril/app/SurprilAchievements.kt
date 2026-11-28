package com.surpril.app

data class SurprilAchievement(
    val id: String,
    val title: String,
    val description: String,
    val requiredTouches: Int
)

object SurprilAchievements {

    val all = listOf(
        SurprilAchievement(
            id = "first_touch",
            title = "Первое прикосновение",
            description = "Ты сделала первый шаг.",
            requiredTouches = 1
        ),
        SurprilAchievement(
            id = "curious",
            title = "Любопытство",
            description = "Ты исследуешь этот мир.",
            requiredTouches = 5
        ),
        SurprilAchievement(
            id = "explorer",
            title = "Исследователь",
            description = "Ты уже не новичок.",
            requiredTouches = 15
        ),
        SurprilAchievement(
            id = "dedicated",
            title = "Постоянство",
            description = "Ты продолжаешь свою историю.",
            requiredTouches = 30
        ),
        SurprilAchievement(
            id = "master",
            title = "Мастер тайн",
            description = "Ты раскрыла немало секретов.",
            requiredTouches = 50
        )
    )

    fun unlocked(touches: Int): List<SurprilAchievement> {
        return all.filter { touches >= it.requiredTouches }
    }
}

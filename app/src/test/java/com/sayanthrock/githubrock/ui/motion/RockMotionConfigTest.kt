package com.sayanthrock.githubrock.ui.motion

import com.sayanthrock.githubrock.data.settings.AnimationStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RockMotionConfigTest {
    @Test
    fun reducedMotionCollapsesDurationsAndStagger() {
        val config = RockMotionConfig(reduceMotion = true, style = AnimationStyle.Cinematic)

        assertFalse(config.enabled)
        assertEquals(0, config.duration(RockMotion.ScreenOpen))
        assertEquals(0, config.stagger(4))
    }

    @Test
    fun staggerGrowsThenCapsForLongLists() {
        val config = RockMotionConfig()

        assertEquals(0, config.stagger(0))
        assertTrue(config.stagger(30) <= config.stagger(6))
        assertEquals(config.stagger(6), config.stagger(99))
    }

    @Test
    fun cinematicDurationStaysSubtle() {
        val config = RockMotionConfig(style = AnimationStyle.Cinematic)

        assertTrue(config.duration(RockMotion.Standard) <= 220)
    }

    @Test
    fun lowPerformanceSkipsRevealsAndPressButKeepsNavigationFast() {
        val config = RockMotionConfig(lowPerformance = true)

        assertTrue(config.enabled)
        assertFalse(config.animateReveals)
        assertFalse(config.animatePress)
        assertEquals(0, config.stagger(4))
        assertTrue(config.duration(RockMotion.Smooth) <= 110)
    }
}

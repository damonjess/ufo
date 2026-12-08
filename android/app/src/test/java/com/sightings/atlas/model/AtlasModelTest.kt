package com.sightings.atlas.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs

class AtlasModelTest {

    private fun sighting(
        city: String = "Pinehurst",
        region: String = "North Carolina",
        country: String = "United States",
        date: String = "1995-08-11",
        year: Int = 1995,
    ) = Sighting(
        id = 1,
        date = date,
        year = year,
        time = "21:30",
        city = city,
        region = region,
        cc = "us",
        country = country,
        shape = "triangle",
        duration = "3 minutes",
        summary = "Three lights crossed the sky.",
        lat = 35.2,
        lon = -79.5,
    )

    @Test
    fun `era boundaries start each band`() {
        assertEquals(Era.OLD, eraOf(1969))
        assertEquals(Era.MID, eraOf(1970))
        assertEquals(Era.MID, eraOf(1999))
        assertEquals(Era.MODERN, eraOf(2000))
        assertEquals(Era.MODERN, eraOf(2014))
        assertEquals(Era.RECENT, eraOf(2015))
    }

    @Test
    fun `formatDate uses the long month name`() {
        assertEquals("11 August 1995", formatDate("1995-08-11"))
        assertEquals("not a date", formatDate("not a date"))
    }

    @Test
    fun `distanceKm matches a known great-circle distance`() {
        val londonToParis = distanceKm(51.5074, -0.1278, 48.8566, 2.3522)
        assertTrue("expected ~343 km, got $londonToParis", abs(londonToParis - 343.5) < 5.0)
        assertEquals(0.0, distanceKm(10.0, 20.0, 10.0, 20.0), 0.001)
    }

    @Test
    fun `fullPlace drops duplicated segments`() {
        assertEquals("Pinehurst, North Carolina, United States", sighting().fullPlace())
        assertEquals(
            "Singapore",
            sighting(city = "Singapore", region = "Singapore", country = "Singapore").fullPlace(),
        )
    }

    @Test
    fun `coordLabel reports hemispheres`() {
        assertEquals("51.50° N, 0.13° W", coordLabel(51.5, -0.13))
        assertEquals("33.87° S, 151.21° E", coordLabel(-33.87, 151.21))
    }

    @Test
    fun `searchHaystack is lowercase and precomputed`() {
        val haystack = sighting().searchHaystack
        assertTrue(haystack.contains("pinehurst"))
        assertTrue(haystack.contains("north carolina"))
        assertTrue(!haystack.contains("Pinehurst"))
    }

    @Test
    fun `video watch urls follow the platform`() {
        val youtube = VideoInfo(id = "abc123", title = "Clip", channel = "ch", note = "")
        val tiktok = VideoInfo(
            id = "123",
            title = "Clip",
            channel = "ch",
            note = "",
            platform = "tiktok",
        )
        assertEquals("https://www.youtube.com/watch?v=abc123", youtube.watchUrl)
        assertEquals("https://www.tiktok.com/video/123", tiktok.watchUrl)
    }
}

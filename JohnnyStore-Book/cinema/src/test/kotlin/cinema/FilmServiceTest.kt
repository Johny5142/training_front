package cinema

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class FilmServiceTest {
    private val service = FilmService(FilmRepository())

    @Test
    fun onlyBlueHall() {
        val ids = service.schedule("blue").map { it.id }
        assertEquals(listOf("f1", "f3"), ids)
    }

    @Test
    fun missingFilm() {
        assertNull(service.byId("f9"))
    }
}

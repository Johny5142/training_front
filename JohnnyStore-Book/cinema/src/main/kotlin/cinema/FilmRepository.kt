package cinema

import org.springframework.stereotype.Repository

data class Film(
    val id: String,
    val title: String,
    val hall: String,
    val minutes: Int
)

@Repository
class FilmRepository {
    private val films = listOf(
        Film("f1", "Маяк", "blue", 95),
        Film("f2", "Река", "red", 82),
        Film("f3", "Снег", "blue", 82)
    )

    fun all(): List<Film> = films

    fun byId(id: String): Film? =
        films.find { it.id == id }
}

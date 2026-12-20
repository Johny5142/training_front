package cinema

import org.springframework.stereotype.Service

@Service
class FilmService(
    private val repository: FilmRepository
) {
    fun schedule(hall: String?): List<Film> {
        val films = repository.all()
        if (hall == null) return films
        return films.filter { it.hall == hall }
    }

    fun byId(id: String): Film? =
        repository.byId(id)
}

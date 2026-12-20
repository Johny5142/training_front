package cinema

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/films")
class FilmController(
    private val service: FilmService
) {
    @GetMapping
    fun list(
        @RequestParam(name = "hall", required = false)
        hall: String?
    ): List<Film> = service.schedule(hall)

    @GetMapping("/{id}")
    fun one(
        @PathVariable("id") id: String
    ): ResponseEntity<Film> {
        val film = service.byId(id)
        return if (film == null) {
            ResponseEntity.notFound().build()
        } else {
            ResponseEntity.ok(film)
        }
    }
}

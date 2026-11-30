import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

private const val YEAR = 2026

private fun dayName(day: Int) = "day${day.toString().padStart(2, '0')}"

private fun fetchInputData(day: Int): String {
    val cookie = System.getProperty("cookie")
    val client = HttpClient.newBuilder().build()
    val request = HttpRequest.newBuilder()
        .setHeader("cookie", "session=$cookie")
        .uri(URI.create("https://adventofcode.com/$YEAR/day/$day/input"))
        .build()
    val response = client.send(request, HttpResponse.BodyHandlers.ofString())
    check(response.statusCode() == 200) { "Fetching input failed (${response.statusCode()}): ${response.body()}" }
    return response.body()
}

private fun inputFile(day: Int): File {
    val parent = dayName(day)
    val f = File("src/$parent", "${parent}_input.txt")

    if (!f.exists()) {
        f.writeText(fetchInputData(day))
    }

    return f
}

fun getOrFetchInputDataAsString(day: Int = 1): String = inputFile(day).readText().trimEnd()

fun getOrFetchInputData(day: Int = 1): List<String> = inputFile(day).readLines()

fun getTestInput(day: Int, file: String): List<String> =
    File("src/${dayName(day)}", "$file.txt").readLines()

fun getTestInputAsString(day: Int, file: String): String =
    File("src/${dayName(day)}", "$file.txt").readText().trimEnd()

package seminar5

data class Attempt(val playerId: Int, val score: Int)

/**
 * 3. История попыток.
 *
 * Каждая запись Attempt содержит ID игрока (playerId) и его балл (score).
 * Собери карту: ключ — ID игрока, значение — список его баллов в порядке
 * попыток. Одинаковые баллы не пропускай. Порядок ключей не важен.
 * Если попыток нет, верни пустую карту. Исходный список не меняй.
 *
 * Пример: [(17, 7), (29, 8), (17, 7), (17, 3)]
 * превращается в {17=[7, 7, 3], 29=[8]}.
 */
fun groupAttempts(attempts: List<Attempt>): Map<Int, List<Int>> {
    val map = mutableMapOf<Int, MutableList<Int>>();
    for (i in attempts){
        val bal = map[i.playerId]
        if (bal == null){
            map[i.playerId] = mutableListOf(i.score)
        }
        else {
            val a = map.getOrDefault(i.playerId, mutableListOf())
            a.add(i.score)
            map[i.playerId] = a
        }
    }
    return map
}

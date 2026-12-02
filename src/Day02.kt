fun main() {
    fun part1(input: List<String>): Long {
        val s = input[0]
        var poz = 0
        var dist: Long = 0

        for(i in 0..s.length - 1) {
            val c = s[i]
            var urm = 0

            if(c == 'r') urm = 0
            else if(c == 'o') urm = 1
            else if(c == 'y') urm = 2
            else if(c == 'g') urm = 3
            else if(c == 'b') urm = 4
            else if(c == 'v') urm = 5

            if(urm > poz) {
                dist = dist + (urm - poz)
            } else {
                dist = dist + (6 - poz + urm)
            }

            poz = urm
        }

        return dist
    }

    fun part2(input: List<String>): Long {
        val s = input[0]
        val f = IntArray(6)

        for(i in 0..s.length - 1) {
            val c = s[i]
            if(c == 'r') f[0]++
            else if(c == 'o') f[1]++
            else if(c == 'y') f[2]++
            else if(c == 'g') f[3]++
            else if(c == 'b') f[4]++
            else if(c == 'v') f[5]++
        }

        var poz = 0
        var dist: Long = 0

        for(pas in 0..s.length - 1) {
            for(d in 6 downTo 1) {
                val urm = (poz + d) % 6
                if(f[urm] > 0) {
                    dist = dist + d
                    f[urm]--
                    poz = urm
                    break
                }
            }
        }

        return dist
    }

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

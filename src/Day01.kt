fun main() {
    fun part1(input: List<String>): Long {
        val f = IntArray(1000)
        for(linie in input) {
            val x = linie.toInt()
            f[x]++
        }

        var p: Long = 1
        var k = 0
        while(k < 3) {
            var maxi = 0
            var poz = 0
            for(i in 0..999) {
                if(f[i] > maxi) {
                    maxi = f[i]
                    poz = i
                }
            }
            p = p * poz
            f[poz] = 0
            k++
        }

        return p
    }

    fun part2(input: List<String>): Long {
        val f = IntArray(1000)
        for(linie in input) {
            val x = linie.toInt()
            f[x]++
        }

        var p: Long = 1
        var k = 0
        while(k < 3) {
            var mini = 1000000
            var poz = 0
            for(i in 0..999) {
                if(f[i] != 0 && f[i] < mini) {
                    mini = f[i]
                    poz = i
                }
            }
            p = p * poz
            f[poz] = 0
            k++
        }

        return p
    }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}

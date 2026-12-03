fun main() {
    fun part1(input: List<String>): Long {
        val n = input.size
        val m = input[0].length
        var cate: Long = 0

        for(i in 0..n - 1) {
            for(j in 0..m - 1) {
                if(input[i][j] == '#') {
                    var lat = 1
                    while(i + lat < n && j + lat < m) {
                        if(input[i][j + lat] == '#' && input[i + lat][j] == '#' && input[i + lat][j + lat] == '#') {
                            cate++
                        }
                        lat++
                    }
                }
            }
        }

        return cate
    }

    fun part2(input: List<String>): Long {
        val n = input.size
        val m = input[0].length
        var cate: Long = 0

        for(i in 0..n - 1) {
            for(j in 0..m - 1) {
                if(input[i][j] == '#') {
                    for(di in 0..n - 1) {
                        for(dj in 1..m - 1) {
                            val i2 = i + di
                            val j2 = j + dj

                            val i3 = i + di + dj
                            val j3 = j + dj - di

                            val i4 = i + dj
                            val j4 = j - di

                            if(i3 < n && j2 < m && j4 >= 0) {
                                if(input[i2][j2] == '#' && input[i3][j3] == '#' && input[i4][j4] == '#') {
                                    cate++
                                }
                            }
                        }
                    }
                }
            }
        }

        return cate
    }

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}

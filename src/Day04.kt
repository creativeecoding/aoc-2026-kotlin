fun main() {
    fun part1(input: List<String>): Long {
        var total: Long = 0

        for(s in input) {
            if(s.isEmpty()) continue

            for(k in 1..s.length) {
                var ok = true

                for(rest in 0..k - 1) {
                    var litera = '?'
                    var i = rest
                    while(i < s.length) {
                        val c = s[i]
                        if(c != '?') {
                            if(litera == '?') {
                                litera = c
                            } else if(c != litera) {
                                ok = false
                                break
                            }
                        }
                        i = i + k
                    }
                    if(!ok) break
                }

                if(ok) {
                    total = total + k
                    break
                }
            }
        }

        return total
    }

    fun part2(input: List<String>): Long {
        val sb = StringBuilder()
        for(linie in input) {
            sb.append(linie.trim())
        }
        val s = sb.toString()

        for(k in 1..s.length) {
            var ok = true

            for(rest in 0..k - 1) {
                var litera = '?'
                var i = rest
                while(i < s.length) {
                    val c = s[i]
                    if(c != '?') {
                        if(litera == '?') {
                            litera = c
                        } else if(c != litera) {
                            ok = false
                            break
                        }
                    }
                    i = i + k
                }
                if(!ok) break
            }

            if(ok) {
                return k.toLong()
            }
        }

        return s.length.toLong()
    }

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}

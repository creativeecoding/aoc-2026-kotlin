fun main() {
    fun part1(input: List<String>): Long {
        val butoane = ArrayList<String>()
        for(linie in input) {
            for(s in linie.split(" ")) {
                if(s.length > 0) {
                    butoane.add(s.replace("[", "").replace("]", ""))
                }
            }
        }

        val gasite = ArrayList<Long>()
        gasite.add(0)

        for(pas in 1..3) {
            val nr = gasite.size
            for(i in 0..nr - 1) {
                val x = gasite[i]
                for(j in 0..butoane.size - 1) {
                    val b = butoane[j]
                    var urm = x

                    if(b == "oct") {
                        var rez: Long = 0
                        var p: Long = 1
                        var aux = x
                        while(aux > 0) {
                            rez = rez + (aux % 8) * p
                            p = p * 10
                            aux = aux / 8
                        }
                        urm = rez
                    } else if(b == "bksp") {
                        urm = x / 10
                    } else if(b[0] == '*') {
                        urm = x * b.substring(1).toLong()
                    } else if(b[0] == '/') {
                        urm = x / b.substring(1).toLong()
                    } else if(b.contains("->")) {
                        val bucati = b.split("->")
                        urm = x.toString().replace(bucati[0], bucati[1]).toLong()
                    } else {
                        urm = (x.toString() + b).toLong()
                    }

                    if(!gasite.contains(urm)) {
                        gasite.add(urm)
                    }
                }
            }
        }

        var suma: Long = 0
        for(i in 0..gasite.size - 1) {
            suma = suma + gasite[i]
        }

        return suma
    }

    fun part2(input: List<String>): Long {
        val butoane = ArrayList<String>()
        for(linie in input) {
            for(s in linie.split(" ")) {
                if(s.length > 0) {
                    butoane.add(s.replace("[", "").replace("]", ""))
                }
            }
        }

        val viz = BooleanArray(10000)
        viz[0] = true

        var ok = true
        while(ok) {
            ok = false
            for(x in 0..9999) {
                if(viz[x]) {
                    for(j in 0..butoane.size - 1) {
                        val b = butoane[j]
                        var urm = x.toLong()

                        if(b == "oct") {
                            var rez: Long = 0
                            var p: Long = 1
                            var aux = x
                            while(aux > 0) {
                                rez = rez + (aux % 8) * p
                                p = p * 10
                                aux = aux / 8
                            }
                            urm = rez
                        } else if(b == "bksp") {
                            urm = (x / 10).toLong()
                        } else if(b[0] == '*') {
                            urm = x * b.substring(1).toLong()
                        } else if(b[0] == '/') {
                            urm = x / b.substring(1).toLong()
                        } else if(b.contains("->")) {
                            val bucati = b.split("->")
                            urm = x.toString().replace(bucati[0], bucati[1]).toLong()
                        } else {
                            urm = (x.toString() + b).toLong()
                        }

                        if(urm <= 9999 && !viz[urm.toInt()]) {
                            viz[urm.toInt()] = true
                            ok = true
                        }
                    }
                }
            }
        }

        var suma: Long = 0
        for(x in 0..9999) {
            if(viz[x]) {
                suma = suma + x
            }
        }

        return suma
    }

    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}

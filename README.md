# Advent of Code 2026 - Kotlin

My solutions for [Advent of Code 2026](https://adventofcode.com/2026) in Kotlin.

| Day | Problem | Solution |
| --- | --- | --- |
| 01 | [Dusty Shed](https://adventofcode.com/2026/day/1) | [Day01.kt](src/Day01.kt) |
| 02 | [Fulminating Farmland](https://adventofcode.com/2026/day/2) | [Day02.kt](src/Day02.kt) |
| 03 | [Foggy Forest](https://adventofcode.com/2026/day/3) | [Day03.kt](src/Day03.kt) |
| 04 | [Perilous Pier](https://adventofcode.com/2026/day/4) | [Day04.kt](src/Day04.kt) |

## Notes

### Day 1 - Dusty Shed
All the numbers in the input are under 1000, so instead of sorting the list I just used a frequency array (`IntArray(1000)`) to count how many times each ID appears.

- **Part 1:** Loop through the frequency array 3 times to find the max value, multiply its index into the result, and set that position to `0` so it doesn't get picked again.
- **Part 2:** Same idea, just looking for the smallest non-zero count (`f[i] != 0`) instead of the max. Used `Long` for the product since the result gets pretty big.

Time complexity is `O(n)` because we only read the input once and the array size is fixed at 1000. Space complexity is `O(1)`.

### Day 2 - Fulminating Farmland
Mapped the repeating 6-color cycle (`r, o, y, g, b, v`) to numbers `0` through `5`, starting at position `0` (`r`).

- **Part 1:** Follow the instructions in order. If the next color is ahead in the cycle (`urm > poz`), add `urm - poz`; otherwise wrap around the cycle (`6 - poz + urm`).
- **Part 2:** Count how many of each color we have in a frequency array (`IntArray(6)`). At every step, greedily test distances from `6` down to `1` using `(poz + d) % 6` and pick the first color that still has instructions left.

Time complexity is `O(n)` since we process each character once (checking at most 6 distances per step in Part 2). Space complexity is `O(1)`.

### Day 3 - Foggy Forest
Used the list of strings directly as a grid without copying it into a 2D array.

- **Part 1:** Treat every `#` at `(i, j)` as the top-left corner of a normal square. Keep increasing the side length `lat` while staying inside the grid and check if the other three corners are also `#`.
- **Part 2:** To include rotated squares, pick a starting `#` at `(i, j)` and try all step offsets `(di, dj)` with `di >= 0` and `dj >= 1` (keeping `dj >= 1` and `di >= 0` avoids counting the same square 4 times). From those offsets, calculate the other three corners by rotating 90 degrees and check if they are valid `#` positions.

Time complexity is `O(n * m * min(n, m))` for Part 1 and `O(n^2 * m^2)` for Part 2. Space complexity is `O(1)`.

### Day 4 - Perilous Pier
To find the shortest repeating pattern of length `k`, I just tested `k` from `1` up to the length of the barcode and stopped at the first one that worked.

- **Part 1:** Check each line separately. For a given `k`, group indices with the same remainder (`rest` from `0` to `k - 1`) and jump through the string by `k`. Ignore `?` characters, save the first real color in `litera`, and reject `k` if another known color in that group doesn't match.
- **Part 2:** Same logic, except I glued all the lines together into one long string first using `StringBuilder` (stripping newlines) and returned the first `k` that fits.

Time complexity is `O(n^2)` in the worst case for a string of length `n`, though breaking early on mismatches makes it fast in practice. Space complexity is `O(1)` for Part 1 and `O(n)` for Part 2.
